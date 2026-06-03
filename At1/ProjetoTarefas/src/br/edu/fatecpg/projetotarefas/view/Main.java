package br.edu.fatecpg.projetotarefas.view;
import br.edu.fatecpg.projetotarefas.bd.BD;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n==== SISTEMA DE TAREFAS ====");
            System.out.println("1 - Criar Tarefa");
            System.out.println("2 - Editar Tarefa");
            System.out.println("3 - Listar Tarefas");
            System.out.println("4 - Excluir Tarefa");
            System.out.println("5 - Marcar como Concluída");
            System.out.println("6 - Filtrar por Categoria");
            System.out.println("7 - Filtrar por Status");
            System.out.println("8 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
           //try catch para cada case
                case 1:
                    // Criar
                    try (var conn = BD.connection()) {

                        System.out.println("Conexão realizada com sucesso!");


                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 2:
                    // Editar tarefa
                    break;

                case 3:
                    // Listar tarefas
                    break;

                case 4:
                    // Excluir tarefa
                    break;

                case 5:
                    // Marcar como concluída
                    break;

                case 6:
                    // Filtrar por categoria
                    break;

                case 7:
                    // Filtrar por status
                    break;

                case 8:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 8);

        sc.close();

    }
}