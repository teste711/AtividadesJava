package br.edu.fatecpg.paises.controller;

import br.edu.fatecpg.paises.client.PaisClient;
import br.edu.fatecpg.paises.model.Pais;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// @Controller indica que esta classe lida com requisições HTTP e retorna nomes de templates Thymeleaf
@Controller
public class PaisController {

    // @Autowired injeta automaticamente o PaisClient que criamos
    @Autowired
    private PaisClient paisClient;

    // GET /paises → exibe o formulário de busca (paises/formulario.html)
    @GetMapping("/paises")
    public String exibirFormulario() {
        return "paises/formulario";
    }

    // GET /paises/resultado?nome=brazil → consome a API e exibe o resultado
    @GetMapping("/paises/resultado")
    public String buscarPais(@RequestParam String nome, Model model) {
        try {
            Pais pais = paisClient.buscarPais(nome);

            if (pais == null) {
                // Adiciona mensagem de erro ao Model para o Thymeleaf exibir
                model.addAttribute("erro", "País não encontrado. Verifique o nome em inglês.");
                return "paises/formulario";
            }

            // Adiciona o objeto Pais ao Model para o Thymeleaf acessar via th:text
            model.addAttribute("pais", pais);
            return "paises/resultado";

        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao consultar a API: " + e.getMessage());
            return "paises/formulario";
        }
    }
}
