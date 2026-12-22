
package com.agromarket.util;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseContext {

    private static final ThreadLocal<Connection> currentConnection =
            new ThreadLocal<>();

    public static void beginTransaction() throws SQLException {

        if (currentConnection.get() != null) {
            throw new SQLException("A transaction is already active.");
        }

        Connection connection = DBConnection.getConnection();

        try {
            connection.setAutoCommit(false);
            currentConnection.set(connection);
        } catch (SQLException e) {
            connection.close();
            throw e;
        }
    }

    // This method was missing
    public static boolean isTransactionActive() {
        return currentConnection.get() != null;
    }

    public static Connection getConnection() throws SQLException {

        Connection connection = currentConnection.get();

        if (connection == null) {
            return DBConnection.getConnection();
        }

        return connection;
    }

    public static void commit() throws SQLException {

        Connection connection = currentConnection.get();

        if (connection != null) {
            connection.commit();
        }
    }

    public static void rollback() throws SQLException {

        Connection connection = currentConnection.get();

        if (connection != null) {
            connection.rollback();
        }
    }

    public static void closeTransaction() throws SQLException {

        Connection connection = currentConnection.get();

        if (connection != null) {
            try {
                connection.close();
            } finally {
                currentConnection.remove();
            }
        }
    }
}
