package br.edu.fatecpg.paises.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;

// A resposta da API é um array JSON: [ { ... } ]
// Esta classe representa UM elemento desse array.
@JsonIgnoreProperties(ignoreUnknown = true)
public class Pais {

    // Objeto aninhado: "name": { "common": "...", "official": "..." }
    // O Jackson mapeia automaticamente quando o atributo é um POJO
    private NomePais name;

    // Array de strings: "capital": ["Brasília"]
    private List<String> capital;

    // Strings simples
    private String region;
    private String subregion;
    private long population;
    private double area;

    // Objeto aninhado: "flags": { "png": "..." }
    private Bandeira flags;

    // Mapa de idiomas: "languages": { "por": "Portuguese" }
    // Usamos Map<String, String> pois as chaves variam por país
    private Map<String, String> languages;

    public Pais() {
    }

    // ----- Getters e Setters -----

    public NomePais getName() {
        return name;
    }

    public void setName(NomePais name) {
        this.name = name;
    }

    public List<String> getCapital() {
        return capital;
    }

    public void setCapital(List<String> capital) {
        this.capital = capital;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSubregion() {
        return subregion;
    }

    public void setSubregion(String subregion) {
        this.subregion = subregion;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public Bandeira getFlags() {
        return flags;
    }

    public void setFlags(Bandeira flags) {
        this.flags = flags;
    }

    public Map<String, String> getLanguages() {
        return languages;
    }

    public void setLanguages(Map<String, String> languages) {
        this.languages = languages;
    }
}
