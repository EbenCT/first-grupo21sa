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
 * Ejecuta un archivo SQL del classpath.
 * Uso:
 *   mvn compile exec:java -Dexec.mainClass="com.tecnoweb.grupo21sa.RunSQL" -Dexec.args="reset_data.sql"
 *   mvn compile exec:java -Dexec.mainClass="com.tecnoweb.grupo21sa.RunSQL" -Dexec.args="seed_data.sql"
 */
public class RunSQL {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Uso: RunSQL <archivo.sql>");
            System.out.println("  Archivos disponibles: reset_data.sql, seed_data.sql, schema_first.sql");
            return;
        }

        String fileName = args[0];
        ConfigDB cfg = new ConfigDB();
        DatabaseConnection conn = new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName());

        Connection c = conn.openConnection();
        if (c == null) { System.err.println("No se pudo conectar."); System.exit(1); }

        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(RunSQL.class.getClassLoader()
                        .getResourceAsStream(fileName)), StandardCharsets.UTF_8))) {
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

        System.out.println("Ejecutando " + fileName + " en " + cfg.getHost() + "/" + cfg.getDbName() + "...\n");

        int ok = 0, errors = 0;
        for (String stmt : statements) {
            String s = stmt.trim();
            if (s.isEmpty()) continue;
            try (Statement st = c.createStatement()) {
                st.execute(s);
                String preview = s.replaceAll("\\s+", " ");
                System.out.println("  [OK] " + preview.substring(0, Math.min(75, preview.length())));
                ok++;
            } catch (SQLException e) {
                String msg = e.getMessage().replaceAll("\\s+", " ");
                System.err.println("  [ERR] " + msg.substring(0, Math.min(90, msg.length())));
                errors++;
            }
        }

        conn.closeConnection();
        System.out.println("\n========================================");
        System.out.println("  Exitosas : " + ok);
        System.out.println("  Errores  : " + errors);
        System.out.println("========================================");
    }
}
