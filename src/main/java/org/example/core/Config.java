package org.example.core;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 4 (leaf). No dependencies.
 * Holds application configuration values.
 */
@Singleton
public class Config {

    @Inject
    public Config() {
        System.out.println("[Config]          created");
    }

    public String getApiBaseUrl() {
        return "https://api.example.com";
    }

    public String getDbUrl() {
        return "jdbc:postgresql://localhost:5432/orders";
    }

    public String getLogLevel() {
        return "INFO";
    }
}
