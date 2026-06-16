package org.example.core;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 4 (leaf). No dependencies.
 * Provides DB connections to Database service.
 */
@Singleton
public class ConnectionPool {

    private static final int POOL_SIZE = 10;

    @Inject
    public ConnectionPool() {
        System.out.println("[ConnectionPool]  created (size=" + POOL_SIZE + ")");
    }

    public String acquire() {
        return "conn-" + (int) (Math.random() * POOL_SIZE);
    }
}
