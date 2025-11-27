package com.biblioteca.app;

import com.biblioteca.dao.BookDAO;
import com.biblioteca.dao.UserDAO;
import com.biblioteca.dao.EmployeeDAO;
import com.biblioteca.dao.LoanDAO;
import com.biblioteca.model.*;
import com.biblioteca.util.Console;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class Main {

    private static final BookDAO bookDAO = new BookDAO();
    private static final UserDAO userDAO = new UserDAO();
    private static final EmployeeDAO empDAO = new EmployeeDAO();
    private static final LoanDAO loanDAO = new LoanDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Sistema Biblioteca (simples) ===");
            System.out.println("1. Livros  2. Usuários  3. Funcionários  4. Empréstimos  0. Sair");
            int op = Console.readInt("Escolha: ");
            switch (op) {
                case 1: menuLivros(); break;
                case 2: menuUsuarios(); break;
                case 3: menuFuncionarios(); break;
                case 4: menuEmprestimos(); break;
                case 0: System.out.println("Encerrando..."); return;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private static void menuLivros() {
        try {
            System.out.println("\n--- Livros ---");
            System.out.println("1. Listar 2. Inserir 3. Atualizar 4. Remover 0. Voltar");
            int op = Console.readInt("Escolha: ");
            switch (op) {
                case 1:
                    List<Book> livros = bookDAO.findAll();
                    livros.forEach(System.out::println);
                    break;
                case 2:
                    Book b = new Book();
                    b.setTitulo(Console.readLine("Título: "));
                    b.setAutor(Console.readLine("Autor: "));
                    b.setEditora(Console.readLine("Editora: "));
                    b.setGenero(Console.readLine("Gênero: "));
                    b.setAno(Console.readInt("Ano: "));
                    b.setIsbn(Console.readLine("ISBN: "));
                    b.setQuantidadeDisponivel(Console.readInt("Quantidade disponível: "));
                    bookDAO.insert(b);
                    System.out.println("Inserido: " + b);
                    break;
                case 3:
                    int idUp = Console.readInt("ID do livro: ");
                    Book lu = bookDAO.findById(idUp);
                    if (lu == null) { System.out.println("Livro não encontrado."); break; }
                    lu.setTitulo(Console.readLine("Título ("+lu.getTitulo()+"): "));
                    lu.setAutor(Console.readLine("Autor ("+lu.getAutor()+"): "));
                    lu.setQuantidadeDisponivel(Console.readInt("Quantidade disponível ("+lu.getQuantidadeDisponivel()+"): "));
                    bookDAO.update(lu);
                    System.out.println("Atualizado.");
                    break;
                case 4:
                    int idDel = Console.readInt("ID do livro a remover: ");
                    bookDAO.delete(idDel);
                    System.out.println("Removido.");
                    break;
                case 0: return;
                default: System.out.println("Inválido.");
            }
        } catch (SQLException e) {
            System.err.println("Erro BD: " + e.getMessage());
        }
    }

    private static void menuUsuarios() {
        try {
            System.out.println("\n--- Usuários ---");
            System.out.println("1. Listar 2. Inserir 3. Atualizar 4. Remover 0. Voltar");
            int op = Console.readInt("Escolha: ");
            switch (op) {
                case 1:
                    userDAO.findAll().forEach(System.out::println);
                    break;
                case 2:
                    User u = new User();
                    u.setNome(Console.readLine("Nome: "));
                    u.setEmail(Console.readLine("Email: "));
                    u.setCpf(Console.readLine("CPF: "));
                    u.setTelefone(Console.readLine("Telefone: "));
                    userDAO.insert(u);
                    System.out.println("Inserido: " + u);
                    break;
                case 3:
                    int idUp = Console.readInt("ID usuário: ");
                    User uu = userDAO.findById(idUp);
                    if (uu == null) { System.out.println("Usuário não encontrado."); break; }
                    uu.setNome(Console.readLine("Nome ("+uu.getNome()+"): "));
                    uu.setEmail(Console.readLine("Email ("+uu.getEmail()+"): "));
                    userDAO.update(uu);
                    System.out.println("Atualizado.");
                    break;
                case 4:
                    int idDel = Console.readInt("ID usuário a remover: ");
                    userDAO.delete(idDel);
                    System.out.println("Removido.");
                    break;
                case 0: return;
                default: System.out.println("Inválido.");
            }
        } catch (SQLException e) {
            System.err.println("Erro BD: " + e.getMessage());
        }
    }

    private static void menuFuncionarios() {
        try {
            System.out.println("\n--- Funcionários ---");
            System.out.println("1. Listar 2. Inserir 3. Atualizar 4. Remover 0. Voltar");
            int op = Console.readInt("Escolha: ");
            switch (op) {
                case 1:
                    empDAO.findAll().forEach(System.out::println);
                    break;
                case 2:
                    Employee em = new Employee();
                    em.setNome(Console.readLine("Nome: "));
                    em.setCargo(Console.readLine("Cargo: "));
                    em.setLogin(Console.readLine("Login: "));
                    em.setSenha(Console.readLine("Senha: "));
                    em.setEmail(Console.readLine("Email: "));
                    em.setTelefone(Console.readLine("Telefone: "));
                    empDAO.insert(em);
                    System.out.println("Inserido: " + em);
                    break;
                case 3:
                    int idUp = Console.readInt("ID funcionário: ");
                    Employee ee = empDAO.findById(idUp);
                    if (ee == null) { System.out.println("Não encontrado."); break; }
                    ee.setNome(Console.readLine("Nome ("+ee.getNome()+"): "));
                    ee.setCargo(Console.readLine("Cargo ("+ee.getCargo()+"): "));
                    empDAO.update(ee);
                    System.out.println("Atualizado.");
                    break;
                case 4:
                    int idDel = Console.readInt("ID funcionário a remover: ");
                    empDAO.delete(idDel);
                    System.out.println("Removido.");
                    break;
                case 0: return;
                default: System.out.println("Inválido.");
            }
        } catch (SQLException e) {
            System.err.println("Erro BD: " + e.getMessage());
        }
    }

    private static void menuEmprestimos() {
        try {
            System.out.println("\n--- Empréstimos ---");
            System.out.println("1. Listar 2. Registrar empréstimo 3. Registrar devolução 4. Remover 0. Voltar");
            int op = Console.readInt("Escolha: ");
            switch (op) {
                case 1:
                    loanDAO.findAll().forEach(System.out::println);
                    break;
                case 2:
                    int bookId = Console.readInt("ID do livro: ");
                    int userId = Console.readInt("ID do usuário: ");
                    LocalDate hoje = LocalDate.now();
                    LocalDate devolucao = hoje.plusDays(7);
                    Loan l = new Loan();
                    l.setBookId(bookId);
                    l.setUserId(userId);
                    l.setDataEmprestimo(hoje);
                    l.setDataDevolucao(devolucao);
                    l.setStatus("pendente");
                    loanDAO.insert(l);
                    System.out.println("Empréstimo registrado: " + l);
                    break;
                case 3:
                    int loanId = Console.readInt("ID do empréstimo: ");
                    Loan ln = loanDAO.findById(loanId);
                    if (ln == null) { System.out.println("Empréstimo não encontrado."); break; }
                    ln.setStatus("devolvido");
                    ln.setDataDevolucao(LocalDate.now());
                    loanDAO.update(ln);
                    System.out.println("Devolução registrada.");
                    break;
                case 4:
                    int idDel = Console.readInt("ID do empréstimo a remover: ");
                    loanDAO.delete(idDel);
                    System.out.println("Removido.");
                    break;
                case 0: return;
                default: System.out.println("Inválido.");
            }
        } catch (SQLException e) {
            System.err.println("Erro BD: " + e.getMessage());
        }
    }
}
