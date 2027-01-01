
package com.lostfound.controller;

import com.lostfound.dao.PortalDAO;
import com.lostfound.model.Item;
import com.lostfound.model.User;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.Locale;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet("/portal")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 7 * 1024 * 1024
)
public class PortalServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final PortalDAO dao = new PortalDAO();

    /*
     * Change this value before testing Admin registration.
     * Do not expose the code publicly or use this hard-coded approach
     * for a production application.
     */
    private static final String ADMIN_REGISTRATION_CODE =
            "1234";

    private User user(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        return session == null
                ? null
                : (User) session.getAttribute("user");
    }

    private boolean isAdmin(User user) {
        return user != null && "ADMIN".equals(user.getRole());
    }

    private void page(HttpServletRequest request,
                      HttpServletResponse response,
                      String mode)
            throws ServletException, IOException {

        request.setAttribute("mode", mode);
        request.getRequestDispatcher("/index.jsp")
               .forward(request, response);
    }

    private void error(HttpServletRequest request,
                       HttpServletResponse response,
                       String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);
        page(request, response, "login");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String action = request.getParameter("action");
            User currentUser = user(request);

            if ("logout".equals(action)) {
                HttpSession session = request.getSession(false);

                if (session != null) {
                    session.invalidate();
                }

                response.sendRedirect(
                        request.getContextPath() + "/portal");
                return;
            }

            if ("login".equals(action) || "register".equals(action)) {
                page(request, response, action);
                return;
            }

            // ADMIN DASHBOARD: only Admin accounts can access it.
            if ("admin".equals(action)) {
                if (!isAdmin(currentUser)) {
                    response.sendError(
                            HttpServletResponse.SC_FORBIDDEN,
                            "Admin access required.");
                    return;
                }

                request.setAttribute("items", dao.getAllItems());
                page(request, response, "admin");
                return;
            }

            if ("report".equals(action)) {
                if (currentUser == null) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=login");
                    return;
                }

                if (isAdmin(currentUser)) {
                    page(request, response, "adminReport");
                } else {
                    page(request, response, "report");
                }
                return;
            }

            if ("mine".equals(action)) {
                if (currentUser == null) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=login");
                    return;
                }

                request.setAttribute(
                        "items",
                        dao.getItemsByUser(currentUser.getUserId()));

                page(request, response, "mine");
                return;
            }

            if ("details".equals(action)) {
                String id = request.getParameter("id");

                if (id == null || id.trim().isEmpty()) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }

                int itemId;

                try {
                    itemId = Integer.parseInt(id);
                } catch (NumberFormatException exception) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }

                Item item = dao.getItemById(itemId);

                if (item == null) {
                    response.sendError(
                            HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                request.setAttribute("item", item);
                page(request, response, "details");
                return;
            }

            request.setAttribute(
                    "items",
                    dao.searchItems(
                            request.getParameter("keyword"),
                            request.getParameter("type")));

            page(request, response, "home");

        } catch (Exception exception) {
            throw new ServletException(
                    "Unable to load the portal.", exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String action = request.getParameter("action");

            // REGISTRATION
            if ("register".equals(action)) {
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String role = request.getParameter("role");
                String adminCode = request.getParameter("adminCode");

                if (name == null || name.trim().isEmpty()
                        || email == null || email.trim().isEmpty()
                        || password == null || password.length() < 6) {

                    error(request, response,
                            "Enter your name and email, and use a "
                            + "password of at least 6 characters.");
                    return;
                }

                // Older forms without a role field register as STUDENT.
                if (role == null || role.trim().isEmpty()) {
                    role = "STUDENT";
                }

                role = role.trim().toUpperCase(Locale.ROOT);

                if (!"STUDENT".equals(role) && !"ADMIN".equals(role)) {
                    error(request, response,
                            "Please select a valid registration role.");
                    return;
                }

                // Admin accounts require the authorization code.
                if ("ADMIN".equals(role)
                        && (adminCode == null
                        || !ADMIN_REGISTRATION_CODE.equals(adminCode))) {

                    error(request, response,
                            "Invalid Admin registration code.");
                    return;
                }

                boolean registered = dao.register(
                        name.trim(), email.trim(), password, role);

                if (registered) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=login&registered=1");
                } else {
                    error(request, response,
                            "Registration could not be completed.");
                }

                return;
            }

            // LOGIN
            if ("login".equals(action)) {
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String role = request.getParameter("role");

                if (email == null || email.trim().isEmpty()
                        || password == null || password.isEmpty()) {

                    error(request, response,
                            "Enter your email and password.");
                    return;
                }

                if (!"STUDENT".equals(role) && !"ADMIN".equals(role)) {
                    error(request, response,
                            "Please select a valid login role.");
                    return;
                }

                User loggedInUser =
                        dao.login(email, password, role);

                if (loggedInUser == null) {
                    error(request, response,
                            "Invalid email, password or role.");
                    return;
                }

                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                request.getSession(true)
                       .setAttribute("user", loggedInUser);

                if (isAdmin(loggedInUser)) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=admin");
                } else {
                    response.sendRedirect(
                            request.getContextPath() + "/portal");
                }

                return;
            }

            User currentUser = user(request);

            if (currentUser == null) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/portal?action=login");
                return;
            }

            // ADMIN CREATES A REPORT
            if ("adminReport".equals(action)) {
                if (!isAdmin(currentUser)) {
                    response.sendError(
                            HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                saveReport(request, currentUser);

                response.sendRedirect(
                        request.getContextPath()
                        + "/portal?action=admin");
                return;
            }

            // STUDENT CREATES A REPORT
            if ("report".equals(action)) {
                saveReport(request, currentUser);

                response.sendRedirect(
                        request.getContextPath() + "/portal");
                return;
            }

            // RESPOND TO AN OPEN REPORT
            if ("respond".equals(action)) {
                int itemId = Integer.parseInt(
                        request.getParameter("itemId"));

                String message = request.getParameter("response");

                if (message == null || message.trim().isEmpty()) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "Enter a response.");
                    return;
                }

                boolean updated;

                if (isAdmin(currentUser)) {
                    updated = dao.adminResponse(
                            itemId, message.trim());
                } else {
                    updated = dao.addResponse(
                            itemId,
                            currentUser.getUserId(),
                            message.trim());
                }

                if (!updated) {
                    request.setAttribute(
                            "error",
                            "The report could not be updated. "
                            + "It may already be closed.");
                }

                if (isAdmin(currentUser)) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=admin");
                } else {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=details&id=" + itemId);
                }

                return;
            }

            // MARK A REPORT AS RETURNED
            if ("returned".equals(action)) {
                int itemId = Integer.parseInt(
                        request.getParameter("itemId"));

                if (isAdmin(currentUser)) {
                    dao.adminUpdateStatus(itemId, "RETURNED");

                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=admin");
                } else {
                    dao.markReturned(
                            itemId, currentUser.getUserId());

                    response.sendRedirect(
                            request.getContextPath()
                            + "/portal?action=details&id=" + itemId);
                }

                return;
            }

            // ADMIN REOPENS A REPORT
            if ("reopen".equals(action)) {
                if (!isAdmin(currentUser)) {
                    response.sendError(
                            HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                int itemId = Integer.parseInt(
                        request.getParameter("itemId"));

                dao.adminUpdateStatus(itemId, "OPEN");

                response.sendRedirect(
                        request.getContextPath()
                        + "/portal?action=admin");
                return;
            }

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Unknown action.");

        } catch (IllegalStateException exception) {
            error(request, response,
                    "The upload is too large. Select an image "
                    + "under 5 MB and try again.");

        } catch (java.sql.SQLIntegrityConstraintViolationException exception) {
            error(request, response,
                    "That email is already registered.");

        } catch (Exception exception) {
            throw new ServletException(
                    "Unable to process the request.", exception);
        }
    }

    private void saveReport(HttpServletRequest request,
                            User currentUser)
            throws Exception {

        String name = request.getParameter("itemName");
        String description = request.getParameter("description");
        String type = request.getParameter("itemType");
        String location = request.getParameter("location");
        String date = request.getParameter("itemDate");

        if (name == null || name.trim().isEmpty()
                || description == null || description.trim().isEmpty()
                || location == null || location.trim().isEmpty()
                || date == null || date.trim().isEmpty()
                || type == null
                || !("LOST".equals(type) || "FOUND".equals(type))) {

            throw new ServletException(
                    "Please complete all report fields.");
        }

        Date itemDate = Date.valueOf(date);
        String photoPath = null;

        Part photoPart = request.getPart("photoFile");

        if (photoPart != null && photoPart.getSize() > 0) {
            if (photoPart.getSize() > 5L * 1024 * 1024) {
                throw new ServletException(
                        "Photo must be 5 MB or smaller.");
            }

            String contentType = photoPart.getContentType();

            if (contentType == null
                    || !contentType.toLowerCase(Locale.ROOT)
                                   .startsWith("image/")) {

                throw new ServletException(
                        "Please select a valid image file.");
            }

            String submittedName = photoPart.getSubmittedFileName();
            String extension = "";

            if (submittedName != null && submittedName.contains(".")) {
                extension = submittedName.substring(
                        submittedName.lastIndexOf('.') + 1)
                        .toLowerCase(Locale.ROOT);
            }

            if (!("jpg".equals(extension)
                    || "jpeg".equals(extension)
                    || "png".equals(extension)
                    || "gif".equals(extension)
                    || "webp".equals(extension))) {

                throw new ServletException(
                        "Choose a JPG, PNG, GIF or WEBP image.");
            }

            String folderPath =
                    getServletContext().getRealPath("/uploads");

            if (folderPath == null) {
                throw new ServletException(
                        "The upload folder is unavailable.");
            }

            File folder = new File(folderPath);

            if (!folder.exists() && !folder.mkdirs()) {
                throw new ServletException(
                        "Could not create the upload folder.");
            }

            String fileName =
                    UUID.randomUUID().toString() + "." + extension;

            photoPart.write(
                    new File(folder, fileName).getAbsolutePath());

            photoPath = "uploads/" + fileName;
        }

        Item item = new Item();

        item.setUserId(currentUser.getUserId());
        item.setItemName(name.trim());
        item.setDescription(description.trim());
        item.setItemType(type);
        item.setLocation(location.trim());
        item.setItemDate(itemDate);
        item.setPhoto(photoPath);

        dao.addItem(item);
    }
}
