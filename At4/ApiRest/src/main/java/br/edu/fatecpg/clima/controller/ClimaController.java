package br.edu.fatecpg.clima.controller;

import br.edu.fatecpg.clima.client.ClimaClient;
import br.edu.fatecpg.clima.model.ClimaDados;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
public class ClimaController {

    @Autowired
    private ClimaClient climaClient;

    // Cidades pré-definidas com suas coordenadas (latitude, longitude)
    // Atende ao requisito do enunciado: "use cidades pré-definidas com coordenadas fixas"
    private static final Map<String, double[]> CIDADES = new LinkedHashMap<>();

    static {
        CIDADES.put("São Paulo",       new double[]{-23.55, -46.63});
        CIDADES.put("Rio de Janeiro",  new double[]{-22.90, -43.17});
        CIDADES.put("Brasília",        new double[]{-15.78, -47.93});
        CIDADES.put("Salvador",        new double[]{-12.97, -38.50});
        CIDADES.put("Manaus",          new double[]{-3.10,  -60.02});
        CIDADES.put("Porto Alegre",    new double[]{-30.03, -51.23});
        CIDADES.put("Fortaleza",       new double[]{-3.72,  -38.54});
        CIDADES.put("Recife",          new double[]{-8.05,  -34.88});
    }

    // GET /clima → exibe o formulário com o mapa de cidades disponíveis
    @GetMapping("/clima")
    public String exibirFormulario(Model model) {
        // Envia a lista de cidades para o Thymeleaf montar o <select>
        model.addAttribute("cidades", CIDADES.keySet());
        return "clima/formulario";
    }

    // GET /clima/resultado?cidade=São Paulo → consome a API e exibe resultado
    @GetMapping("/clima/resultado")
    public String buscarClima(@RequestParam String cidade, Model model) {
        try {
            double[] coords = CIDADES.get(cidade);

            if (coords == null) {
                model.addAttribute("erro", "Cidade não encontrada na lista.");
                model.addAttribute("cidades", CIDADES.keySet());
                return "clima/formulario";
            }

            ClimaDados dados = climaClient.buscarClima(coords[0], coords[1]);

            if (dados == null) {
                model.addAttribute("erro", "Erro ao consultar a API de clima.");
                model.addAttribute("cidades", CIDADES.keySet());
                return "clima/formulario";
            }

            model.addAttribute("dados", dados);
            model.addAttribute("cidade", cidade);
            return "clima/resultado";

        } catch (Exception e) {
            model.addAttribute("erro", "Erro inesperado: " + e.getMessage());
            model.addAttribute("cidades", CIDADES.keySet());
            return "clima/formulario";
        }
    }
}
