package com.gamesettings.api;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class GameSettings {

    private static final String CONFIG_DIR = System.getProperty("game.settings.dir", ".");
    private static final String PROPERTIES_FILE = CONFIG_DIR + File.separator + "settings.properties";

    public static final String DIFFICULTY_KEY = "difficulty";
    public static final String VOLUME_KEY = "volume";
    public static final String RESOLUTION_KEY = "resolution";

    private static GameSettings instance;

    private Properties properties;

    private GameSettings() {
        properties = new Properties();
        readSettings();
    }

    public static GameSettings getInstance() {
        if (instance == null) {
            instance = new GameSettings();
        }
        return instance;
    }

    static void reset() {
        instance = null;
    }

    public void createDefaultSettings() {
        File configDir = new File(CONFIG_DIR);
        if (!configDir.exists()) {
            configDir.mkdirs();
        }

        try (OutputStream output = new FileOutputStream(PROPERTIES_FILE)) {
            Properties prop = new Properties();

            // set the properties value
            prop.setProperty(DIFFICULTY_KEY, "normal");
            prop.setProperty(VOLUME_KEY, "50");
            prop.setProperty(RESOLUTION_KEY, "1920x1080");

            // save properties to project root folder
            prop.store(output, null);

            System.out.println("Default game settings created in " + PROPERTIES_FILE);

        } catch (IOException io) {
            io.printStackTrace();
        }
    }

    public void readSettings() {
        try (InputStream input = new FileInputStream(PROPERTIES_FILE)) {
            properties.load(input);
        } catch (IOException ex) {
            System.out.println("Configuration file not found. Creating default settings.");
            createDefaultSettings();
            readSettings();
        }
    }

    public void storeSettings(String difficulty, String volume, String resolution) {
        try (OutputStream output = new FileOutputStream(PROPERTIES_FILE)) {

            properties.setProperty(DIFFICULTY_KEY, difficulty);
            properties.setProperty(VOLUME_KEY, volume);
            properties.setProperty(RESOLUTION_KEY, resolution);

            // save properties to project root folder
            properties.store(output, null);

            System.out.println("Game settings stored in " + PROPERTIES_FILE);

        } catch (IOException io) {
            io.printStackTrace();
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public void readSystemProperties() {
        Properties props = System.getProperties();
        props.list(System.out);
    }
}
