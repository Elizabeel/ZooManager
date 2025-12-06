package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    private static final String URL = "jdbc:sqlite:zoologico.db";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    static {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                var sql = """
                        CREATE TABLE IF NOT EXISTS usuarios (
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                            username TEXT NOT NULL UNIQUE,
                            senha TEXT NOT NULL
                        );
                        CREATE TABLE IF NOT EXISTS animais (
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                            nome TEXT NOT NULL,
                            especie TEXT NOT NULL,
                            idade INTEGER NOT NULL,
                            peso REAL NOT NULL
                        );
                        """;

                conn.createStatement().executeUpdate(sql);

                conn.createStatement().executeUpdate(
                        "INSERT OR IGNORE INTO usuarios (id, username, senha) VALUES (1, 'admin', 'admin')");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
