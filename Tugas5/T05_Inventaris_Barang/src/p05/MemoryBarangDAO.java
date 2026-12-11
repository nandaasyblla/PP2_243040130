package p05;

import java.util.ArrayList;
import java.util.List;

public class MemoryBarangDAO implements BarangDAO {

    private final List<Barang> daftar = new ArrayList<>();

    // Menyimpan barang ke memori
    @Override
    public void simpan(Barang b) {

        if (cariKode(b.getKode()) != null) {
            throw new IllegalArgumentException(
                "Kode barang sudah digunakan!"
            );
        }

        daftar.add(b);
    }

    // Mengubah barang
    @Override
    public void ubah(Barang b) {

        Barang lama = cariKode(b.getKode());

        if (lama == null) {
            throw new IllegalArgumentException(
                "Barang tidak ditemukan!"
            );
        }

        lama.setNama(b.getNama());
        lama.setKategori(b.getKategori());
        lama.setJumlah(b.getJumlah());
        lama.setHarga(b.getHarga());
    }

    // Menghapus barang
    @Override
    public void hapus(String kode) {

        Barang barang = cariKode(kode);

        if (barang == null) {
            throw new IllegalArgumentException(
                "Barang tidak ditemukan!"
            );
        }

        daftar.remove(barang);
    }

    // Mencari berdasarkan kode
    @Override
    public Barang cariKode(String kode) {

        for (Barang b : daftar) {

            if (b.getKode().equalsIgnoreCase(kode)) {
                return b;
            }
        }

        return null;
    }

    // Mengambil seluruh data
    @Override
    public List<Barang> semua() {
        return new ArrayList<>(daftar);
    }

    // Mencari berdasarkan kode atau nama
    @Override
    public List<Barang> cari(String keyword) {

        List<Barang> hasil = new ArrayList<>();

        for (Barang b : daftar) {

            if (b.getKode().toLowerCase()
                    .contains(keyword.toLowerCase())
                || b.getNama().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                hasil.add(b);
            }
        }

        return hasil;
    }
}