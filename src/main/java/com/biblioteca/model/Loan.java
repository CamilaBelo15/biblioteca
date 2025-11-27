package com.biblioteca.model;

import java.time.LocalDate;

public class Loan {
    private int id;
    private int bookId;
    private int userId;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private String status; // "pendente", "devolvido"

    public Loan() {}

    public Loan(int id, int bookId, int userId, LocalDate dataEmprestimo, LocalDate dataDevolucao, String status) {
        this.id = id;
        this.bookId = bookId;
        this.userId = userId;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
    }

    // getters e setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Loan{id=" + id + ", bookId=" + bookId + ", userId=" + userId + ", dataEmprestimo=" + dataEmprestimo + ", dataDevolucao=" + dataDevolucao + ", status=" + status + "}";
    }
}
