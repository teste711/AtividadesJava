package br.edu.fatecpg.paises.client;

import br.edu.fatecpg.paises.model.Pais;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// @Component registra esta classe como um bean Spring,
// permitindo que seja injetada com @Autowired no Controller.
@Component
public class PaisClient {

    // ObjectMapper é o parser JSON do Jackson (equivalente ao Gson das atividades anteriores)
    private final ObjectMapper mapper = new ObjectMapper();

    public Pais buscarPais(String nomePais) throws IOException, InterruptedException {

        // Mesmo padrão do ConsomeApi.java das At2 e At3:
        // HttpClient nativo do Java para fazer a requisição GET
        HttpClient clienteHttp = HttpClient.newHttpClient();

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create("https://restcountries.com/v3.1/name/" + nomePais))
                .GET()
                .build();

        HttpResponse<String> resposta =
                clienteHttp.send(requisicao, HttpResponse.BodyHandlers.ofString());

        // Verifica se a API retornou 200 (OK) — mesmo critério pedido no enunciado da At3
        if (resposta.statusCode() != 200) {
            return null;
        }

        // A resposta é um ARRAY JSON: [ { ... } ]
        // Fazemos o parse para Pais[] e retornamos o primeiro elemento
        Pais[] paises = mapper.readValue(resposta.body(), Pais[].class);

        return paises[0];
    }
}
