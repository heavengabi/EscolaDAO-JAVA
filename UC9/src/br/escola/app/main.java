/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.escola.app;
import br.escola.model.Aluno;
import br.escola.dao.AlunoDAO;

import java.util.Scanner;

/**
 *
 * @author GABRIELASILVADAROSA
 */
public class main {
    public static void main(String[] args) 
    {
         Scanner sc = new Scanner(System.in);
         
         AlunoDAO dao = new AlunoDAO();
         System.out.println("Quantos alunos deseja cadastrar?");
         int quant = sc.nextInt();
         sc.nextLine();
         
         for (int i = 1; i <= quant; i++){
             System.out.println("Digite o nome do aluno" + i +" :");
             String nome = sc.nextLine();
             
             Aluno aluno = new Aluno(nome);
             
             dao.cadastrar(aluno);
             
             
         
         
    }
         System.out.println("\n===ALUNOS CADASTRADOS===");
          dao.list().forEach(aluno ->
         {
             System.out.println(aluno.getId() + " - " + aluno.getNome());
         });   
    sc.close();
}
}