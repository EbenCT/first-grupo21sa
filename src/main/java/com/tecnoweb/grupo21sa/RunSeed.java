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
 * Ejecuta seed_data.sql para poblar la BD con datos de prueba.
 * mvn compile exec:java -Dexec.mainClass="com.tecnoweb.grupo21sa.RunSeed"
 */
public class RunSeed {
    public static void main(String[] args) throws Exception {
        ConfigDB cfg = new ConfigDB();
        DatabaseConnection conn = new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName());

        Connection c = conn.openConnection();
        if (c == null) { System.err.println("No se pudo conectar."); System.exit(1); }

        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(RunSeed.class.getClassLoader()
                        .getResourceAsStream("seed_data.sql")), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.startsWith("--") && !trimmed.isEmpty()) {
                    lines.add(line);
                }
            }
        }

        String cleanSql = String.join("\n", lines);
        String[] statements = cleanSql.split(";");

        System.out.println("Cargando datos de prueba en " + cfg.getHost() + "/" + cfg.getDbName() + "...\n");

        int ok = 0, errors = 0;
        for (String stmt : statements) {
            String s = stmt.trim();
            if (s.isEmpty()) continue;
            try (Statement st = c.createStatement()) {
                int rows = st.executeUpdate(s);
                String preview = s.replaceAll("\\s+", " ");
                System.out.println("  [OK] (" + rows + " fila" + (rows != 1 ? "s" : "") + ") " +
                    preview.substring(0, Math.min(65, preview.length())));
                ok++;
            } catch (SQLException e) {
                String msg = e.getMessage().replaceAll("\\s+", " ");
                String preview = s.replaceAll("\\s+", " ");
                System.err.println("  [ERR] " + preview.substring(0, Math.min(50, preview.length())));
                System.err.println("        " + msg.substring(0, Math.min(80, msg.length())));
                errors++;
            }
        }

        conn.closeConnection();
        System.out.println("\n========================================");
        System.out.println("  Exitosas : " + ok);
        System.out.println("  Errores  : " + errors);
        System.out.println("========================================");
        if (errors == 0) System.out.println("  Datos de prueba cargados exitosamente!");
        else System.out.println("  Algunos registros ya existian o hubo errores.");
    }
}
