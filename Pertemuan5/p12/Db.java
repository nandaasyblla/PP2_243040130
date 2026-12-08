package p12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {

    // Konfigurasi koneksi database MySQL
    private static final String URL =
        "jdbc:mysql://localhost:3306/inventaris_barang";

    // Username MySQL
    private static final String USER = "root";

    // Password MySQL
    private static final String PASSWORD = "";

    // Membuka koneksi ke database
    public static Connection buka() throws SQLException {

        return DriverManager.getConnection(
            URL,
            USER,
            PASSWORD
        );
    }
}