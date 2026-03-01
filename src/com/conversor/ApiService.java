package com.conversor;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiService {

    public static double obtenerTasa(String base, String destino) {

        String apiKey = "15e6d063dd0c16f57dc01360";

        String url = "https://v6.exchangerate-api.com/v6/"
                + apiKey + "/pair/" + base + "/" + destino;

        try {
            //Crear al cliente
            HttpClient cliente = HttpClient.newHttpClient();
            //Crear la solicitud
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            //Enviar la solicitud
            HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
            //Convertir JSON
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            //Obtener la tasa
            double tasa = json.get("conversion_rate").getAsDouble();

            return tasa;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return 0;
        }
    }
}