package br.edu.fatecpg.paises.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Bandeira {

    // Corresponde à chave "png" dentro do objeto "flags" no JSON
    private String png;

    public Bandeira() {
    }

    public String getPng() {
        return png;
    }

    public void setPng(String png) {
        this.png = png;
    }
}
