/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package DAO;

import DTO.Livro;
import DTO.Status;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author vitor
 */

public class LivroDAO {
    private ArrayList<Livro> livros;
    
    public LivroDAO(){
    this. livros = new ArrayList<>();
    }
    
    public boolean cadastra(Livro l){
        
        String sql = "INSERT INTO Livro (nome,descricao) VALUES (?, ?)";
            
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
        
           ps.setString(1, l.getNome());
           ps.setString(2, l.getDescricao());
           
          int linhas = ps.executeUpdate();
           
         return linhas > 0;
        }catch(SQLException e){
          throw new RuntimeException("ERRO AO SALVAR NO BANCO ", e);
        }
   
    }
    
    public Livro buscarId(int id){
      String sql = "SELECT * FROM livro WHERE idlivro = ?";
      
      try(Connection con = Conexao.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)){
      
          ps.setInt(1, id);
          
         try(ResultSet rs = ps.executeQuery()){
            
             if(rs.next()){
                Livro l = new Livro();
                l.setId(rs.getInt("idLivro"));
                l.setNome(rs.getString("nome"));
                l.setDescricao(rs.getString("descricao"));
                String estatus = rs.getString("estatus");
                l.setEstatus(Status.valueOf(estatus));
                 
                return l;
             }else{
              return null;
             }
         }
      } catch(SQLException e){
          e.printStackTrace();
        throw new RuntimeException("ERRO AO BUSCAR ID NO BANCO ", e);
      }
    }
    
    public boolean editar(Livro l){
      
      String sql = "UPDATE livro SET nome = ?, descricao = ? WHERE idlivro = ?";
      
      try(Connection con = Conexao.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)){
          
          ps.setString(1,l.getNome());
          ps.setString(2, l.getDescricao());
          ps.setInt(3,l.getId());
          
          int linha = ps.executeUpdate();
          
          return linha > 0;
      
      }catch(SQLException e){
        throw new RuntimeException("ERRO AO EDITAR NO BANCO", e);
      }
    }
    
    public boolean deletar(int id){
    
        String sql = "DELETE FROM livro WHERE idlivro = ?";
        
        try(Connection con = Conexao.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
           
            ps.setInt(1, id);
            
            int linhas = ps.executeUpdate();
            
            return linhas > 0;
        }catch(SQLException e){
         throw new RuntimeException("ERRO AO DELETAR DO BANCO", e);
        }
    }
    public boolean mudarEstatus(Livro l){
    
      String sql = "UPDATE livro SET estatus = ?  WHERE idLivro = ?";
      
      try(Connection con = Conexao.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)){
      
          ps.setString(1, l.getEstatus().name());
          ps.setInt(2,l.getId());
          
          int linhas = ps.executeUpdate();
          
          return linhas > 0;
          
      }catch(SQLException e){
        throw new RuntimeException("ERRO AO MUDAR ESTATUS NO BANCO" ,e);
      }
    }
    
    public ArrayList<Livro> retorna(){
       ArrayList<Livro> livros = new ArrayList<>();
       
        String sql = " SELECT * FROM livro";
        
        try(Connection con = Conexao.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
        
             while(rs.next()){
                 Livro l = new Livro();
             
                 l.setId(rs.getInt("idLivro"));
                 l.setNome(rs.getString("nome"));
                 l.setDescricao(rs.getString("descricao"));
                 Status estatus = Status.valueOf(rs.getString("estatus"));
                 l.setEstatus(estatus);
                 
                 livros.add(l);
                 
             }
        
             return livros;
        }catch(SQLException e){
          throw new RuntimeException("ERRO AO LISTAR DO BANCO ", e);
        }
    }
   
}
