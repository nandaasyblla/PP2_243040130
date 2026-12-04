package Pertemuan4;

import java.sql.*;

public class database {
    private database() {}
    
    public static Connection buka()
 throws SQLException {
    return DriverManager.getConnection("jdbc:mysql://localhost:3306/latihan_pertemuan4_243040130", "root", "");
 }
}

