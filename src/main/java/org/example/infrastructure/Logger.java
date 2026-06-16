package org.example.infrastructure;

import org.example.core.Config;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 3. 1 dependency: Config.
 * Centralised logging used by all services.
 */
@Singleton
public class Logger {

    private final Config config;

    @Inject
    public Logger(Config config) {
        this.config = config;
        System.out.println("[Logger]          created (level=" + config.getLogLevel() + ")");
    }

    public void info(String tag, String message) {
        System.out.println("[" + config.getLogLevel() + "] " + tag + ": " + message);
    }
}
