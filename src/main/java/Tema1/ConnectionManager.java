package Tema1;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionManager {
    private static String URL2;
    private static Connection connection;

    static {
        try (InputStream input = ConnectionManager.class.getClassLoader().getResourceAsStream("bd.config")) {
            Properties properties = new Properties();
            properties.load(input);
            URL2 = properties.getProperty("jdbc.url");
        } catch (IOException e) {
            throw new RuntimeException("Eroare", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(URL2);
            }
            return connection;
        } catch (ClassNotFoundException | SQLException e) {
            throw new SQLException("Eroare la conectarea la baza de date", e);
        }
    }
}