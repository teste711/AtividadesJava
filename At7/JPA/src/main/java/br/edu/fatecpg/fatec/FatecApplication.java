package br.edu.fatecpg.fatec;

import br.edu.fatecpg.fatec.model.Aluno;
import br.edu.fatecpg.fatec.model.Receita;
import br.edu.fatecpg.fatec.repository.AlunoRepository;
import br.edu.fatecpg.fatec.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

// CommandLineRunner: faz o método run() ser executado automaticamente ao iniciar a aplicação
// É o equivalente ao main() das atividades anteriores — aqui o Spring gerencia o ciclo de vida
@SpringBootApplication
public class FatecApplication implements CommandLineRunner {

    // @Autowired injeta os repositórios automaticamente (mesmo padrão usado na At4 e At5)
    @Autowired
    private AlunoRepository rep;

    @Autowired
    private ReceitaRepository receitaRep;

    public static void main(String[] args) {
        SpringApplication.run(FatecApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // Limpa os dados anteriores para evitar erro de unique constraint ao rodar novamente
        rep.deleteAll();
        receitaRep.deleteAll();

        // =========================================================
        // NÍVEL 1 — BÁSICO
        // =========================================================
        System.out.println("\n========== NÍVEL 1 - BÁSICO ==========");

        // Cadastra 6 alunos (os 3 primeiros do base + 3 novos com dados diferentes)
        Aluno a1 = new Aluno("Ale",     "123.456.789-01", "MAT001", "ale@fatec.edu.br");
        Aluno a2 = new Aluno("Maria",   "321.456.789-02", "MAT002", "maria@fatec.edu.br");
        Aluno a3 = new Aluno("Joao",    "222.456.789-03", "MAT003", "joao@fatec.edu.br");
        // Nível 1: mais 3 alunos com dados diferentes
        Aluno a4 = new Aluno("Carla",   "444.456.789-04", "MAT004", "carla@fatec.edu.br");
        Aluno a5 = new Aluno("Lucas",   "555.456.789-05", "MAT005", "lucas@fatec.edu.br");
        Aluno a6 = new Aluno("Beatriz", "666.456.789-06", "MAT006", "beatriz@fatec.edu.br");

        // rep.save(): INSERT no banco — o JPA gera o SQL automaticamente
        rep.save(a1);
        rep.save(a2);
        rep.save(a3);
        rep.save(a4);
        rep.save(a5);
        rep.save(a6);

        // Nível 1: exibe apenas nome e e-mail — SEM usar toString()
        System.out.println("\n--- Lista de Alunos (Apenas Nome e E-mail) ---");
        List<Aluno> alunos = rep.findAll();
        for (Aluno aluno : alunos) {
            System.out.println("Nome: " + aluno.getNome() + " | E-mail: " + aluno.getEmail());
        }

        // =========================================================
        // NÍVEL 2 — INTERMEDIÁRIO
        // =========================================================
        System.out.println("\n========== NÍVEL 2 - INTERMEDIÁRIO ==========");

        // Nível 2: busca por nome via JPQL
        System.out.println("\n--- Buscando Alunos com nome 'Maria' (via JPQL) ---");
        List<Aluno> buscaNome = rep.buscarPorNome("Maria");
        buscaNome.forEach(System.out::println);

        // Nível 2: findById() — retorna Optional para tratar o caso de ID inexistente
        // Usamos o ID do primeiro aluno salvo (gerado pelo banco) em vez de hardcoded 1L
        Long idPrimeiro = alunos.get(0).getId();
        System.out.println("\n--- Buscando Aluno pelo ID " + idPrimeiro + " ---");
        Optional<Aluno> alunoId = rep.findById(idPrimeiro);
        alunoId.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Aluno não encontrado.")
        );

        // Nível 2: deleteById() — remove o segundo aluno da lista
        Long idSegundo = alunos.get(1).getId();
        System.out.println("\n--- Removendo Aluno com ID " + idSegundo + " ---");
        rep.deleteById(idSegundo);
        System.out.println("Aluno removido com sucesso!");

        // Confirmação: findAll() após a remoção
        System.out.println("\n--- Lista Atualizada Após Remoção ---");
        rep.findAll().forEach(System.out::println);

        // =========================================================
        // NÍVEL 3 — AVANÇADO: Receitas em Promoção
        // =========================================================
        System.out.println("\n========== NÍVEL 3 - AVANÇADO ==========");

        // Cadastra 5 receitas, algumas com emPromocao = true
        Receita r1 = new Receita("Bolo de Chocolate",  "Sobremesa",      25.50, true);
        Receita r2 = new Receita("Lasanha Bolonhesa",  "Prato Principal", 45.00, false);
        Receita r3 = new Receita("Salada Caesar",      "Entrada",         18.90, true);
        Receita r4 = new Receita("Sopa de Cebola",     "Entrada",         15.00, false);
        Receita r5 = new Receita("Pudim de Leite",     "Sobremesa",       12.00, true);

        receitaRep.save(r1);
        receitaRep.save(r2);
        receitaRep.save(r3);
        receitaRep.save(r4);
        receitaRep.save(r5);

        // Busca apenas as receitas com emPromocao = true via JPQL
        System.out.println("\n--- Receitas em Promoção ---");
        List<Receita> receitasPromo = receitaRep.buscarEmPromocao();
        receitasPromo.forEach(r ->
                System.out.println("Nome: " + r.getNome()
                        + " | Categoria: " + r.getCategoria()
                        + " | Preço: R$" + r.getPreco())
        );
    }
}
