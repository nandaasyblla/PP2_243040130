package p05;

import java.sql.SQLException;
import java.util.List;

public class BarangService {

    private final BarangDAO dao;

    // Constructor injection
    public BarangService(BarangDAO dao) {
        this.dao = dao;
    }

    // Validasi data
    private void validasi(Barang b) {

        if (b == null) {
            throw new IllegalArgumentException("Data barang kosong!");
        }

        if (b.getKode() == null || b.getKode().isBlank()) {
            throw new IllegalArgumentException("Kode wajib diisi!");
        }

        if (b.getNama() == null || b.getNama().isBlank()) {
            throw new IllegalArgumentException("Nama wajib diisi!");
        }

        if (b.getKategori() == null || b.getKategori().isBlank()) {
            throw new IllegalArgumentException("Kategori wajib diisi!");
        }

        if (b.getJumlah() < 0 || b.getHarga() < 0) {
            throw new IllegalArgumentException(
                "Jumlah dan harga tidak boleh negatif!"
            );
        }
    }

    public void simpan(Barang b) throws SQLException {
        validasi(b);

        if (dao.cariKode(b.getKode()) != null) {
            throw new IllegalArgumentException(
                "Kode barang sudah digunakan!"
            );
        }

        dao.simpan(b);
    }

    public void ubah(Barang b) throws SQLException {
        validasi(b);

        if (dao.cariKode(b.getKode()) == null) {
            throw new IllegalArgumentException(
                "Barang tidak ditemukan!"
            );
        }

        dao.ubah(b);
    }

    public void hapus(String kode) throws SQLException {
        if (dao.cariKode(kode) == null) {
            throw new IllegalArgumentException(
                "Barang tidak ditemukan!"
            );
        }

        dao.hapus(kode);
    }

    public Barang cariKode(String kode) throws SQLException {
        return dao.cariKode(kode);
    }

    public List<Barang> semua() throws SQLException {
        return dao.semua();
    }

    public List<Barang> cari(String keyword) throws SQLException {
        return dao.cari(keyword);
    }
}