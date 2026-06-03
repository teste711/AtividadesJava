package br.edu.fatecpg.cadastroproduto.controller;

import br.edu.fatecpg.cadastroproduto.model.Produto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProdutoController {

    // static: a lista persiste enquanto a aplicação estiver rodando (mesmo padrão do base)
    private static final List<Produto> produtos = new ArrayList<>();

    // Redireciona a raiz para /cadastrar (igual ao base)
    @GetMapping("/")
    public String index() {
        return "redirect:/cadastrar";
    }

    // GET /cadastrar → exibe o formulário
    // model.addAttribute("produto", new Produto()) é necessário para o th:object do Thymeleaf
    @GetMapping("/cadastrar")
    public String cadastrar(Model model) {
        model.addAttribute("produto", new Produto());
        return "cadastrar";
    }

    // POST /cadastrar → recebe o formulário via @ModelAttribute (Spring preenche o objeto automaticamente)
    @PostMapping("/cadastrar")
    public String cadastrarProduto(@ModelAttribute Produto produto, Model model) {

        // Nível 2: validação — preço não pode ser negativo
        if (produto.getPreco() < 0) {
            model.addAttribute("erro", "O Preço não pode ser negativo!");
            return "cadastrar";
        }

        produtos.add(produto);
        return "redirect:/lista";
    }

    // GET /lista → exibe todos os produtos
    @GetMapping("/lista")
    public String exibirLista(Model model) {
        model.addAttribute("produtos", produtos);
        return "lista";
    }

    // Nível 3: remoção por índice — igual ao base (/remover/{id})
    // @PathVariable captura o {id} da URL e remove pelo índice na lista
    @GetMapping("/remover/{id}")
    public String remover(@PathVariable int id) {
        produtos.remove(id);
        return "redirect:/lista";
    }
}
