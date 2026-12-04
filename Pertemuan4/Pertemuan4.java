package Pertemuan4;

import java.sql.*;

public class Pertemuan4 {
    
    public static void main(String[] args) {
        String sql = "SELECT * FROM barang";

        try (Connection c = database.buka();
        PreparedStatement ps = c.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getString("nama") + " " + rs.getInt("stok"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Query GAGAL: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        }
    }
}
