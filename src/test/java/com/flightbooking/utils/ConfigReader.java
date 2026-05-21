package com.flightbooking.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    public static String url;
    public static String browser;
    public static int timeout;
    public static String username;
    public static String password;

    static {
        Properties prop = new Properties();
        InputStream instr = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties");

        if (instr == null) {
            throw new RuntimeException("config.properties not found in src/test/resources");
        }

        try {
            prop.load(instr);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }

        url = prop.getProperty("url");
        browser = prop.getProperty("browser");
        timeout = Integer.parseInt(prop.getProperty("timeout"));

        username = prop.getProperty("auth.username");
        password = prop.getProperty("auth.password");
    }

    private ConfigReader() {
        // utility class — no instantiation
    }
}