/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
package view;

import com.mycompany.biblioteca19do04.Historico;
import com.mycompany.biblioteca19do04.Livro;
import controller.ConPessoa;
import controller.ControllerBiblioteca;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author vitor
 */
/*
public class Biblioteca {
    
    public void iniciar(){
    
    ConPessoa conP = new ConPessoa();
        ControllerBiblioteca conB = new ControllerBiblioteca(conP);
        Scanner sc = new Scanner(System.in);
        int op;
        
        do{
        System.out.println("DIGITE UM NUMERO \n0-sair\n1-cadastra pessoa\n2-cadastra livro\n3-editar\n4-buscar\n5-deletar\n6-lista\n7-empresta\n8-devolver\n9-hsitrorico");
        op = sc.nextInt();
          sc.nextLine();
         switch(op){
         
             case 1:
                 adicionarPessoa(conP, sc);
                 break;
             case 2:
                 adicionarLivro(conB,sc);
                 break;
             case 3:
                 editar(conB,sc);
                 break;
             case 4:
                 buscar(conB,sc);
                 break;
             case 5:
                 deletar(conB,sc);
                 break;
             case 6:
                 listar(conB,sc);
                 break;
             case 7:
                 empresta(conB,conP,sc);
                 break;
             case 8:
                devolver(conB,conP,sc);
                break;
             case 9:
                 historico(conB,sc);
                 break;
         }
         
        }while(op != 0);
        
    }
    public  void adicionarPessoa(ConPessoa con, Scanner sc){
        System.out.println("DIGITE O NOME:: ");
        String nome = sc.nextLine();
        
        System.out.println("DIGITE A IDADE: ");
        int idade = sc.nextInt();
        sc.nextLine();
        
        con.cadastra(nome, idade);
        
    }
    
    public  void adicionarLivro(ControllerBiblioteca con, Scanner sc){
        
        System.out.println("DIGITE O NOME: ");
        String nome = sc.nextLine();
       
        System.out.println("DOGITE A DESCRICAO: ");
        String descricao = sc.nextLine();
      
        
        con.salvar(nome, descricao);
        
    }
    
    
    public  void editar(ControllerBiblioteca con, Scanner sc){
    
    
        System.out.println("DIGITE O ID DO LIVRO");
        int id = sc.nextInt();
          sc.nextLine();
        System.out.println("DIGITE O NOME: ");
        String nome = sc.nextLine();
       
        System.out.println("DOGITE A DESCRICAO: ");
        String descricao = sc.nextLine();
        
        
        boolean  resul = con.editar(id, nome, descricao);
        
        if(resul){
            System.out.println("sucesso");
            
        }else{System.out.println("erro");}
    }
    
    
    public  void buscar(ControllerBiblioteca con, Scanner sc){
        
      System.out.println("DIGITE O ID DO LIVRO");
        int id = sc.nextInt();
          sc.nextLine();
       Livro l = con.buscarId(id);
        
       if(l != null){
        System.out.println("\nNOME" + l.getNome() + "\nDESCRICAO: " + l.getDescricao());
       }else{System.out.println("NAO EXISTE LIVRO COM ESSE ID");}
    }
   
    public  void deletar(ControllerBiblioteca con, Scanner sc){
    
       System.out.println("DIGITE O ID DO LIVRO");
        int id = sc.nextInt();
          sc.nextLine();
       boolean res = con.deleta(id);
        
       if(res){
        System.out.println("SUCESSO");
       }else{System.out.println("ERRO, NAO EDISTE LIVRO COM ESSSE ID");}
    }
    
    public  void listar(ControllerBiblioteca con, Scanner sc){
    
      ArrayList<Livro>  lista = con.listar();
      if(lista.isEmpty()){System.out.println("lista vazia");
      
      return;
            }
      
      for(Livro l : lista){
          System.out.println("\nID" + l.getId() + "\nNOME: " + l.getNome() + "\nDESCRICAO: " + l.getDescricao());
      }
      
    }
    
    public  void empresta(ControllerBiblioteca con,ConPessoa conp, Scanner sc){
        System.out.println("DIGITE O ID DO LIVRO");
        int idl = sc.nextInt();
          sc.nextLine();
        System.out.println("DIGITE O ID DA PESSOA");
        int idp = sc.nextInt();
          sc.nextLine();
        con.empresta(conp, idp, idl);
    
    }
    
    public  void devolver(ControllerBiblioteca con,ConPessoa conp, Scanner sc){
        System.out.println("DIGITE O ID DO LIVRO");
        int idl = sc.nextInt();
          sc.nextLine();
        System.out.println("DIGITE O ID DA PESSOA");
        int idp = sc.nextInt();
          sc.nextLine();
        con.devolver(conp, idp, idl);
    
    }
    
    public  void historico(ControllerBiblioteca con, Scanner sc){
    
        System.out.println("DIGITE O ID DO LIVRO");
        int id = sc.nextInt();
          sc.nextLine();
        ArrayList<Historico> historicos = con.listarHistorico(id);
        
        if(historicos.isEmpty()){
            System.out.println("NAO HA HISTORICO");
            return;
        }
        
        for(Historico h: historicos){
            System.out.println("##########");
            System.out.println(h);
            System.out.println("##########");
        }
    }
}
**/