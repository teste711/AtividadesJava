package br.edu.fatecpg.appviacep.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsomeApi {

        public static String buscaCep(String cep) throws IOException, InterruptedException {
            // Cria o cliente para navegar na internet
            HttpClient client = HttpClient.newHttpClient();

            // Monta a requisição para o ViaCEP
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                    .GET()
                    .build();

            // Recebe a resposta da API como String (texto)
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();
        }
    }