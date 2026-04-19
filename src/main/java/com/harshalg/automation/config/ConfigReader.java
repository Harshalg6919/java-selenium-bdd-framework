package com.harshalg.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads config.properties once and exposes typed lookup methods.
 * System properties override file values (e.g. mvn test -Dui.base.url=...).
 */
public final class ConfigReader {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new RuntimeException("config.properties not found on classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isEmpty()) return sysValue;
        String value = props.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Missing config key: " + key);
        }
        return value;
    }

    public static String uiBaseUrl()     { return get("ui.base.url"); }
    public static String apiBaseUrl()    { return get("api.base.url"); }
    public static String apiUsername()   { return get("api.auth.username"); }
    public static String apiPassword()   { return get("api.auth.password"); }
}
