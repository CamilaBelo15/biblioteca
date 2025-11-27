package com.biblioteca.model;

public class Employee extends Person {
    private String cargo;
    private String login;
    private String senha;

    public Employee() {}

    public Employee(int id, String nome, String email, String telefone, String cargo, String login, String senha) {
        super(id, nome, email, telefone);
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", nome='" + nome + "', cargo='" + cargo + "'}";
    }
}
