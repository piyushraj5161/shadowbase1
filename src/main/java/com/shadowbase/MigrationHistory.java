package com.shadowbase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MigrationHistory {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || url.isBlank()
                || user == null || user.isBlank()
                || password == null || password.isBlank()) {

            System.err.println("Database settings are missing!");
            System.exit(1);
        }

        String query = "SELECT installed_rank, version, description, "
                + "success, installed_on "
                + "FROM flyway_schema_history "
                + "ORDER BY installed_rank";

        try (
            Connection connection =
                DriverManager.getConnection(url, user, password);

            Statement statement = connection.createStatement();

            ResultSet result = statement.executeQuery(query)
        ) {

            System.out.println(
                "===== SHADOWBASE MIGRATION HISTORY ====="
            );

            while (result.next()) {

                System.out.println(
                    "Version: " + result.getString("version")
                );

                System.out.println(
                    "Description: " + result.getString("description")
                );

                System.out.println(
                    "Success: " + result.getBoolean("success")
                );

                System.out.println(
                    "Installed On: "
                    + result.getTimestamp("installed_on")
                );

                System.out.println("-------------------------------");
            }

        } catch (Exception e) {

            System.err.println(
                "Migration History Error: " + e.getMessage()
            );

            e.printStackTrace();
            System.exit(1);
        }
    }
}
