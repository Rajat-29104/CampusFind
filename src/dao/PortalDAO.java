
package com.lostfound.dao;

import com.lostfound.model.User;
import com.lostfound.model.Item;
import com.lostfound.util.DBConnection;

import java.sql.*;
import java.util.*;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PortalDAO {

    private String hash(String password, String salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                Base64.getDecoder().decode(salt),
                120000,
                256
        );

        try {
            return Base64.getEncoder().encodeToString(
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                            .generateSecret(spec).getEncoded()
            );
        } finally {
            spec.clearPassword();
        }
    }

    private String salt() {
        byte[] bytes = new byte[16];
        new java.security.SecureRandom().nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }

    // Default registration creates a STUDENT account.
    public boolean register(String name, String email, String password)
            throws Exception {
        return register(name, email, password, "STUDENT");
    }

    // Role-aware registration. The servlet must authorize ADMIN registration.
    public boolean register(String name, String email, String password,
                            String role) throws Exception {

        if (name == null || email == null || password == null
                || role == null) {
            return false;
        }

        role = role.trim().toUpperCase(Locale.ROOT);

        if (!"STUDENT".equals(role) && !"ADMIN".equals(role)) {
            return false;
        }

        String generatedSalt = salt();
        String storedPassword =
                generatedSalt + ":" + hash(password, generatedSalt);

        String sql = "INSERT INTO users "
                   + "(name, email, password_hash, role) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, name.trim());
            statement.setString(2, email.trim().toLowerCase(Locale.ROOT));
            statement.setString(3, storedPassword);
            statement.setString(4, role);

            return statement.executeUpdate() == 1;
        }
    }

    // Login verifies both the password and selected role.
    public User login(String email, String password, String role)
            throws Exception {

        if (email == null || password == null || role == null) {
            return null;
        }

        String sql = "SELECT user_id, name, email, password_hash, role "
                   + "FROM users WHERE email = ? AND role = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email.trim().toLowerCase(Locale.ROOT));
            statement.setString(2, role.trim().toUpperCase(Locale.ROOT));

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                String stored = result.getString("password_hash");

                if (stored == null) {
                    return null;
                }

                String[] parts = stored.split(":", 2);

                if (parts.length != 2) {
                    return null;
                }

                String enteredHash = hash(password, parts[0]);

                boolean passwordMatches = MessageDigest.isEqual(
                        enteredHash.getBytes(StandardCharsets.UTF_8),
                        parts[1].getBytes(StandardCharsets.UTF_8)
                );

                if (!passwordMatches) {
                    return null;
                }

                return new User(
                        result.getInt("user_id"),
                        result.getString("name"),
                        result.getString("email"),
                        result.getString("role")
                );
            }
        }
    }

    // Compatibility method for code using login(email, password).
    public User login(String email, String password) throws Exception {
        if (email == null) {
            return null;
        }

        String sql = "SELECT role FROM users WHERE email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email.trim().toLowerCase(Locale.ROOT));

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return login(email, password, result.getString("role"));
                }
            }
        }

        return null;
    }

    // Add a lost/found report.
    public boolean addItem(Item item) throws SQLException {
        String sql = "INSERT INTO items "
                   + "(user_id, item_name, description, item_type, "
                   + "location, item_date, photo) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, item.getUserId());
            statement.setString(2, item.getItemName());
            statement.setString(3, item.getDescription());
            statement.setString(4, item.getItemType());
            statement.setString(5, item.getLocation());
            statement.setDate(6, item.getItemDate());
            statement.setString(7, item.getPhoto());

            return statement.executeUpdate() == 1;
        }
    }

    // Search reports by keyword and/or report type.
    public List<Item> searchItems(String keyword, String type)
            throws SQLException {

        List<Item> items = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT i.*, u.name AS owner_name "
              + "FROM items i JOIN users u ON i.user_id = u.user_id "
              + "WHERE 1 = 1"
        );

        boolean hasKeyword =
                keyword != null && !keyword.trim().isEmpty();

        boolean hasType =
                type != null && !type.trim().isEmpty()
                && !"ALL".equalsIgnoreCase(type);

        if (hasKeyword) {
            sql.append(" AND (i.item_name LIKE ? OR i.description LIKE ?)");
        }

        if (hasType) {
            sql.append(" AND i.item_type = ?");
        }

        sql.append(" ORDER BY i.created_at DESC");

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql.toString())) {

            int index = 1;

            if (hasKeyword) {
                String search = "%" + keyword.trim() + "%";
                statement.setString(index++, search);
                statement.setString(index++, search);
            }

            if (hasType) {
                statement.setString(index, type.trim().toUpperCase(Locale.ROOT));
            }

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    items.add(map(result));
                }
            }
        }

        return items;
    }

    // Get a single report.
    public Item getItemById(int id) throws SQLException {
        String sql = "SELECT i.*, u.name AS owner_name "
                   + "FROM items i JOIN users u ON i.user_id = u.user_id "
                   + "WHERE i.item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return map(result);
                }
            }
        }

        return null;
    }

    // Get reports created by one user.
    public List<Item> getItemsByUser(int userId) throws SQLException {
        List<Item> items = new ArrayList<>();

        String sql = "SELECT i.*, u.name AS owner_name "
                   + "FROM items i JOIN users u ON i.user_id = u.user_id "
                   + "WHERE i.user_id = ? ORDER BY i.created_at DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    items.add(map(result));
                }
            }
        }

        return items;
    }

    // ADMIN: get every report, regardless of who created it.
    public List<Item> getAllItems() throws SQLException {
        List<Item> items = new ArrayList<>();

        String sql = "SELECT i.*, u.name AS owner_name "
                   + "FROM items i JOIN users u ON i.user_id = u.user_id "
                   + "ORDER BY i.created_at DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                items.add(map(result));
            }
        }

        return items;
    }

    // STUDENT: respond to another user's OPEN report.
    public boolean addResponse(int itemId, int userId, String message)
            throws SQLException {

        String sql = "UPDATE items SET response = ? "
                   + "WHERE item_id = ? AND user_id <> ? "
                   + "AND status = 'OPEN'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, message);
            statement.setInt(2, itemId);
            statement.setInt(3, userId);

            return statement.executeUpdate() == 1;
        }
    }

    // ADMIN: respond to any OPEN report.
    public boolean adminResponse(int itemId, String message)
            throws SQLException {

        String sql = "UPDATE items SET response = ? "
                   + "WHERE item_id = ? AND status = 'OPEN'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, message);
            statement.setInt(2, itemId);

            return statement.executeUpdate() == 1;
        }
    }

    // STUDENT: mark their own report as returned.
    public boolean markReturned(int itemId, int userId)
            throws SQLException {

        String sql = "UPDATE items SET status = 'RETURNED' "
                   + "WHERE item_id = ? AND user_id = ? "
                   + "AND status = 'OPEN'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, itemId);
            statement.setInt(2, userId);

            return statement.executeUpdate() == 1;
        }
    }

    // ADMIN: update the status of any report.
    public boolean adminUpdateStatus(int itemId, String status)
            throws SQLException {

        if (status == null
                || (!"OPEN".equalsIgnoreCase(status)
                && !"RETURNED".equalsIgnoreCase(status))) {
            return false;
        }

        String sql = "UPDATE items SET status = ? WHERE item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, status.toUpperCase(Locale.ROOT));
            statement.setInt(2, itemId);

            return statement.executeUpdate() == 1;
        }
    }

    // Convert a database row into an Item object.
    private Item map(ResultSet result) throws SQLException {
        Item item = new Item();

        item.setItemId(result.getInt("item_id"));
        item.setUserId(result.getInt("user_id"));
        item.setItemName(result.getString("item_name"));
        item.setDescription(result.getString("description"));
        item.setItemType(result.getString("item_type"));
        item.setLocation(result.getString("location"));
        item.setItemDate(result.getDate("item_date"));
        item.setPhoto(result.getString("photo"));
        item.setResponse(result.getString("response"));
        item.setStatus(result.getString("status"));
        item.setOwnerName(result.getString("owner_name"));
        item.setCreatedAt(result.getTimestamp("created_at"));

        return item;
    }
}
