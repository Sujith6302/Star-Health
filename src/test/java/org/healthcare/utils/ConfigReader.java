package org.healthcare.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties prop = new Properties();

    static {
        try (InputStream file = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (file == null) {
                throw new RuntimeException("config.properties file not found");
            }

            prop.load(file);

        } catch (IOException e) {
            throw new RuntimeException("Unable to load config file", e);
        }
    }

    public static String get(String key) {
        String value = prop.getProperty(key);

        if (value == null) {
            throw new RuntimeException(key + " missing in config.properties");
        }

        return value;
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
        return Boolean.parseBoolean(get("headless"));
    }
}