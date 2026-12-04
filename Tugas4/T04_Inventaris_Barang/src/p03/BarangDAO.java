package p03;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    // Mengambil semua data barang dari database
    public List<Barang> getSemua() throws SQLException {

        List<Barang> daftar = new ArrayList<>();

        String sql = "SELECT * FROM barang ORDER BY kode";

        try (Connection conn = Db.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Barang barang = new Barang(
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("kategori"),
                    rs.getInt("jumlah"),
                    rs.getBigDecimal("harga")
                );

                daftar.add(barang);
            }
        }

        return daftar;
    }

    // Menambahkan barang baru
    public void tambah(Barang barang) throws SQLException {

        String sql = "INSERT INTO barang "
                   + "(kode, nama, kategori, jumlah, harga) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Db.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, barang.getKode());
            ps.setString(2, barang.getNama());
            ps.setString(3, barang.getKategori());
            ps.setInt(4, barang.getJumlah());
            ps.setBigDecimal(5, barang.getHarga());

            ps.executeUpdate();
        }
    }

    // Mengubah data barang
    public void ubah(Barang barang) throws SQLException {

        String sql = "UPDATE barang SET nama=?, "
                   + "kategori=?, jumlah=?, harga=? "
                   + "WHERE kode=?";

        try (Connection conn = Db.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, barang.getNama());
            ps.setString(2, barang.getKategori());
            ps.setInt(3, barang.getJumlah());
            ps.setBigDecimal(4, barang.getHarga());
            ps.setString(5, barang.getKode());

            int hasil = ps.executeUpdate();

            if (hasil == 0) {
                throw new SQLException(
                    "Data barang tidak ditemukan."
                );
            }
        }
    }

    // Menghapus barang berdasarkan kode
    public void hapus(String kode) throws SQLException {

        String sql = "DELETE FROM barang WHERE kode=?";

        try (Connection conn = Db.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            int hasil = ps.executeUpdate();

            if (hasil == 0) {
                throw new SQLException(
                    "Data barang tidak ditemukan."
                );
            }
        }
    }

    // Mencari barang berdasarkan kode atau nama
    public List<Barang> cari(String keyword)
            throws SQLException {

        List<Barang> daftar = new ArrayList<>();

        String sql = "SELECT * FROM barang "
                   + "WHERE kode LIKE ? OR nama LIKE ? "
                   + "ORDER BY kode";

        try (Connection conn = Db.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String kataKunci = "%" + keyword + "%";

            ps.setString(1, kataKunci);
            ps.setString(2, kataKunci);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Barang barang = new Barang(
                        rs.getString("kode"),
                        rs.getString("nama"),
                        rs.getString("kategori"),
                        rs.getInt("jumlah"),
                        rs.getBigDecimal("harga")
                    );

                    daftar.add(barang);
                }
            }
        }

        return daftar;
    }
}