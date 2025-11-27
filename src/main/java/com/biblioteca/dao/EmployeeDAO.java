package com.biblioteca.dao;

import com.biblioteca.model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO extends GenericDAO {

    public void insert(Employee e) throws SQLException {
        String sql = "INSERT INTO funcionarios (nome, cargo, login, senha, email, telefone) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNome());
            ps.setString(2, e.getCargo());
            ps.setString(3, e.getLogin());
            ps.setString(4, e.getSenha());
            ps.setString(5, e.getEmail());
            ps.setString(6, e.getTelefone());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setId(rs.getInt(1));
            }
        }
    }

    public void update(Employee e) throws SQLException {
        String sql = "UPDATE funcionarios SET nome=?, cargo=?, login=?, senha=?, email=?, telefone=? WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNome());
            ps.setString(2, e.getCargo());
            ps.setString(3, e.getLogin());
            ps.setString(4, e.getSenha());
            ps.setString(5, e.getEmail());
            ps.setString(6, e.getTelefone());
            ps.setInt(7, e.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM funcionarios WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Employee findById(int id) throws SQLException {
        String sql = "SELECT * FROM funcionarios WHERE id=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<Employee> findAll() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Employee mapRow(ResultSet rs) throws SQLException {
        Employee e = new Employee();
        e.setId(rs.getInt("id"));
        e.setNome(rs.getString("nome"));
        e.setCargo(rs.getString("cargo"));
        e.setLogin(rs.getString("login"));
        e.setSenha(rs.getString("senha"));
        e.setEmail(rs.getString("email"));
        e.setTelefone(rs.getString("telefone"));
        return e;
    }
}
