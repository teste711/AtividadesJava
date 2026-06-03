package br.edu.fatecpg.appviacep.view;

import br.edu.fatecpg.appviacep.model.Endereco;
import br.edu.fatecpg.appviacep.service.ConsomeApi;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

    // Inicialização das listas no início para melhor organização
    List<String> historico = new ArrayList<>();
    List<Endereco> clientes = new ArrayList<>();

    Gson gson = new Gson();
    Scanner scan = new Scanner(System.in);
    int op = 0;

        while (op != 4) {
        System.out.println("\n--- SISTEMA VIA CEP ---");
        System.out.println("1. Buscar Endereço");
        System.out.println("2. Excluir Endereço");
        System.out.println("3. Histórico de Buscas");
        System.out.println("4. Sair");
        System.out.print("Escolha uma opção: ");

        op = scan.nextInt();
        scan.nextLine(); // Limpa o buffer

        switch (op) {
            case 1:
                try {
                    System.out.println("Digite o CEP:");
                    String cep = scan.nextLine();

                    // Verifica se já existe na lista de objetos antes de consumir a API
                    boolean existe = false;
                    for (Endereco e : clientes) {
                        if (e.getCep().replace("-", "").equals(cep.replace("-", ""))) {
                            existe = true;
                            System.out.println("Endereço já cadastrado: " + e);
                            break;
                        }
                    }

                    if (!existe) {
                        String retorno = ConsomeApi.buscaCep(cep);
                        Endereco end = gson.fromJson(retorno, Endereco.class);

                        // Verifica se o CEP retornado é válido (ViaCEP retorna erro no JSON se não encontrar)
                        if (end.getCep() != null) {
                            clientes.add(end);
                    //        historico.add(end);
                            System.out.println("Novo endereço adicionado: " + end);
                        } else {
                            System.out.println("CEP inválido ou não encontrado.");
                        }
                    }

                    // O histórico registra todas as tentativas de busca
                    historico.add(cep);

                } catch (IOException | InterruptedException e) {
                    System.out.println("Erro ao buscar o CEP: " + e.getMessage());
                }
                break;

            case 2:
                System.out.println("Digite o CEP que deseja excluir:");
                String cepExcluir = scan.nextLine();
                // Remove da lista de endereços se o CEP coincidir
                boolean removido = clientes.removeIf(e -> e.getCep().replace("-", "").equals(cepExcluir.replace("-", "")));

                if (removido) {
                    System.out.println("Endereço removido com sucesso!");
                } else {
                    System.out.println("CEP não encontrado na lista atual.");
                }
                break;

            case 3:
                System.out.println("--- Histórico de Todos os CEPs Digitados ---");
                if (historico.isEmpty()) {
                    System.out.println("Nenhum histórico disponível.");
                } else {
                    historico.forEach(System.out::println);
                }

                System.out.println("\n--- Endereços Atuais na Lista ---");
                clientes.forEach(System.out::println);
                break;

            case 4:
                System.out.println("Saindo...");
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
    }
        scan.close();
}

}

