package com.ejemplo.catFacts;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {

    private static final String API_URL = "https://catfact.ninja/fact";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final Gson gson = new Gson();


    public static CatFact fetchCatFact() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200){
            return gson.fromJson(response.body(), CatFact.class);
        } else {
            throw new RuntimeException("Error en la API: " + response.statusCode());
        }
    }

}
