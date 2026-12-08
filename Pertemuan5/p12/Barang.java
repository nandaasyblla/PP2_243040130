package p12;

public class Barang {

    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private double harga;

    public Barang(String kode, String nama,
                  String kategori, int jumlah, double harga) {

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

    @Override
    public String toString() {
        return kode + " | " + nama + " | "
                + kategori + " | " + jumlah + " | " + harga;
    }
}