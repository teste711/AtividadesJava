package br.edu.fatecpg.paises.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// @JsonIgnoreProperties(ignoreUnknown = true) instrui o Jackson a ignorar
// campos do JSON que não existam nesta classe, evitando erros de parsing.
@JsonIgnoreProperties(ignoreUnknown = true)
public class NomePais {

    // Corresponde à chave "common" dentro do objeto "name" no JSON
    private String common;

    // Corresponde à chave "official" dentro do objeto "name" no JSON
    private String official;

    public NomePais() {
    }

    public String getCommon() {
        return common;
    }

    public void setCommon(String common) {
        this.common = common;
    }

    public String getOfficial() {
        return official;
    }

    public void setOfficial(String official) {
        this.official = official;
    }
}
