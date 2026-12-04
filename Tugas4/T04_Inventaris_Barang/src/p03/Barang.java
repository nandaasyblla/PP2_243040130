package p03;

import java.math.BigDecimal;

public class Barang {

    // Atribut barang
    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private BigDecimal harga;

    // Constructor
    public Barang(String kode, String nama,
                  String kategori, int jumlah,
                  BigDecimal harga) {

        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    // Getter kode
    public String getKode() {
        return kode;
    }

    // Getter nama
    public String getNama() {
        return nama;
    }

    // Getter kategori
    public String getKategori() {
        return kategori;
    }

    // Getter jumlah
    public int getJumlah() {
        return jumlah;
    }

    // Getter harga
    public BigDecimal getHarga() {
        return harga;
    }

    // Menghitung nilai persediaan
    public BigDecimal getNilaiPersediaan() {
        return harga.multiply(
            BigDecimal.valueOf(jumlah)
        );
    }
}