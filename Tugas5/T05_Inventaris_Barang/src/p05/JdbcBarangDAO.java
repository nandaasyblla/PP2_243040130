package p05;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcBarangDAO implements BarangDAO {

    // Menyimpan barang ke database
    @Override
    public void simpan(Barang b) throws SQLException {

        String sql = "INSERT INTO barang "
                + "(kode, nama, kategori, jumlah, harga) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, b.getKode());
            p.setString(2, b.getNama());
            p.setString(3, b.getKategori());
            p.setInt(4, b.getJumlah());
            p.setDouble(5, b.getHarga());

            if (p.executeUpdate() != 1) {
                throw new SQLException("Gagal menyimpan barang!");
            }
        }
    }

    // Mengubah barang berdasarkan kode
    @Override
    public void ubah(Barang b) throws SQLException {

        String sql = "UPDATE barang SET nama=?, kategori=?, "
                + "jumlah=?, harga=? WHERE kode=?";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, b.getNama());
            p.setString(2, b.getKategori());
            p.setInt(3, b.getJumlah());
            p.setDouble(4, b.getHarga());
            p.setString(5, b.getKode());

            if (p.executeUpdate() != 1) {
                throw new SQLException(
                    "Barang tidak ditemukan atau tidak ada perubahan!"
                );
            }
        }
    }

    // Menghapus barang
    @Override
    public void hapus(String kode) throws SQLException {

        String sql = "DELETE FROM barang WHERE kode=?";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, kode);

            if (p.executeUpdate() != 1) {
                throw new SQLException("Barang tidak ditemukan!");
            }
        }
    }

    // Mencari barang berdasarkan kode
    @Override
    public Barang cariKode(String kode) throws SQLException {

        String sql = "SELECT * FROM barang WHERE kode=?";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, kode);

            try (ResultSet r = p.executeQuery()) {

                if (r.next()) {
                    return new Barang(
                        r.getString("kode"),
                        r.getString("nama"),
                        r.getString("kategori"),
                        r.getInt("jumlah"),
                        r.getDouble("harga")
                    );
                }
            }
        }

        return null;
    }

    // Mengambil semua barang
    @Override
    public List<Barang> semua() throws SQLException {

        List<Barang> daftar = new ArrayList<>();

        String sql = "SELECT * FROM barang ORDER BY kode";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {

                daftar.add(new Barang(
                    r.getString("kode"),
                    r.getString("nama"),
                    r.getString("kategori"),
                    r.getInt("jumlah"),
                    r.getDouble("harga")
                ));
            }
        }

        return daftar;
    }

    // Mencari barang berdasarkan kode atau nama
    @Override
    public List<Barang> cari(String keyword) throws SQLException {

        List<Barang> daftar = new ArrayList<>();

        String sql = "SELECT * FROM barang "
                + "WHERE kode LIKE ? OR nama LIKE ? "
                + "ORDER BY kode";

        try (Connection c = Db.buka();
             PreparedStatement p = c.prepareStatement(sql)) {

            String kata = "%" + keyword + "%";

            p.setString(1, kata);
            p.setString(2, kata);

            try (ResultSet r = p.executeQuery()) {

                while (r.next()) {

                    daftar.add(new Barang(
                        r.getString("kode"),
                        r.getString("nama"),
                        r.getString("kategori"),
                        r.getInt("jumlah"),
                        r.getDouble("harga")
                    ));
                }
            }
        }

        return daftar;
    }
}