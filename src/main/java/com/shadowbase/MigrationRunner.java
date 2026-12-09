package com.shadowbase;

import org.flywaydb.core.Flyway;

public class MigrationRunner {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            System.out.println("Database settings are missing!");
            return;
        }

        Flyway flyway = Flyway.configure()
                .dataSource(url, user, password)
                .locations("classpath:db/migration")
                .load();

        try {
            flyway.migrate();
            System.out.println("Migration completed successfully!");
        } catch (Exception e) {
            System.out.println("Migration failed: " + e.getMessage());
        }
    }
}
