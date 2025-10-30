package com.gamesettings.api;

public class Main {
    public static void main(String[] args) {
        GameSettings settings = GameSettings.getInstance();

        // Read settings
        System.out.println("\nReading settings...");
        System.out.println("Difficulty: " + settings.getProperty(GameSettings.DIFFICULTY_KEY));
        System.out.println("Volume: " + settings.getProperty(GameSettings.VOLUME_KEY));
        System.out.println("Resolution: " + settings.getProperty(GameSettings.RESOLUTION_KEY));

        // Store new settings
        System.out.println("\nStoring new settings...");
        settings.storeSettings("hard", "75", "2560x1440");

        // Read settings again
        System.out.println("\nReading settings again...");
        System.out.println("Difficulty: " + settings.getProperty(GameSettings.DIFFICULTY_KEY));
        System.out.println("Volume: " + settings.getProperty(GameSettings.VOLUME_KEY));
        System.out.println("Resolution: " + settings.getProperty(GameSettings.RESOLUTION_KEY));

        // Read system properties
        System.out.println("\nReading system properties...");
        settings.readSystemProperties();
    }
}