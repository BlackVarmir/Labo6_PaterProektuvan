package org.example.core;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Level 4 (leaf). No dependencies.
 * Low-level HTTP transport used by gateways.
 */
@Singleton
public class HttpClient {

    @Inject
    public HttpClient() {
        System.out.println("[HttpClient]      created");
    }

    public String post(String url, String body) {
        System.out.println("  -> HTTP POST " + url + " body=" + body);
        return "{\"status\":\"ok\"}";
    }
}
