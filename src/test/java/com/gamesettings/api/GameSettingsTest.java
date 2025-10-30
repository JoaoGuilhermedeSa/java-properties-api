package com.gamesettings.api;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.File;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;

public class GameSettingsTest {

    private GameSettings settings;
    private static final String TEST_CONFIG_DIR = "./temp_test_config";
    private static final String PROPERTIES_FILE = TEST_CONFIG_DIR + File.separator + "settings.properties";

    @Before
    public void setUp() {
        System.setProperty("game.settings.dir", TEST_CONFIG_DIR);
        GameSettings.reset();
        File configFile = new File(PROPERTIES_FILE);
        if (configFile.exists()) {
            configFile.delete();
        }
        File configDir = new File(TEST_CONFIG_DIR);
        if (configDir.exists()) {
            configDir.delete();
        }
        settings = GameSettings.getInstance();
    }

    @After
    public void tearDown() {
        System.clearProperty("game.settings.dir");
        File configFile = new File(PROPERTIES_FILE);
        if (configFile.exists()) {
            configFile.delete();
        }
        File configDir = new File(TEST_CONFIG_DIR);
        if (configDir.exists()) {
            configDir.delete();
        }
    }

    @Test
    public void testSingleton() {
        GameSettings instance1 = GameSettings.getInstance();
        GameSettings instance2 = GameSettings.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    public void testCreateDefaultSettings() {
        settings.createDefaultSettings();
        assertEquals("normal", settings.getProperty(GameSettings.DIFFICULTY_KEY));
        assertEquals("50", settings.getProperty(GameSettings.VOLUME_KEY));
        assertEquals("1920x1080", settings.getProperty(GameSettings.RESOLUTION_KEY));
    }

    @Test
    public void testStoreAndReadSettings() {
        settings.storeSettings("hard", "75", "2560x1440");
        settings.readSettings();
        assertEquals("hard", settings.getProperty(GameSettings.DIFFICULTY_KEY));
        assertEquals("75", settings.getProperty(GameSettings.VOLUME_KEY));
        assertEquals("2560x1440", settings.getProperty(GameSettings.RESOLUTION_KEY));
    }

    @Test
    public void testReadSettingsFileNotFound() {
        // The setUp method already deletes the file, so this test will trigger the creation of default settings
        assertNotNull(settings);
        assertEquals("normal", settings.getProperty(GameSettings.DIFFICULTY_KEY));
    }
}