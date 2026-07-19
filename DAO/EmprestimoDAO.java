/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.Emprestimo;
import DTO.Livro;
import DTO.Pessoa;
import DTO.Status;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;


/**
 *
 * @author vitor
 */
public class EmprestimoDAO {
     private PessoaDAO p;
     private LivroDAO l;
     
     public EmprestimoDAO(){
      this.p = new PessoaDAO();
      this.l = new LivroDAO();
     
     }
     
    public boolean empresta(Emprestimo em){
    
       String sql = "INSERT INTO emprestimo (idPessoa, idLivro, status, dataDevolucao, dataEmprestado) VALUES (?,?,?,?,?)";
       
       try(Connection con = Conexao.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)){
       
           ps.setInt(1,em.getPessoa().getId());
           ps.setInt(2, em.getLivro().getId());
           ps.setString(3,em.getEstatus().name());
           ps.setObject(4,Date.valueOf(em.getDataDevolucao()));
           ps.setObject(5,em.getDataEmprestimo());
           
          int linhas = ps.executeUpdate();
           
         return linhas > 0;
         
       }catch(SQLException e){
         throw new RuntimeException("ERRO AO ADICIONAR EMPRESTIMO NO BANCO", e);
       }
                
    }
    
    public boolean devolver(Emprestimo em){
    
        String sql = "UPDATE emprestimo SET status = ?  WHERE idPessoa = ? AND idLivro = ? AND IN('EMPRESTADO','PENDENTE')";
        
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
        
            ps.setString(1,em.getEstatus().name());
            ps.setInt(2, em.getPessoa().getId());
            ps.setInt(3, em.getLivro().getId());
        
           int linhas = ps.executeUpdate();
            
           return linhas > 0;
           
        }catch(SQLException e){
          throw new RuntimeException("ERRO AO DEVOLVER EMP´RESTIMO NO BANCO", e);
        
        }
        
    }
    
    public ArrayList<Emprestimo> listarPorPessoa(int idp){
    
         String sql = "SELECT * FROM emprestimo WHERE idPessoa = ?";
         
         ArrayList<Emprestimo> emprestimos = new ArrayList<>();
         
         
         try(Connection con = Conexao.getConnection();
              PreparedStatement ps = con.prepareStatement(sql)){
          
             ps.setInt(1, idp);
             
             try(ResultSet rs = ps.executeQuery()){
              
              while(rs.next()){
               int id = rs.getInt("idEmprestimo");
               Pessoa pessoa = p.buscarId(rs.getInt("idPessoa"));
               Livro livro = l.buscarId(rs.getInt("idLivro"));
               String estatus = rs.getString("status");
               LocalDate dataDevolucao = rs.getObject("dataDevolucao", LocalDate.class);
               LocalDate dataEmprestimo = rs.getObject("dataEmprestado", LocalDate.class);
               
               Emprestimo em = new Emprestimo(id,livro,pessoa,Status.valueOf(estatus),dataEmprestimo, dataDevolucao );
             
                emprestimos.add(em);
                
              }
              
              return emprestimos;
              
            }  
         }catch(SQLException e){
           throw new RuntimeException("ERRO AO LISTA EMPRESTIMOS DE PESSOA D0 BANDO", e);
        }
    }
    
    public Emprestimo buscarPorId(Pessoa pessoa, Livro livro){
    
        String sql = "SELECT * FROM emprestimo WHERE idLivro = ? AND idPessoa = ? AND status IN('EMPRESTADO', 'PENDENTE')";
        
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
         
            ps.setInt(1, livro.getId());
            ps.setInt(2, pessoa.getId());
            
            try(ResultSet rs = ps.executeQuery()){
            
              if(rs.next()){
                int id = rs.getInt("idEmprestimo");
                String status = rs.getString("status");
                LocalDate emprestado = rs.getObject("dataEmprestado", LocalDate.class);
                LocalDate devolucao = rs.getObject("dataDevolucao", LocalDate.class);
                  
                Emprestimo em = new Emprestimo(id,livro,pessoa,Status.valueOf(status),emprestado,devolucao);
                
                return em;
              }
              
              return null;
            } 
        }catch(SQLException e){
        throw new RuntimeException("ERRO AO BSUCAR POR ID NO BANCO", e);
        }
    }
    
    public ArrayList<Emprestimo> listaEmprestimosEmprestado(){
    
        String sql = "SELECT * FROM emprestimo WHERE status = 'emprestado'";
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
        
              while(rs.next()){
                int id = rs.getInt("idEmprestimo");
                Pessoa pessoa = p.buscarId(rs.getInt("idpessoa"));
                Livro livro = l.buscarId(rs.getInt("idLivro"));
                String estatus = rs.getString("status");
                LocalDate emprestimo = rs.getObject("dataEmprestado", LocalDate.class);
                LocalDate devolucao = rs.getObject("dataDevolucao", LocalDate.class);
                Emprestimo em = new Emprestimo(id,livro,pessoa,Status.valueOf(estatus), emprestimo, devolucao);
                    
                emprestimos.add(em);
                
              }
          
              return emprestimos;
        }catch(SQLException e){
         throw new RuntimeException("ERRO AO LISTA EMPRESTIMOS COM ESTATUS EMPRESTADO", e);
        
        }
    
    }
    public boolean pendente(Emprestimo em){
    
      String sql = "UPDATE emprestimo SET status = 'PENDENTE' WHERE idEmprestimo = ?";
      
      try(Connection con = Conexao.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)){
      
          ps.setInt(1, em.getId());
          
          int linhas = ps.executeUpdate();
          
          return linhas > 0;
          
      }catch(SQLException e){
       throw new RuntimeException("ERRO AO MUDAR ESTATU PENDENTE", e);
      }
    
    }
    
    
}
