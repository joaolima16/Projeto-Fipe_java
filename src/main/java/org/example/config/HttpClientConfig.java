package org.example.config;

import java.net.http.HttpClient;
import java.time.Duration;

public class HttpClientConfig {
    public static HttpClient defaultClient() {
        return HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }
}
