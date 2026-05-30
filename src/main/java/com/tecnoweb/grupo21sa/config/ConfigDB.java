package com.tecnoweb.grupo21sa.config;

public class ConfigDB {
    private final String user;
    private final String password;
    private final String host;
    private final String port;
    private final String dbName;

    public ConfigDB() {
        // === PRODUCCION — Servidor tecnoweb ===
        // this.user     = "grupo21sa";
        // this.password = "grup021grup021*";
        // this.host     = "db.tecnoweb.org.bo";
        // this.port     = "5432";
        // this.dbName   = "db_grupo21sa";

        // === LOCAL — Docker PostgreSQL para pruebas ===
        this.user     = "grupo21sa";
        this.password = "grup021grup021";
        this.host     = "127.0.0.1";
        this.port     = "5433";
        this.dbName   = "db_grupo21sa";
    }

    public String getUser()     { return user; }
    public String getPassword() { return password; }
    public String getHost()     { return host; }
    public String getPort()     { return port; }
    public String getDbName()   { return dbName; }
}
