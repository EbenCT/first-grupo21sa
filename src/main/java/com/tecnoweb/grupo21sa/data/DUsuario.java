package com.tecnoweb.grupo21sa.data;

import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DUsuario {

    private final DatabaseConnection conn;

    public DUsuario(DatabaseConnection conn) {
        this.conn = conn;
    }

    /** INSERT → retorna fila [id, ci, nombre, apellido, email, telefono, rol] */
    public String[] save(String ci, String nombre, String apellido, String email,
                         String telefono, String password, String rol) {
        String sql = "INSERT INTO USUARIO (ci, nombre, apellido, email, telefono, password, rol) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id, ci, nombre, apellido, email, telefono, rol";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, ci);
            ps.setString(2, nombre);
            ps.setString(3, apellido);
            ps.setString(4, email);
            ps.setString(5, telefono);
            ps.setString(6, password);
            ps.setString(7, rol);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new String[]{
                    String.valueOf(rs.getInt("id")), rs.getString("ci"),
                    rs.getString("nombre"), rs.getString("apellido"),
                    rs.getString("email"), rs.getString("telefono"), rs.getString("rol")
                };
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DUsuario.save: " + e.getMessage());
        } finally {
            conn.closeConnection();
        }
        return null;
    }

    /** UPDATE soft → retorna true si se actualizó */
    public boolean update(int id, String ci, String nombre, String apellido, String email,
                          String telefono, String password, String rol) {
        String sql = "UPDATE USUARIO SET ci=?, nombre=?, apellido=?, email=?, telefono=?, " +
                     "password=?, rol=? WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, ci); ps.setString(2, nombre); ps.setString(3, apellido);
            ps.setString(4, email); ps.setString(5, telefono); ps.setString(6, password);
            ps.setString(7, rol); ps.setInt(8, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DUsuario.update: " + e.getMessage());
        } finally {
            conn.closeConnection();
        }
        return false;
    }

    /** Soft delete → activo = FALSE */
    public boolean delete(int id) {
        String sql = "UPDATE USUARIO SET activo=FALSE WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DUsuario.delete: " + e.getMessage());
        } finally {
            conn.closeConnection();
        }
        return false;
    }

    /** SELECT todos los activos */
    public List<String[]> findAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT id, ci, nombre, apellido, email, telefono, rol, activo " +
                     "FROM USUARIO WHERE activo=TRUE ORDER BY id";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new String[]{
                    String.valueOf(rs.getInt("id")), rs.getString("ci"),
                    rs.getString("nombre"), rs.getString("apellido"),
                    rs.getString("email"), rs.getString("telefono"),
                    rs.getString("rol"), String.valueOf(rs.getBoolean("activo"))
                });
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DUsuario.findAll: " + e.getMessage());
        } finally {
            conn.closeConnection();
        }
        return list;
    }

    /** SELECT por ID */
    public String[] findById(int id) {
        String sql = "SELECT id, ci, nombre, apellido, email, telefono, rol, activo " +
                     "FROM USUARIO WHERE id=? AND activo=TRUE";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new String[]{
                    String.valueOf(rs.getInt("id")), rs.getString("ci"),
                    rs.getString("nombre"), rs.getString("apellido"),
                    rs.getString("email"), rs.getString("telefono"),
                    rs.getString("rol"), String.valueOf(rs.getBoolean("activo"))
                };
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DUsuario.findById: " + e.getMessage());
        } finally {
            conn.closeConnection();
        }
        return null;
    }

    /** SELECT por Rol */
    public List<String[]> findByRol(String rol) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT id, ci, nombre, apellido, email, telefono, rol, activo " +
                     "FROM USUARIO WHERE rol=? AND activo=TRUE ORDER BY id";
        conn.openConnection();
        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, rol);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new String[]{
                    String.valueOf(rs.getInt("id")), rs.getString("ci"),
                    rs.getString("nombre"), rs.getString("apellido"),
                    rs.getString("email"), rs.getString("telefono"),
                    rs.getString("rol"), String.valueOf(rs.getBoolean("activo"))
                });
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] DUsuario.findByRol: " + e.getMessage());
        } finally {
            conn.closeConnection();
        }
        return list;
    }
}
