package com.parabank.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestDataReader {
    private static final Properties LOGIN_DATA = load("testdata/login-test-data.properties");

    private TestDataReader() {
    }

    public static String loginData(String key) {
        return LOGIN_DATA.getProperty(key, "").trim();
    }

    private static Properties load(String resourcePath) {
        Properties properties = new Properties();
        try (InputStream inputStream = TestDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalStateException("Unable to find resource: " + resourcePath);
            }
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load test data resource: " + resourcePath, exception);
        }
    }
}
