/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author vitor
 */
public class Conexao {
    private static String URL ; 
    private static String USER;
    private static String PASS;
    
    
     static{
         
     try {
      Properties prop = new Properties();
      InputStream input = Conexao.class.getClassLoader().getResourceAsStream("config.properties");
      
      if(input == null){ throw new RuntimeException("ARQUIVO NAO ENCONTRADO");}
    
        prop.load(input);
        
        URL = prop.getProperty("bd.url");
        USER = prop.getProperty("bd.user");
        PASS = prop.getProperty("bd.pass");
        
        } catch (IOException ex) {
         
          throw new RuntimeException("ERRO AO ACESSAR ARQUIVO", ex);
        }
   
     }
    
    
    public static Connection getConnection(){  
        
        try{
        return DriverManager.getConnection(URL,USER,PASS); 
        }catch(SQLException e){
         throw new RuntimeException("erro ao conecta com o banco", e);
       }
    }
}
