package org.example.service;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 1 (root). 3 dependencies: PaymentService, NotificationService, InventoryService.
 * This is the entry point of the business logic that Main asks Dagger to wire.
 */
@Singleton
public class OrderService {

    private final PaymentService paymentService;
    private final NotificationService notificationService;
    private final InventoryService inventoryService;

    @Inject
    public OrderService(PaymentService paymentService,
                        NotificationService notificationService,
                        InventoryService inventoryService) {
        this.paymentService = paymentService;
        this.notificationService = notificationService;
        this.inventoryService = inventoryService;
        System.out.println("[OrderService]        created (root)");
    }

    public void placeOrder(String orderId, String customerEmail, double amount) {
        System.out.println("\n>>> Placing order " + orderId + " for " + customerEmail + " ($" + amount + ")");

        if (!inventoryService.reserve("SKU-42", 1)) {
            System.out.println(">>> Order " + orderId + " failed: out of stock");
            return;
        }
        if (!paymentService.pay(orderId, amount)) {
            System.out.println(">>> Order " + orderId + " failed: payment declined");
            return;
        }
        notificationService.notifyOrderConfirmed(customerEmail, orderId);
        System.out.println(">>> Order " + orderId + " completed");
    }
}
