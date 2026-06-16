package org.example.infrastructure;

import org.example.core.HttpClient;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 3. 1 dependency: HttpClient.
 * Sends transactional emails through an HTTP-based email service.
 */
@Singleton
public class EmailSender {

    private final HttpClient httpClient;

    @Inject
    public EmailSender(HttpClient httpClient) {
        this.httpClient = httpClient;
        System.out.println("[EmailSender]     created");
    }

    public void send(String to, String subject, String body) {
        String payload = "{\"to\":\"" + to + "\",\"subject\":\"" + subject + "\"}";
        httpClient.post("https://mail.example.com/send", payload);
    }
}
