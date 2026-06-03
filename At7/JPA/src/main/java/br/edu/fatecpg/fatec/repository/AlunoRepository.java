package br.edu.fatecpg.fatec.repository;

import br.edu.fatecpg.fatec.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// JpaRepository<Aluno, Long>: fornece save(), findAll(), findById(), deleteById() etc.
// O Spring gera a implementação automaticamente em tempo de execução
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // Nível 2: query JPQL personalizada para buscar alunos pelo nome
    // JPQL usa nomes da CLASSE Java (Aluno, a.nome), não da tabela SQL (tb_alunos, nome_completo)
    @Query("SELECT a FROM Aluno a WHERE a.nome = :nome")
    List<Aluno> buscarPorNome(@Param("nome") String nome);
}
