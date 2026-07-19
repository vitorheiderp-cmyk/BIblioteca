/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;
// futuramente em vez de emprestado vai ser um enum###

import java.time.LocalDate;

/**
 *
 * @author vitor
 */
public class Emprestimo {
    private int id;
    private Livro livro;
    private Pessoa pessoa;
    private Status estatus;
    private LocalDate dataImprestimo;
    private LocalDate dataDevolucao;
    
    public Emprestimo(Livro livro, Pessoa pessoa, Status estatus, LocalDate dataImprestimo, LocalDate dataDevolucao ){
    this.livro = livro;
    this.pessoa = pessoa;
    this.estatus = estatus;
    this.dataImprestimo = dataImprestimo;
    this.dataDevolucao = dataDevolucao;
    
    
    }

    public Emprestimo(int id, Livro livro, Pessoa pessoa, Status estatus, LocalDate dataImprestimo, LocalDate dataDevolucao) {
        this.id = id;
        this.livro = livro;
        this.pessoa = pessoa;
        this.estatus = estatus;
        this.dataImprestimo = dataImprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    
    public int getId() {
        return id;
    }

    
    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }
    
    public LocalDate getDataEmprestimo(){
       return dataImprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
    
    
    
    public Status getEstatus() {
        return estatus;
    }

    public void setEstatus(Status estatus) {
        this.estatus = estatus;
    }
    
    public String toString(){
    return "\nlivros: " + this.getLivro().getNome() + "\nPesssoa: " + this.getPessoa().getNome() + "\nEstado: " + this.getEstatus() + "\nData de emprestimo: " + getDataEmprestimo()
            + "\nData de devolucao: " + this.getDataDevolucao();
    }
}
