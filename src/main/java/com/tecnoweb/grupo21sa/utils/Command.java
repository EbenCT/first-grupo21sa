package com.tecnoweb.grupo21sa.utils;

/**
 * Comandos del protocolo POP3 para lectura de correos via socket raw.
 */
public class Command {
    private static final String END = "\r\n";

    public static String user(String user) { return "USER " + user + END; }
    public static String pass(String pass) { return "PASS " + pass + END; }
    public static String stat()            { return "STAT" + END; }
    public static String list()            { return "LIST" + END; }
    public static String retr(int n)       { return "RETR " + n + END; }
    public static String dele(int n)       { return "DELE " + n + END; }
    public static String quit()            { return "QUIT" + END; }
}
