package org.example.service;

import org.example.infrastructure.EmailSender;
import org.example.infrastructure.Logger;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 2. 2 dependencies: EmailSender, Logger.
 */
@Singleton
public class NotificationService {

    private final EmailSender emailSender;
    private final Logger logger;

    @Inject
    public NotificationService(EmailSender emailSender, Logger logger) {
        this.emailSender = emailSender;
        this.logger = logger;
        System.out.println("[NotificationService] created");
    }

    public void notifyOrderConfirmed(String email, String orderId) {
        logger.info("NotificationService", "Sending confirmation for " + orderId + " -> " + email);
        emailSender.send(email,
                "Order " + orderId + " confirmed",
                "Thank you for your order.");
    }
}
