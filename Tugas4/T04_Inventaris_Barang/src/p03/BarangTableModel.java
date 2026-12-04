package p03;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class BarangTableModel extends AbstractTableModel {

    // Menampung data hasil pembacaan database
    private List<Barang> daftarBarang = new ArrayList<>();

    // Nama kolom JTable
    private final String[] kolom = {
        "Kode",
        "Nama Barang",
        "Kategori",
        "Jumlah",
        "Harga",
        "Nilai Persediaan"
    };

    // Memperbarui data tabel
    public void setData(List<Barang> data) {
        daftarBarang = new ArrayList<>(data);
        fireTableDataChanged();
    }

    // Menghitung jumlah baris
    @Override
    public int getRowCount() {
        return daftarBarang.size();
    }

    // Menghitung jumlah kolom
    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    // Mengambil nama kolom
    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    // Mengambil nilai setiap sel
    @Override
    public Object getValueAt(int row, int column) {

        Barang b = daftarBarang.get(row);

        switch (column) {
            case 0:
                return b.getKode();

            case 1:
                return b.getNama();

            case 2:
                return b.getKategori();

            case 3:
                return b.getJumlah();

            case 4:
                return b.getHarga();

            case 5:
                return b.getNilaiPersediaan();

            default:
                return null;
        }
    }

    // Mengambil objek barang berdasarkan baris
    public Barang getBarangAt(int row) {
        return daftarBarang.get(row);
    }

    // Sel tabel tidak dapat diedit langsung
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}