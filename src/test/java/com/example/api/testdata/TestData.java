package com.example.api.testdata;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestData {
    private static final String RESOURCE_PATH = "/testdata.properties";
    private static final Properties PROPERTIES = loadProperties();

    private TestData() {
    }

    public static String getRequiredProperty(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing required test-data property: " + key);
        }
        return value.trim();
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = TestData.class.getResourceAsStream(RESOURCE_PATH)) {
            if (input == null) {
                throw new IllegalStateException("Test-data resource not found: " + RESOURCE_PATH);
            }
            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load test data from " + RESOURCE_PATH, exception);
        }
    }
}
