package org.example.service;

import org.example.infrastructure.Database;
import org.example.infrastructure.Logger;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 2. 2 dependencies: Database, Logger.
 */
@Singleton
public class InventoryService {

    private final Database database;
    private final Logger logger;

    @Inject
    public InventoryService(Database database, Logger logger) {
        this.database = database;
        this.logger = logger;
        System.out.println("[InventoryService]    created");
    }

    public boolean reserve(String sku, int quantity) {
        logger.info("InventoryService", "Reserving " + quantity + " of " + sku);
        int available = database.getStock(sku);
        if (available < quantity) {
            logger.info("InventoryService", "Not enough stock");
            return false;
        }
        database.decrementStock(sku, quantity);
        return true;
    }
}
