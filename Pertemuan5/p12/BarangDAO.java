package p12;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    // Validasi data barang
    private void validasi(String kode, String nama,
                          String kategori, int jumlah, double harga) {

        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException("Kode wajib diisi!");
        }

        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama wajib diisi!");
        }

        if (kategori == null || kategori.isBlank()) {
            throw new IllegalArgumentException("Kategori wajib diisi!");
        }

        if (jumlah < 0 || harga < 0) {
            throw new IllegalArgumentException(
                    "Jumlah dan harga tidak boleh negatif!");
        }
    }

    // =================================
    // 1. TAMBAH BARANG
    // =================================
    public void tambah(String kode, String nama,
                       String kategori, int jumlah, double harga)
            throws SQLException {

        validasi(kode, nama, kategori, jumlah, harga);

        String sql = "INSERT INTO barang "
                + "(kode, nama, kategori, jumlah, harga) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = Db.buka()) {

            try (PreparedStatement p = c.prepareStatement(sql)) {

                p.setString(1, kode.trim());
                p.setString(2, nama.trim());
                p.setString(3, kategori.trim());
                p.setInt(4, jumlah);
                p.setDouble(5, harga);

                if (p.executeUpdate() != 1) {
                    throw new SQLException("Tambah barang gagal!");
                }
            }
        }
    }

    // =================================
    // 2. TAMPILKAN SEMUA BARANG
    // =================================
    public List<Barang> semua() throws SQLException {

        List<Barang> hasil = new ArrayList<>();

        String sql = "SELECT kode, nama, kategori, jumlah, harga "
                + "FROM barang ORDER BY kode";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {

                Barang b = new Barang(
                        r.getString("kode"),
                        r.getString("nama"),
                        r.getString("kategori"),
                        r.getInt("jumlah"),
                        r.getDouble("harga")
                );

                hasil.add(b);
            }
        }

        return hasil;
    }

    // =================================
    // 3. UBAH BARANG
    // =================================
    public void ubah(String kode, String nama,
                     String kategori, int jumlah, double harga)
            throws SQLException {

        validasi(kode, nama, kategori, jumlah, harga);

        String sql = "UPDATE barang SET nama=?, kategori=?, "
                + "jumlah=?, harga=? WHERE kode=?";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, nama.trim());
            p.setString(2, kategori.trim());
            p.setInt(3, jumlah);
            p.setDouble(4, harga);
            p.setString(5, kode);

            if (p.executeUpdate() != 1) {
                throw new SQLException(
                        "Data tidak ditemukan atau tidak ada perubahan!");
            }
        }
    }

    // =================================
    // 4. HAPUS BARANG
    // =================================
    public void hapus(String kode) throws SQLException {

        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException("Kode tidak valid!");
        }

        String sql = "DELETE FROM barang WHERE kode=?";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, kode);

            if (p.executeUpdate() != 1) {
                throw new SQLException("Kode barang tidak ditemukan!");
            }
        }
    }

    // =================================
    // 5. SIMULASI ROLLBACK
    // =================================
    public void simulasiRollback(String kode) throws SQLException {

        String sql = "UPDATE barang SET jumlah = jumlah + 1 "
                + "WHERE kode = ?";

        try (Connection c = Db.buka()) {

            c.setAutoCommit(false);

            try (PreparedStatement p = c.prepareStatement(sql)) {

                p.setString(1, kode);

                if (p.executeUpdate() != 1) {throw new SQLException("Kode barang tidak ditemukan!");
                    
                }

                // Membatalkan perubahan jumlah
                c.rollback();

                System.out.println("Rollback berhasil!");} 
                catch (SQLException | RuntimeException e) {

                try {
                    c.rollback();
                } catch (SQLException gagal) {
                    e.addSuppressed(gagal);
                }

                throw e;
            }
        }
    }
}