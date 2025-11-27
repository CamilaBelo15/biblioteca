package com.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.biblioteca.config.DBConnection;

public abstract class GenericDAO {
    protected Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    protected void closeQuietly(AutoCloseable c) {
        if (c != null) {
            try { c.close(); } catch (Exception ignored) {}
        }
    }
}
