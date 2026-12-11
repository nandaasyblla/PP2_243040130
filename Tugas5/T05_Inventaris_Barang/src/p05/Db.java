package p05;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {

    private static final String URL =
        "jdbc:mysql://localhost:3306/inventaris_barang";

    private static final String USER = "root";

    private static final String PASSWORD = "";

    private Db() {
    }

    public static Connection buka() throws SQLException {
        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }
}