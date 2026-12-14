package p13;

import java.awt.BorderLayout;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class Main {

    // Menyimpan data barang yang akan ditampilkan.
    static class Barang {
        String kode;
        String nama;
        int jumlah;

        Barang(String kode, String nama, int jumlah) {
            this.kode = kode;
            this.nama = nama;
            this.jumlah = jumlah;
        }
    }

    // Mengambil data barang berdasarkan ambang stok.
    static List<Barang> bacaData(int ambang) throws SQLException {

        String sql = "SELECT kode, nama, jumlah FROM barang "
                   + "WHERE jumlah < ? "
                   + "ORDER BY nama ASC, kode ASC";

        List<Barang> data = new ArrayList<>();

        try (Connection conn = Db.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ambang);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    data.add(new Barang(
                        rs.getString("kode"),
                        rs.getString("nama"),
                        rs.getInt("jumlah")
                    ));
                }
            }
        }

        // Mengembalikan data sebagai snapshot.
        return Collections.unmodifiableList(data);
    }

    // Menampilkan laporan ke dalam JTable.
    static void tampilkan(List<Barang> data, int ambang) {

        String judul = "Laporan Stok Menipis - Jumlah < " + ambang;

        String[] kolom = {
            "Kode Barang", "Nama Barang", "Jumlah Stok"
        };

        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Memasukkan data ke tabel.
        for (Barang b : data) {
            model.addRow(new Object[]{
                b.kode, b.nama, b.jumlah
            });
        }

        JTable tabel = new JTable(model);
        tabel.getTableHeader().setReorderingAllowed(false);

        JLabel status = new JLabel(
            data.isEmpty()
                ? "Tidak ada barang dengan stok di bawah " + ambang
                : "Jumlah barang ditemukan: " + data.size()
        );

        JButton cetak = new JButton("Cetak Laporan");

        // Tombol cetak dinonaktifkan jika data kosong.
        cetak.setEnabled(!data.isEmpty());

        cetak.addActionListener(e -> {
            try {
                boolean selesai = tabel.print(
                    JTable.PrintMode.FIT_WIDTH,
                    new MessageFormat(judul),
                    new MessageFormat("Halaman {0}")
                );

                if (selesai) {
                    status.setText("Proses cetak selesai.");
                } else {
                    status.setText("Pencetakan dibatalkan.");
                }

            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(
                    null,
                    "Cetak gagal. Periksa printer!",
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.add(status, BorderLayout.CENTER);
        bawah.add(cetak, BorderLayout.EAST);

        JFrame frame = new JFrame(judul);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        frame.add(new JScrollPane(tabel), BorderLayout.CENTER);
        frame.add(bawah, BorderLayout.SOUTH);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Program utama.
    public static void main(String[] args) {

        try {
            // Ambang default adalah 5.
            int ambang = args.length == 0
                ? 5
                : Integer.parseInt(args[0]);

            if (ambang < 0) {
                throw new IllegalArgumentException();
            }

            // Membaca data sebelum membuat tampilan.
            List<Barang> snapshot = bacaData(ambang);

            SwingUtilities.invokeLater(
                () -> tampilkan(snapshot, ambang)
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                null, "Ambang harus berupa bilangan bulat!"
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                null, "Ambang tidak boleh negatif!"
            );

        } catch (SQLException e) {

    e.printStackTrace();

    JOptionPane.showMessageDialog(
        null,
        "Laporan gagal dimuat!\n" + e.getMessage(),
        "Database Error",
        JOptionPane.ERROR_MESSAGE
    );
        }
    }
}