package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DCategoria {

    private final DatabaseConnection conn;

    public DCategoria(DatabaseConnection conn) { this.conn = conn; }

    public String[] save(String nombre, String descripcion) {
        String sql = "INSERT INTO CATEGORIA (nombre, descripcion) VALUES (?, ?) " +
                     "RETURNING id, nombre, descripcion";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, nombre.toUpperCase());
            ps.setString(2, descripcion);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")),
                rs.getString("nombre"),
                rs.getString("descripcion")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCategoria.save: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }

    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion FROM CATEGORIA WHERE activo=TRUE ORDER BY id";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[]{
                String.valueOf(rs.getInt("id")),
                rs.getString("nombre"),
                rs.getString("descripcion")
            });
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCategoria.findAll: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return list;
    }

    public String[] findById(int id) {
        String sql = "SELECT id, nombre, descripcion FROM CATEGORIA WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{
                String.valueOf(rs.getInt("id")),
                rs.getString("nombre"),
                rs.getString("descripcion")
            };
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DCategoria.findById: " + e.getMessage());
        } finally { conn.closeConnection(); }
        return null;
    }
}
