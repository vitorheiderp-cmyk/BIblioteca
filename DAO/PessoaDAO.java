/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.Pessoa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author vitor
 */
public class PessoaDAO {
    
    public boolean cadastra(Pessoa p){
    
        String sql = "INSERT INTO Pessoa(nome,idade) VALUES (?,?)";
       
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
        
            ps.setString(1,p.getNome());
            ps.setInt(2,p.getIdade());
                   
            int linhas = ps.executeUpdate();
            
            return linhas > 0;
            
        }catch(SQLException e){
           throw new RuntimeException("erro ao cadastrar pessoa ", e);
        }
      
    }
    
    public boolean editar(Pessoa p){
    
       String sql = "UPDATE Pessoa SET  nome = ?, idade = ? WHERE idPessoa = ?";
       
       try(Connection con  = Conexao.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)){
          
           ps.setString(1, p.getNome());
           ps.setInt(2,p.getIdade());
         
           ps.setInt(3,p.getId());
           
           int linhas = ps.executeUpdate();
           
           return linhas > 0;
           
       }catch(SQLException e){
         throw new RuntimeException("erro ao editar pessoa ", e);
         
       }
    }
    
    public boolean deletar(int id){
    
      String sql = "DELETE FROM Pessoa where idPessoa = ?";
    
      try(Connection con = Conexao.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)){
         
          ps.setInt(1,id);
          
          int linha = ps.executeUpdate();
          return linha > 0;
      }catch(SQLException e){
       throw new RuntimeException("erro ao deletar pessoa ", e);
      }
      
    }
    public Pessoa buscarId(int id){
    
        String sql = "SELECT * FROM pessoa WHERE idPessoa = ?";
        
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
        
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
            if(rs.next()){
                Pessoa p = new Pessoa();
                p.setId(rs.getInt("idPessoa"));
                p.setNome(rs.getString("nome"));
                p.setidade(rs.getInt("idade"));
                p.setDebito(rs.getDouble("debito"));
                            
             return p;
            }else{return null;}
            
          }
        }catch(SQLException e){
         throw new RuntimeException("erro ao buscar pessoa", e);
        }
       
    }
    
    public ArrayList<Pessoa> retorna(){
    
        String sql = "SELECT * FROM Pessoa";
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
           
            while(rs.next()){
              Pessoa p = new Pessoa();
              
              p.setId(rs.getInt("idPessoa"));
              p.setNome(rs.getString("nome"));
              p.setidade(rs.getInt("idade"));
              p.setDebito(rs.getDouble("debito"));
              
              pessoas.add(p);
              
            }
        
        }catch(SQLException e){
        e.printStackTrace();
        throw new RuntimeException("erro ao,listar pessoas ", e);
        }
        
        return pessoas;
    }
    
    public boolean atualizaDebito(Pessoa p){
    
     String sql = "UPDATE pessoa SET debito = ? WHERE idPessoa = ?";
     
     try(Connection con = Conexao.getConnection();
          PreparedStatement ps = con.prepareStatement(sql) ){
     
         ps.setDouble(1,p.getDebito());
         ps.setInt(2,p.getId());
         
         int linhas = ps.executeUpdate();
         
         return linhas > 0;
     }catch(SQLException e){
       throw new RuntimeException("ERRO AO ATUALIZAR DEBITO", e);
     }
    
    }
}
