package br.com.lanchefacil.repository;

import java.sql.*;

public final class ConnectionFactory {
    private static final String URL_PADRAO = "jdbc:mysql://localhost:3306/lanchefácil?characterEncoding=utf-8";

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(env("DB_URL", URL_PADRAO), env("DB_USER", "root"), env("DB_PASSWORD", ""));
    }
    private static String env(String nome, String padrao) {
        String valor = System.getenv(nome);
        return valor == null ? padrao : valor;
    }
}
