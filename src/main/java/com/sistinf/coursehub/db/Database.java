package com.sistinf.coursehub.db;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;

import javax.sql.DataSource;

import org.h2.jdbcx.JdbcDataSource;

public final class Database {
    private Database() {
    }

    public static DataSource createDataSource() {
        JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:coursehub;MODE=PostgreSQL;DB_CLOSE_DELAY=-1;DATABASE_TO_UPPER=false");
        ds.setUser("sa");
        ds.setPassword("");
        return ds;
    }

    public static void initialize(DataSource dataSource) {
        executeScript(dataSource, "schema.sql");
        executeScript(dataSource, "data.sql");
    }

    private static void executeScript(DataSource dataSource, String resourceName) {
        try (Connection connection = dataSource.getConnection()) {
            InputStream in = Database.class.getClassLoader().getResourceAsStream(resourceName);
            if (in == null) {
                throw new IllegalStateException("Resource non trovata: " + resourceName);
            }
            String sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            String[] statements = sql.split(";");
            for (String statement : statements) {
                String trimmed = statement.trim();
                if (!trimmed.isEmpty()) {
                    try (Statement st = connection.createStatement()) {
                        st.execute(trimmed);
                    }
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("Errore inizializzazione database: " + resourceName, e);
        }
    }
}
