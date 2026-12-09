package org.healthcare.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads test settings (URL, login credentials, browser, etc.)
 * from system properties, environment variables, or config.properties.
 */
public class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    // Load config.properties once when the class is first used
    static {
        try (InputStream file = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (file == null) {
                throw new RuntimeException("config.properties file not found in resources");
            }

            PROPERTIES.load(file);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties file", e);
        }
    }

    /**
     * Looks up a setting in this order:
     * 1. Maven/Java -D property (e.g. -Dbrowser=firefox)
     * 2. Environment variable (e.g. HEALTHCARE_PASSWORD)
     * 3. config.properties file
     */
    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }

        String envKey = "HEALTHCARE_" + key.toUpperCase();
        String envValue = System.getenv(envKey);
        if (envValue != null && !envValue.isBlank()) {
            return envValue.trim();
        }

        String fileValue = PROPERTIES.getProperty(key);
        if (fileValue == null || fileValue.isBlank()) {
            throw new RuntimeException("Missing '" + key + "' in config.properties");
        }

        return fileValue.trim();
    }

    public static String getUrl() {
        return get("url");
    }

    public static String getUsername() {
        return get("email");
    }

    public static String getPassword() {
        return get("password");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        String systemValue = System.getProperty("headless");
        if (systemValue != null && !systemValue.isBlank()) {
            return Boolean.parseBoolean(systemValue.trim());
        }
        String envValue = System.getenv("HEALTHCARE_HEADLESS");
        if (envValue != null && !envValue.isBlank()) {
            return Boolean.parseBoolean(envValue.trim());
        }
        String fileValue = PROPERTIES.getProperty("headless");
        return fileValue != null && Boolean.parseBoolean(fileValue.trim());
    }
}