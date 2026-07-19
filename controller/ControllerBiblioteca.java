/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.LivroDAO;
import DTO.Emprestimo;
import DTO.Livro;
import DTO.Pessoa;
import java.util.ArrayList;
import service.LivroService;

/**
 *
 * @author vitor
 */
public class ControllerBiblioteca {
   
    private LivroDAO livro;
    private LivroService is;
    private ConPessoa con;
    public ControllerBiblioteca(ConPessoa con ){

    this.is = new LivroService();
    this.livro = new LivroDAO();
    this.con = con;
    }
    public boolean salvar(String nome, String descricao){
    
      if(nome.isEmpty() || descricao.isEmpty()){
       return  false;
      }
      
    
      Livro l = new Livro(nome, descricao);
  
      return livro.cadastra(l);
       
    }
    
    public Livro buscarId(int id){
    
        if(id < 0){return null;}
        
        return livro.buscarId(id);
        
    }
    
    
    public boolean editar(int id, String nome, String descri ){
         
      if(nome.isEmpty() || descri.isEmpty()){return false;}
     
      Livro l = new Livro(id,nome,descri);
      return livro.editar(l);
    }
    
    
    public boolean deleta(int id){
      Livro l = livro.buscarId(id);
      
      if(l == null){  return false;}
      
      
     return  livro.deletar(id);
    }
    
    /*public ArrayList<Emprestimo> listarHistorico(int idL){
    
        Livro l = buscarId(idL);
        
       //crie um codigo no dao para buscar emprestimos do livro, mas isso tembem significa uma tela para isso
       // if(l == null){return new ArrayList<>();}
       // return l.listaHistorico();
        
    }*/
    
    public boolean empresta( int idp, int idl){
       Pessoa p = con.buscarId(idp);
       
       Livro l = buscarId(idl);
       
       if(p == null || l == null){return false;}
       
 
       
      return is.empresta(p,l);
       
    }
    
  public boolean devolver(int idp, int idl){
       Pessoa p = con.buscarId(idp);
       
       Livro l = livro.buscarId(idl);
       
       if(p == null || l == null){return false;}
       
     
      return is.devolver(p,l);
       
    }
 
    
    public ArrayList<Livro> listar(){
    return livro.retorna();

    }
    
    public boolean pendente(){
    
     return is.verificaPendencia();
    }
}
