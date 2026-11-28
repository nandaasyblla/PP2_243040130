package p03;

import java.math.BigDecimal;

public class Barang {

    // Atribut atau data yang dimiliki setiap barang
    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private BigDecimal harga;

    // Constructor untuk mengisi data barang
    public Barang(String kode, String nama, String kategori,
                  int jumlah, BigDecimal harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    // Getter untuk mengambil kode barang
    public String getKode() {
        return kode;
    }

    // Getter dan setter nama barang
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter dan setter kategori
    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Getter dan setter jumlah
    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    // Getter dan setter harga
    public BigDecimal getHarga() {
        return harga;
    }

    public void setHarga(BigDecimal harga) {
        this.harga = harga;
    }

    // Menghitung nilai persediaan
    public BigDecimal getNilaiPersediaan() {
        return harga.multiply(BigDecimal.valueOf(jumlah));
    }
}