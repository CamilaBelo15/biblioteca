package com.biblioteca.model;

public class User extends Person {
    private String cpf;

    public User() {}

    public User(int id, String nome, String email, String telefone, String cpf) {
        super(id, nome, email, telefone);
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    @Override
    public String toString() {
        return "User{id=" + id + ", nome='" + nome + "', email='" + email + "', telefone='" + telefone + "', cpf='" + cpf + "'}";
    }
}
