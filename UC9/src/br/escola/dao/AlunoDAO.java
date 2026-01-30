/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.escola.dao;

import br.escola.config.ConectionFactory;
import br.escola.model.Aluno;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;

/**
 *
 * @author GABRIELASILVADAROSA
 */
public class AlunoDAO {

    public void cadastrar(Aluno aluno) {
        String sql = "INSERT INTO alunos (nome) VALUES(?)";

        try (Connection conn = ConectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setString(1, aluno.getNome());
            stmt.executeUpdate();
        } 
        
        catch (Exception e) 
        {
           throw new RuntimeException("Erro ao cadastrar aluno", e);
        }

    }
        
    public List<Aluno> list()
    {
        String sql = "SELECT id, nome FROM alunos";
        List<Aluno> alunos = new ArrayList<>();
        
        try (Connection conn = ConectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                
                Aluno aluno = new Aluno(id, nome);
                alunos.add(aluno);
            }
        } catch (Exception e) 
        {
            throw  new RuntimeException("Erro ao listar alunos", e);
            
        }
        return  alunos;
    }
}
