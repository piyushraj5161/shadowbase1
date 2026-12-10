package com.shadowbase;

public class ShadowBaseApplication {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       SHADOWBASE PROJECT");
        System.out.println("================================");

        System.out.println("Java Version: 21");
        System.out.println("Project: Zero-Downtime Schema Migration");

        try {
            MigrationRunner.main(args);

            System.out.println(
                "ShadowBase Migration Process Finished."
            );

        } catch (Exception e) {
            System.err.println(
                "ShadowBase Application Failed: " + e.getMessage()
            );
            System.exit(1);
        }
    }
}
