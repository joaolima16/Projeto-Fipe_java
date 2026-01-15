package org.example.service;

import org.example.exception.ApiException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiConsume {
    private final HttpClient httpClient;
    public ApiConsume(HttpClient client){
        this.httpClient = client;
    }
    public String getData(String address) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(address))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new ApiException(
                        "Erro HTTP " + response.statusCode()
                );
            }
            return response.body();

        } catch (IOException | InterruptedException e) {
            throw new ApiException("Erro ao consumir API", e);
        }
    }
}
