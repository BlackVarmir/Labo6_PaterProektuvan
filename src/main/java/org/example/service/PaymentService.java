package org.example.service;

import org.example.infrastructure.Logger;
import org.example.infrastructure.PaymentGateway;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 2. 2 dependencies: PaymentGateway, Logger.
 */
@Singleton
public class PaymentService {

    private final PaymentGateway gateway;
    private final Logger logger;

    @Inject
    public PaymentService(PaymentGateway gateway, Logger logger) {
        this.gateway = gateway;
        this.logger = logger;
        System.out.println("[PaymentService]      created");
    }

    public boolean pay(String orderId, double amount) {
        logger.info("PaymentService", "Charging " + amount + " for " + orderId);
        boolean ok = gateway.charge(orderId, amount);
        logger.info("PaymentService", ok ? "Payment accepted" : "Payment declined");
        return ok;
    }
}
