package br.edu.fatecpg.clima.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Representa o objeto "current" dentro do JSON da Open-Meteo:
// "current": { "temperature_2m": 27.3, "windspeed_10m": 12.5, "weathercode": 3 }
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClimaAtual {

    // @JsonProperty mapeia a chave do JSON para o atributo Java
    // Mesmo conceito do @SerializedName do Gson usado na At3
    @JsonProperty("temperature_2m")
    private double temperatura;

    @JsonProperty("windspeed_10m")
    private double velocidadeVento;

    @JsonProperty("weathercode")
    private int codigoClima;

    public ClimaAtual() {
    }

    // Método utilitário: converte o código numérico em texto descritivo
    // conforme a tabela do enunciado
    public String getDescricaoClima() {
        if (codigoClima == 0)              return "Céu limpo";
        if (codigoClima >= 1  && codigoClima <= 3)  return "Parcialmente nublado";
        if (codigoClima >= 45 && codigoClima <= 48) return "Neblina";
        if (codigoClima >= 61 && codigoClima <= 67) return "Chuva";
        if (codigoClima >= 71 && codigoClima <= 77) return "Neve";
        if (codigoClima >= 80 && codigoClima <= 82) return "Pancadas de chuva";
        return "Condição desconhecida (código " + codigoClima + ")";
    }

    // ----- Getters e Setters -----

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getVelocidadeVento() {
        return velocidadeVento;
    }

    public void setVelocidadeVento(double velocidadeVento) {
        this.velocidadeVento = velocidadeVento;
    }

    public int getCodigoClima() {
        return codigoClima;
    }

    public void setCodigoClima(int codigoClima) {
        this.codigoClima = codigoClima;
    }
}
