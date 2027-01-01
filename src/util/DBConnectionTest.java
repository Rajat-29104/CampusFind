
package com.lostfound.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBConnectionTest {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Database connection successful!");
            System.out.println("Database: "
                    + con.getCatalog());

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                "SHOW TABLES"
            );

            System.out.println("Tables in database:");

            while (rs.next()) {
                System.out.println(rs.getString(1));
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
