package p03;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    // Nama kolom yang akan ditampilkan pada JTable
    private final String[] namaKolom = {
        "Kode",
        "Nama Barang",
        "Kategori",
        "Jumlah",
        "Harga",
        "Nilai Persediaan"
    };

    // Koleksi untuk menyimpan objek Barang
    private final List<Barang> data = new ArrayList<>();

    // Constructor untuk menerima data awal
    public BarangTableModel(List<Barang> dataAwal) {
        if (dataAwal != null) {
            data.addAll(dataAwal);
        }
    }

    // Mengambil jumlah baris tabel
    @Override
    public int getRowCount() {
        return data.size();
    }

    // Mengambil jumlah kolom tabel
    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }

    // Mengambil nama kolom
    @Override
    public String getColumnName(int column) {
        return namaKolom[column];
    }

    // Menentukan tipe data setiap kolom
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0:
            case 1:
            case 2:
                return String.class;
            case 3:
                return Integer.class;
            case 4:
            case 5:
                return BigDecimal.class;
            default:
                throw new IndexOutOfBoundsException();
        }
    }

    // Mengambil nilai berdasarkan posisi baris dan kolom
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang barang = data.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return barang.getKode();
            case 1:
                return barang.getNama();
            case 2:
                return barang.getKategori();
            case 3:
                return barang.getJumlah();
            case 4:
                return barang.getHarga();
            case 5:
                return barang.getNilaiPersediaan();
            default:
                throw new IndexOutOfBoundsException();
        }
    }

    // Membuat sel tabel tidak dapat diedit langsung
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    // Mengambil objek barang berdasarkan indeks model
    public Barang getBarang(int rowIndex) {
        return data.get(rowIndex);
    }

    // Memeriksa apakah kode sudah digunakan
    public boolean kodeSudahAda(String kode, String kodeLama) {
        for (Barang barang : data) {
            boolean sama = barang.getKode().equalsIgnoreCase(kode);

            boolean bukanDataLama = kodeLama == null
                    || !barang.getKode().equalsIgnoreCase(kodeLama);

            if (sama && bukanDataLama) {
                return true;
            }
        }
        return false;
    }

    // Menambahkan barang baru ke tabel
    public void tambahBarang(Barang barang) {
        data.add(barang);
        int baris = data.size() - 1;
        fireTableRowsInserted(baris, baris);
    }

    // Mengubah data barang berdasarkan kode lama
    public boolean ubahBarang(String kodeLama, Barang barangBaru) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getKode().equalsIgnoreCase(kodeLama)) {
                data.set(i, barangBaru);
                fireTableRowsUpdated(i, i);
                return true;
            }
        }
        return false;
    }

    // Menghapus barang berdasarkan kode
    public boolean hapusBarang(String kode) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getKode().equalsIgnoreCase(kode)) {
                data.remove(i);
                fireTableRowsDeleted(i, i);
                return true;
            }
        }
        return false;
    }
}