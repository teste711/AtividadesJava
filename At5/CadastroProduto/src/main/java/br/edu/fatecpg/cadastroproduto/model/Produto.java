package br.edu.fatecpg.cadastroproduto.model;

// Nível 1: atributos nome, preco (base) + estoque e categoria (já presentes no projeto base)
// O enunciado pede adicionar "estoque" ou "descricao" — o projeto base já usa estoque,
// então adicionamos "descricao" como o quarto atributo novo pedido no nível 1.
public class Produto {

    private String nome;
    private double preco;
    private String categoria;
    private int estoque;

    // Nível 1: quarto atributo adicionado — descrição do produto
    private String descricao;

    public Produto() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
