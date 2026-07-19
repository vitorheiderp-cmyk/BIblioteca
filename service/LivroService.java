/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import DAO.EmprestimoDAO;
import DAO.LivroDAO;
import DAO.PessoaDAO;
import DTO.Emprestimo;
import DTO.Livro;
import DTO.Pessoa;
import DTO.Status;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;


/**
 *
 * @author vitor
 */
public class LivroService {
    EmprestimoDAO emprestimo;
    LivroDAO livro;
    PessoaDAO pessoa;
            
    public LivroService(){
     this.emprestimo = new EmprestimoDAO();
     this.livro = new LivroDAO();
     this.pessoa = new PessoaDAO();
    }
    
    public boolean empresta(Pessoa p, Livro l){
    
       if(p.getDebito() >= 6 || l.getEstatus().equals(Status.EMPRESTADO)){
           
           throw new RuntimeException("PESSOA DEVE MUITO E É CALOTEIRO");
       
       }
    
       LocalDate hoje = LocalDate.now();
       LocalDate devolver = hoje.plusDays(7);
       
       Emprestimo em = new Emprestimo(l,p,Status.EMPRESTADO,hoje,devolver);
       
       l.setEstatus(Status.EMPRESTADO);
       
       if(livro.mudarEstatus(l)){
        return emprestimo.empresta(em);
       }
       
       return false;
    }
    
    public boolean devolver(Pessoa p, Livro l){
    
       if(l.getEstatus().equals(Status.DISPONIVEL)){
          
           return false;}
    
       Emprestimo em = emprestimo.buscarPorId(p, l);
       
       if(em == null){
           
           return false;}
      
       if(em.getEstatus().equals(Status.PENDENTE)){
          double multa = calculoMulta(em.getDataDevolucao());
          p.setDebito(p.getDebito()+multa);
          pessoa.atualizaDebito(p);  
       }
      
       l.devolver();
       livro.mudarEstatus(l);
        
       em.setEstatus(Status.DEVOLVIDO); 
       
       return emprestimo.devolver(em);
          
    }
    
    private double calculoMulta(LocalDate devolucao){
    
        LocalDate hoje = LocalDate.now();
        
        long dias = ChronoUnit.DAYS.between(devolucao,hoje);
        
        if(dias > 0){
          return dias * 2;
        }
        
       return dias;
    }
    
    public boolean verificaPendencia(){
    
       ArrayList<Emprestimo> empres = emprestimo.listaEmprestimosEmprestado();
       
     
       if(empres.isEmpty()){return false;}
       
       LocalDate hoje = LocalDate.now();
       
       for(Emprestimo em: empres){
       
         if(em.getDataDevolucao().isBefore(hoje)){
            emprestimo.pendente(em);
         }
       }
       return true;
    }
}
