package org.example.infrastructure;

import org.example.core.ConnectionPool;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 3. 1 dependency: ConnectionPool.
 * Reads/writes inventory state.
 */
@Singleton
public class Database {

    private final ConnectionPool pool;

    @Inject
    public Database(ConnectionPool pool) {
        this.pool = pool;
        System.out.println("[Database]        created");
    }

    public int getStock(String sku) {
        String conn = pool.acquire();
        System.out.println("  -> SELECT stock FROM inventory WHERE sku='" + sku + "' on " + conn);
        return 42;
    }

    public void decrementStock(String sku, int quantity) {
        String conn = pool.acquire();
        System.out.println("  -> UPDATE inventory SET stock=stock-" + quantity
                + " WHERE sku='" + sku + "' on " + conn);
    }
}
