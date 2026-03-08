package com.orangehrm.utils;

public class ConfigReader {
    private static final String BASE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private static final String VALID_USERNAME = "Admin";
    private static final String VALID_PASSWORD = "admin123";
    private static final int TIMEOUT = 30000;

    public static String getBaseURL() {
        return BASE_URL;
    }

    public static String getValidUsername() {
        return VALID_USERNAME;
    }

    public static String getValidPassword() {
        return VALID_PASSWORD;
    }

    public static int getTimeout() {
        return TIMEOUT;
    }
}
