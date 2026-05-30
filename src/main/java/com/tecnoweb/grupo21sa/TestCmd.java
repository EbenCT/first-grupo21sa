package com.tecnoweb.grupo21sa;

import com.tecnoweb.grupo21sa.command.CommandInterpreter;

/**
 * Ejecuta un comando individual pasado como argumento.
 * Uso: mvn -q exec:java "-Dexec.mainClass=com.tecnoweb.grupo21sa.TestCmd" "-Dexec.args=help"
 * Uso: mvn -q exec:java "-Dexec.mainClass=com.tecnoweb.grupo21sa.TestCmd" "-Dexec.args=usuario findAll ()"
 */
public class TestCmd {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Uso: TestCmd <comando>");
            System.out.println("Ejemplo: TestCmd \"usuario findAll ()\"");
            return;
        }

        // Unir todos los args en un solo string (por si Maven los separa)
        String command = String.join(" ", args);
        
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  SISTEMA FIRST — Comando individual     ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("CMD: " + command);
        System.out.println("──────────────────────────────────────────");

        try {
            String result = CommandInterpreter.interpret(command);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("EXCEPCION: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
