package com.biblioteca.dao;

import com.biblioteca.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO extends GenericDAO {

    public void insert(Book b) throws SQLException {
        String sql = "INSERT INTO livros (titulo, autor, editora, genero, ano, isbn, quantidade_disponivel) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.getTitulo());
            ps.setString(2, b.getAutor());
            ps.setString(3, b.getEditora());
            ps.setString(4, b.getGenero());
            ps.setInt(5, b.getAno());
            ps.setString(6, b.getIsbn());
            ps.setInt(7, b.getQuantidadeDisponivel());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) b.setId(rs.getInt(1));
            }
        }
    }

    public void update(Book b) throws SQLException {
        String sql = "UPDATE livros SET titulo=?, autor=?, editora=?, genero=?, ano=?, isbn=?, quantidade_disponivel=? WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getTitulo());
            ps.setString(2, b.getAutor());
            ps.setString(3, b.getEditora());
            ps.setString(4, b.getGenero());
            ps.setInt(5, b.getAno());
            ps.setString(6, b.getIsbn());
            ps.setInt(7, b.getQuantidadeDisponivel());
            ps.setInt(8, b.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM livros WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Book findById(int id) throws SQLException {
        String sql = "SELECT * FROM livros WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<Book> findAll() throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM livros";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Book mapRow(ResultSet rs) throws SQLException {
        Book b = new Book();
        b.setId(rs.getInt("id"));
        b.setTitulo(rs.getString("titulo"));
        b.setAutor(rs.getString("autor"));
        b.setEditora(rs.getString("editora"));
        b.setGenero(rs.getString("genero"));
        b.setAno(rs.getInt("ano"));
        b.setIsbn(rs.getString("isbn"));
        b.setQuantidadeDisponivel(rs.getInt("quantidade_disponivel"));
        return b;
    }
}
