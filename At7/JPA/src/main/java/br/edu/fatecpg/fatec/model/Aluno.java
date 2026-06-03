package br.edu.fatecpg.fatec.model;

import jakarta.persistence.*;

// @Entity: informa ao JPA que esta classe representa uma tabela no banco
// @Table: define o nome da tabela (caso não seja definido, usa o nome da classe)
@Entity
@Table(name = "tb_alunos")
public class Aluno {

    // @Id: chave primária
    // @GeneratedValue: valor gerado automaticamente (auto-incremento no PostgreSQL)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column: mapeia o atributo para uma coluna com nome diferente no banco
    @Column(name = "nome_completo")
    private String nome;

    // unique = true: garante que não existam dois alunos com o mesmo CPF
    @Column(unique = true)
    private String cpf;

    // Nível 1: atributo matricula com @Column(unique = true)
    @Column(unique = true)
    private String matricula;

    private String email;

    // Construtor vazio obrigatório para o JPA instanciar a classe via reflexão
    public Aluno() {
    }

    public Aluno(String nome, String cpf, String matricula, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
        this.email = email;
    }

    // ----- Getters e Setters -----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", matricula='" + matricula + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
