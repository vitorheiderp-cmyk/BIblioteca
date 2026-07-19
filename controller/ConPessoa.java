/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import DAO.EmprestimoDAO;
import DAO.LivroDAO;
import DAO.PessoaDAO;
import DTO.Emprestimo;
import DTO.Pessoa;
import java.util.ArrayList;
/**
 *
 * @author vitor
 */
public class ConPessoa {
   private EmprestimoDAO em;
   private PessoaDAO pessoa;
   public ConPessoa(){
   this.em = new EmprestimoDAO();
   this.pessoa = new PessoaDAO();
   }
   
   
   public boolean cadastra(String nome, int idade){
   
       if(nome.isBlank() || idade < 15){
          
       return false;
       }
       
      
       Pessoa p = new Pessoa(nome, idade);
       
        pessoa.cadastra(p);
        return true;
   
   }
   
   
   public boolean editar(int id,String nome, int idade){
   
    if(id < 0 || nome.isBlank() || idade < 15){ return false;}
   
    Pessoa p = new Pessoa(id, nome, idade);
     
    return pessoa.editar(p);
     
   }
   
   public boolean deletar(int id){
   
    if(id < 0){return false;}
    
    try{
        
    return pessoa.deletar(id);
    
    }catch(RuntimeException e){
     return false;
    }
    
   }
   
   public ArrayList<Emprestimo> listarEmprstimo(int id){
   
      if(id < 1){
      return new ArrayList<>();
      }
      
 
 
      
      return em.listarPorPessoa(id);
      
   }
   
   public Pessoa buscarId(int id){
     
     return pessoa.buscarId(id);
   }
   
   public ArrayList<Pessoa> lista(){
    return pessoa.retorna();
   }
}
