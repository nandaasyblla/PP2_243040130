package p05;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class BarangTableModel extends AbstractTableModel {

    private final String[] kolom = {
        "Kode",
        "Nama Barang",
        "Kategori",
        "Jumlah",
        "Harga",
        "Nilai Persediaan"
    };

    private List<Barang> data = new ArrayList<>();

    public void setData(List<Barang> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public Barang getBarang(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int row, int column) {

        Barang b = data.get(row);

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
}