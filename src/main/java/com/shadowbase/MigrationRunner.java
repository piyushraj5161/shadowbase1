package com.shadowbase;

import org.flywaydb.core.Flyway;

public class MigrationRunner {

    public static void main(String[] args) {

        try {
            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (url == null || url.isBlank()
                    || user == null || user.isBlank()
                    || password == null || password.isBlank()) {
                throw new IllegalStateException(
                    "Database settings are missing!"
                );
            }

            Flyway flyway = Flyway.configure()
                    .dataSource(url, user, password)
                    .locations("classpath:db/migration")
                    .load();

            var result = flyway.migrate();

            System.out.println(
                "Migration completed successfully!"
            );
            System.out.println(
                "Migrations executed: " + result.migrationsExecuted
            );

        } catch (Exception e) {
            System.err.println(
                "Migration failed: " + e.getMessage()
            );
            e.printStackTrace();
            System.exit(1);
        }
    }
}
