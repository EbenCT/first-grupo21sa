package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DUsuario;

import java.util.Arrays;
import java.util.List;

public class BUsuario {

    private final DUsuario dUsuario;

    public BUsuario() {
        ConfigDB cfg = new ConfigDB();
        DatabaseConnection conn = new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName());
        this.dUsuario = new DUsuario(conn);
    }

    public String save(String ci, String nombre, String apellido, String email,
                       String telefono, String password, String rol) throws Exception {
        // Validaciones
        rol = rol.toUpperCase();
        if (!Arrays.asList("PROPIETARIO", "VENDEDOR", "CLIENTE").contains(rol))
            throw new Exception("Rol invalido. Use: PROPIETARIO, VENDEDOR o CLIENTE.");
        if (!email.contains("@"))
            throw new Exception("El email no tiene formato valido.");
        if (password.length() < 6)
            throw new Exception("La contrasena debe tener al menos 6 caracteres.");

        String[] result = dUsuario.save(ci, nombre, apellido, email, telefono, password, rol);
        if (result == null) throw new Exception("No se pudo registrar el usuario.");
        return String.format("=== USUARIO REGISTRADO ===\n" +
                "ID: %s | CI: %s | Nombre: %s %s\n" +
                "Email: %s | Telefono: %s\n" +
                "Rol: %s | Activo: Si",
                result[0], result[1], result[2], result[3], result[4], result[5], result[6]);
    }

    public String update(int id, String ci, String nombre, String apellido, String email,
                         String telefono, String password, String rol) throws Exception {
        rol = rol.toUpperCase();
        if (!Arrays.asList("PROPIETARIO", "VENDEDOR", "CLIENTE").contains(rol))
            throw new Exception("Rol invalido. Use: PROPIETARIO, VENDEDOR o CLIENTE.");
        boolean ok = dUsuario.update(id, ci, nombre, apellido, email, telefono, password, rol);
        if (!ok) throw new Exception("No se encontro usuario con ID: " + id);
        return "=== USUARIO ACTUALIZADO ===\nID: " + id + " actualizado correctamente.";
    }

    public String delete(int id) throws Exception {
        boolean ok = dUsuario.delete(id);
        if (!ok) throw new Exception("No se encontro usuario con ID: " + id);
        return "=== USUARIO DESACTIVADO ===\nUsuario ID: " + id + " desactivado correctamente.";
    }

    public List<String[]> findAll() throws Exception {
        return dUsuario.findAll();
    }

    public String[] findById(int id) throws Exception {
        return dUsuario.findById(id);
    }

    public List<String[]> findByRol(String rol) throws Exception {
        return dUsuario.findByRol(rol);
    }
}
