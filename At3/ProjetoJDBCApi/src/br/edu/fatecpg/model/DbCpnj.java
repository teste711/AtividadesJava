package br.edu.fatecpg.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DbCpnj {
    private connection Conexao;

    public DbCpnj(){
        this.conexao = Conexao.pegarConexao();
    }

    public void adicionar(Empresa empresa){
        String sql = "INSERT INTO empresa(cnpj, razao_social, nome, cep, logradouro) VALUES (?,?,?,?,?,?)";

        try{
            PreparedStatement stmt = conexao.prepareStatement(sql);

            stmt.setString(1, empresa.getCnpj());
            stmt.setString(2, empresa.getRazao_social());
            stmt.setInt(3, empresa.getNome_fantasia());
            stmt.setInt(4, empresa.getLogradouro());

            stmt.execute();
            stmt.close();

            System.out.println("Empresa '" + tarefa.getTitulo() + "' salva com sucesso!");
        } catch (SQLException e){
            throw new RuntimeException("Erro ao salvar a empresa!", e);
        }
    }
}
