package p05;

import java.sql.SQLException;
import java.util.List;

public interface BarangDAO {

    // Menyimpan barang baru
    void simpan(Barang barang) throws SQLException;

    // Mengubah barang berdasarkan kode
    void ubah(Barang barang) throws SQLException;

    // Menghapus barang berdasarkan kode
    void hapus(String kode) throws SQLException;

    // Mencari barang berdasarkan kode
    Barang cariKode(String kode) throws SQLException;

    // Mengambil seluruh data barang
    List<Barang> semua() throws SQLException;

    // Mencari barang berdasarkan kode atau nama
    List<Barang> cari(String keyword) throws SQLException;
}