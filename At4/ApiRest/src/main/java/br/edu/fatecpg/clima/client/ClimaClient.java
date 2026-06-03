package br.edu.fatecpg.clima.client;

import br.edu.fatecpg.clima.model.ClimaDados;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class ClimaClient {

    private final ObjectMapper mapper = new ObjectMapper();

    public ClimaDados buscarClima(double latitude, double longitude) throws IOException, InterruptedException {

        // Monta a URL com os parâmetros de latitude, longitude e campos desejados
        String url = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s" +
                "&current=temperature_2m,windspeed_10m,weathercode&timezone=America/Sao_Paulo",
                latitude, longitude
        );

        HttpClient clienteHttp = HttpClient.newHttpClient();

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> resposta =
                clienteHttp.send(requisicao, HttpResponse.BodyHandlers.ofString());

        if (resposta.statusCode() != 200) {
            return null;
        }

        // A resposta é um objeto JSON simples (não um array),
        // então fazemos o parse direto para ClimaDados
        return mapper.readValue(resposta.body(), ClimaDados.class);
    }
}
