package br.edu.fatecpg.clima.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Classe raiz do JSON da Open-Meteo:
// { "latitude": -23.55, "longitude": -46.63, "timezone": "...", "current": { ... } }
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClimaDados {

    private double latitude;
    private double longitude;
    private String timezone;

    // Objeto aninhado: o Jackson mapeia automaticamente porque
    // o nome do atributo ("current") bate com a chave do JSON
    private ClimaAtual current;

    public ClimaDados() {
    }

    // ----- Getters e Setters -----

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public ClimaAtual getCurrent() {
        return current;
    }

    public void setCurrent(ClimaAtual current) {
        this.current = current;
    }
}
