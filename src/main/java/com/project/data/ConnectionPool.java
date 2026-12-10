package com.project.data;

import java.net.URI;
import java.sql.*;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class ConnectionPool {
    private static ConnectionPool connectionPool = null;
    private static DataSource dataSource = null;

    private ConnectionPool() {
        if (System.getenv("DATABASE_URL") == null) {
            try {
                InitialContext ic = new InitialContext();
                dataSource = (DataSource) ic.lookup("java:/comp/env/jdbc/murach");
            } catch (NamingException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static synchronized ConnectionPool getInstance() {
        if (connectionPool == null) {
            connectionPool = new ConnectionPool();
        }
        return connectionPool;
    }

    public Connection getConnection() {
        try {
            String databaseUrl = System.getenv("DATABASE_URL");
            if (databaseUrl != null) {
                Class.forName("org.postgresql.Driver");
                URI uri = URI.create(databaseUrl);
                String[] userInfo = uri.getUserInfo().split(":", 2);
                String jdbcUrl = "jdbc:postgresql://" + uri.getHost() + ":5432" + uri.getPath();
                return DriverManager.getConnection(jdbcUrl, userInfo[0], userInfo[1]);
            }
            return dataSource.getConnection();
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void freeConnection(Connection c) {
        try {
            if (c != null) {
                c.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
