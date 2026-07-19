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
public class Pessoa {
    private int id;
    private String nome;
    private int idade;
    private double debito;
    
    
    
    public Pessoa(){
    
    }

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.debito = 0;
      
    }
    
    public Pessoa(int id, String nome, int idade){
    this.id = id;
    this.nome = nome;
    this.idade = idade;
    this.debito = 0;
    
    }


    
    public double getDebito() {
        return debito;
    }

    public void setDebito(double debito) {
        this.debito = debito;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome(){
    return nome;
    }
    
    public int getIdade(){
    return idade;
    }
    
    public void setNome(String nome){
      this.nome = nome;
    
    }
    
    public void setidade(int idade){
    this.idade = idade;
    }
     
   
    public String toString(){
    
    return "\nNome: " + this.getNome() + "\nIdade: " + this.getIdade();
    }
}
