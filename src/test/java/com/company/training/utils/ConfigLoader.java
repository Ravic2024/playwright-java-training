package com.company.training.utils;

import java.util.Properties;

public final class ConfigLoader {
    private final Properties properties;
    private static volatile ConfigLoader configLoader;

    private ConfigLoader() {
        properties = PropertyUtils.propertyLoader("src/test/resources/config/config.properties");
    }

    public static ConfigLoader getInstance() {
        if (configLoader == null) {
            synchronized (ConfigLoader.class) {
                if (configLoader == null) configLoader = new ConfigLoader();
            }
        }
        return configLoader;
    }

    public String getBaseUrl() { return required("base.uri"); }
    public String getBrowser() { return System.getProperty("browser", properties.getProperty("browser", "chromium")); }
    public boolean isHeadless() { return Boolean.parseBoolean(System.getProperty("headless", properties.getProperty("headless", "false"))); }
    public double getDefaultTimeout() { return Double.parseDouble(properties.getProperty("default.timeout.ms", "10000")); }
    public double getNavigationTimeout() { return Double.parseDouble(properties.getProperty("navigation.timeout.ms", "30000")); }
    public boolean isTraceEnabled() { return Boolean.parseBoolean(properties.getProperty("trace.enabled", "true")); }
    public boolean isVideoEnabled() { return Boolean.parseBoolean(properties.getProperty("video.enabled", "false")); }

    private String required(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) throw new RuntimeException("Property " + key + " is not specified");
        return value.trim();
    }
}
