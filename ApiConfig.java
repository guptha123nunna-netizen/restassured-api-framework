package com.api.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ApiConfig — centralises base URLs and auth tokens per environment.
 * Switch environments without code changes: -Denv=staging at Maven runtime.
 * Auth tokens should be injected via environment variables in CI (not hardcoded).
 */
public class ApiConfig {
    private static Properties props;

    static {
        try {
            props = new Properties();
            props.load(new FileInputStream("src/test/resources/api.properties"));
        } catch (IOException e) {
            throw new RuntimeException("api.properties not found", e);
        }
    }

    public static String getBaseUrl() {
        String env = System.getProperty("env", "qa");
        return props.getProperty(env + ".baseUrl");
    }

    public static String getAuthToken() {
        // In CI: inject via env variable API_TOKEN; fallback to properties file for local
        return System.getenv("API_TOKEN") != null
                ? System.getenv("API_TOKEN")
                : props.getProperty("auth.token");
    }
}
