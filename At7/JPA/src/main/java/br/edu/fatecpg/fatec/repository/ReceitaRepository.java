package br.edu.fatecpg.fatec.repository;

import br.edu.fatecpg.fatec.model.Receita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReceitaRepository extends JpaRepository<Receita, Long> {

    // Nível 3: busca apenas receitas onde emPromocao = true
    @Query("SELECT r FROM Receita r WHERE r.emPromocao = true")
    List<Receita> buscarEmPromocao();
}
