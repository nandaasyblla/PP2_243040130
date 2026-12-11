package p05;

public class Barang {

    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private double harga;

    public Barang(String kode, String nama, String kategori,
                  int jumlah, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public double getNilaiPersediaan() {
        return jumlah * harga;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
}