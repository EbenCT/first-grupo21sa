package com.tecnoweb.grupo21sa;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Ejecuta schema_first.sql via JDBC.
 * mvn compile exec:java -Dexec.mainClass="com.tecnoweb.grupo21sa.RunSchema"
 */
public class RunSchema {
    public static void main(String[] args) throws Exception {
        ConfigDB cfg = new ConfigDB();
        DatabaseConnection conn = new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName());

        Connection c = conn.openConnection();
        if (c == null) { System.err.println("No se pudo conectar."); System.exit(1); }

        // Leer SQL y filtrar lineas de comentarios
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(RunSchema.class.getClassLoader()
                        .getResourceAsStream("schema_first.sql")), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.startsWith("--") && !trimmed.isEmpty()) {
                    lines.add(line);
                }
            }
        }

        // Unir líneas y separar por ;
        String cleanSql = String.join("\n", lines);
        String[] statements = cleanSql.split(";");

        System.out.println("Ejecutando schema en db.tecnoweb.org.bo/" + cfg.getDbName() + "...\n");

        int ok = 0, errors = 0;
        for (String stmt : statements) {
            String s = stmt.trim();
            if (s.isEmpty()) continue;
            try (Statement st = c.createStatement()) {
                st.execute(s);
                // Mostrar solo el inicio del statement
                String preview = s.replaceAll("\\s+", " ");
                System.out.println("  [OK] " + preview.substring(0, Math.min(70, preview.length())));
                ok++;
            } catch (SQLException e) {
                String msg = e.getMessage().replaceAll("\\s+", " ");
                System.err.println("  [ERR] " + msg.substring(0, Math.min(100, msg.length())));
                errors++;
            }
        }

        conn.closeConnection();
        System.out.println("\n========================================");
        System.out.println("  Exitosas : " + ok);
        System.out.println("  Errores  : " + errors);
        System.out.println("========================================");
        if (errors == 0) System.out.println("  BD lista para usar!");
    }
}
