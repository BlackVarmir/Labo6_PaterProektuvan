package org.example.infrastructure;

import org.example.core.HttpClient;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 3. 1 dependency: HttpClient.
 * Talks to the external payment provider.
 */
@Singleton
public class PaymentGateway {

    private final HttpClient httpClient;

    @Inject
    public PaymentGateway(HttpClient httpClient) {
        this.httpClient = httpClient;
        System.out.println("[PaymentGateway]  created");
    }

    public boolean charge(String orderId, double amount) {
        String body = "{\"orderId\":\"" + orderId + "\",\"amount\":" + amount + "}";
        String response = httpClient.post("https://pay.example.com/charge", body);
        return response.contains("ok");
    }
}
