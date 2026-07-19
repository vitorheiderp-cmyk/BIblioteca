/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;


import java.util.ArrayList;

/**
 *
 * @author vitor
 */
public class Livro {
    private int id;
    private String nome;
    private String descricao;
    private Status estatus;
   
  
   
    public Livro(){}
    
    public Livro(int id, String nome, String descricao){
     this.id = id;
     this.nome = nome;
     this.descricao = descricao;
     this.estatus = Status.DISPONIVEL;
  
     
    }

    public Livro(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

   
    public Status getEstatus() {
        return estatus;
    }

    public void empresta() {
        this.estatus = Status.EMPRESTADO;
    }
    
    public void devolver(){
       this.estatus = Status.DISPONIVEL;
    }

    public void setEstatus(Status estatus) {
        this.estatus = estatus;
    }
    
    
    public int getId(){
    return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    
    public String getNome(){
    return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public void setNome(String nome){
     this.nome = nome; 
    }
    

 
    public String toString(){
    return "id: " + this.getId() + "\nnome: " 
            + this.getNome() + "\ndescricao: " + this.getDescricao() + "\nEmprestado: " + this.getEstatus();
    
    }
}