package com.biblioteca.dao;

import com.biblioteca.model.Loan;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO extends GenericDAO {

    public void insert(Loan l) throws SQLException {
        String sql = "INSERT INTO emprestimos (livro_id, usuario_id, data_emprestimo, data_devolucao, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, l.getBookId());
            ps.setInt(2, l.getUserId());
            ps.setDate(3, Date.valueOf(l.getDataEmprestimo()));
            ps.setDate(4, Date.valueOf(l.getDataDevolucao()));
            ps.setString(5, l.getStatus());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) l.setId(rs.getInt(1));
            }
        }
    }

    public void update(Loan l) throws SQLException {
        String sql = "UPDATE emprestimos SET livro_id=?, usuario_id=?, data_emprestimo=?, data_devolucao=?, status=? WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, l.getBookId());
            ps.setInt(2, l.getUserId());
            ps.setDate(3, Date.valueOf(l.getDataEmprestimo()));
            ps.setDate(4, Date.valueOf(l.getDataDevolucao()));
            ps.setString(5, l.getStatus());
            ps.setInt(6, l.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM emprestimos WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Loan findById(int id) throws SQLException {
        String sql = "SELECT * FROM emprestimos WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<Loan> findAll() throws SQLException {
        List<Loan> list = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Loan mapRow(ResultSet rs) throws SQLException {
        Loan l = new Loan();
        l.setId(rs.getInt("id"));
        l.setBookId(rs.getInt("livro_id"));
        l.setUserId(rs.getInt("usuario_id"));
        l.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
        l.setDataDevolucao(rs.getDate("data_devolucao").toLocalDate());
        l.setStatus(rs.getString("status"));
        return l;
    }
}
