package p03;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;

public class Main extends JFrame {

    // Objek untuk mengakses database
    private final BarangDAO dao = new BarangDAO();

    // Model dan komponen tabel
    private final BarangTableModel model =
            new BarangTableModel();

    private final JTable tabel = new JTable(model);

    // Komponen input
    private final JTextField txtKode = new JTextField(15);
    private final JTextField txtNama = new JTextField(15);
    private final JTextField txtKategori = new JTextField(15);
    private final JTextField txtJumlah = new JTextField(15);
    private final JTextField txtHarga = new JTextField(15);
    private final JTextField txtCari = new JTextField(20);

    // Constructor
    public Main() {

        setTitle("Aplikasi Inventaris Barang - Tugas 04 JDBC");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buatTampilan();
        aturEvent();

        // Memuat data pertama kali dari database
        refreshTabel();
    }

    // Membuat tampilan aplikasi
    private void buatTampilan() {

        setLayout(new BorderLayout(10, 10));

        // Judul aplikasi
        JLabel judul = new JLabel(
            "SISTEM INVENTARIS BARANG",
            SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(judul, BorderLayout.NORTH);

        // Panel input barang
        JPanel panelInput = new JPanel(new GridLayout(5, 2, 8, 8));

        panelInput.setBorder(
            BorderFactory.createTitledBorder("Form Data Barang")
        );

        panelInput.add(new JLabel("Kode Barang"));
        panelInput.add(txtKode);

        panelInput.add(new JLabel("Nama Barang"));
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Kategori"));
        panelInput.add(txtKategori);

        panelInput.add(new JLabel("Jumlah"));
        panelInput.add(txtJumlah);

        panelInput.add(new JLabel("Harga"));
        panelInput.add(txtHarga);

        // Tombol CRUD
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");

        JPanel panelTombol = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersih);

        // Panel pencarian
        JButton btnCari = new JButton("Cari");
        JButton btnRefresh = new JButton("Tampilkan Semua");

        JPanel panelCari = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        panelCari.setBorder(
            BorderFactory.createTitledBorder("Pencarian Barang")
        );

        panelCari.add(new JLabel("Kode / Nama:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnRefresh);

        // Panel bagian atas
        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));

        panelAtas.setBorder(
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );

        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // Pengaturan tabel
        tabel.setRowHeight(25);
        tabel.setAutoCreateRowSorter(true);

        JScrollPane scroll = new JScrollPane(tabel);

        // Panel tengah
        JPanel panelTengah = new JPanel(new BorderLayout(5, 5));

        panelTengah.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 10)
        );

        panelTengah.add(panelCari, BorderLayout.NORTH);
        panelTengah.add(scroll, BorderLayout.CENTER);

        // Menggabungkan form dan tabel dalam satu panel utama
        JPanel kontenUtama = new JPanel(new BorderLayout(5, 5));

        // Form input dan tombol berada di bagian atas
        kontenUtama.add(panelAtas, BorderLayout.NORTH);

        // Pencarian dan tabel berada di bagian tengah
        kontenUtama.add(panelTengah, BorderLayout.CENTER);

        // Menampilkan seluruh konten pada JFrame
        add(kontenUtama, BorderLayout.CENTER);

        // Event tombol tambah
        btnTambah.addActionListener(e -> tambahBarang());

        // Event tombol ubah
        btnUbah.addActionListener(e -> ubahBarang());

        // Event tombol hapus
        btnHapus.addActionListener(e -> hapusBarang());

        // Event tombol bersihkan
        btnBersih.addActionListener(e -> bersihkanForm());

        // Event pencarian
        btnCari.addActionListener(e -> cariBarang());

        // Event refresh
        btnRefresh.addActionListener(e -> {
            txtCari.setText("");
            refreshTabel();
        });

        // Memilih data pada tabel
        tabel.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() != -1) {

                int baris = tabel.convertRowIndexToModel(
                    tabel.getSelectedRow()
                );

                Barang b = model.getBarangAt(baris);

                txtKode.setText(b.getKode());
                txtNama.setText(b.getNama());
                txtKategori.setText(b.getKategori());
                txtJumlah.setText(
                    String.valueOf(b.getJumlah())
                );
                txtHarga.setText(
                    b.getHarga().toPlainString()
                );
            }
        });
    }

    // Mengambil dan memvalidasi input
    private Barang ambilInput() {

        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = txtKategori.getText().trim();

        if (kode.isEmpty() || nama.isEmpty()
                || kategori.isEmpty()
                || txtJumlah.getText().trim().isEmpty()
                || txtHarga.getText().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Semua data harus diisi!"
            );
        }

        int jumlah = Integer.parseInt(
            txtJumlah.getText().trim()
        );

        BigDecimal harga = new BigDecimal(
            txtHarga.getText().trim()
        );

        if (jumlah < 0 || harga.signum() < 0) {
            throw new IllegalArgumentException(
                "Jumlah dan harga tidak boleh negatif!"
            );
        }

        if (harga.scale() > 2 || harga.precision() > 15) {
            throw new IllegalArgumentException(
                "Harga maksimal 15 digit dengan 2 angka desimal."
            );
        }

        return new Barang(
            kode, nama, kategori, jumlah, harga
        );
    }

    // Menambahkan data ke database
    private void tambahBarang() {

        try {
            Barang b = ambilInput();

            dao.tambah(b);

            refreshTabel();
            bersihkanForm();

            JOptionPane.showMessageDialog(
                this, "Data barang berhasil ditambahkan!"
            );

        } catch (NumberFormatException e) {

            tampilkanError("Jumlah atau harga harus berupa angka.");

        } catch (IllegalArgumentException | SQLException e) {

            tampilkanError(e.getMessage());
        }
    }

    // Mengubah data pada database
    private void ubahBarang() {

        try {
            if (tabel.getSelectedRow() == -1) {
                throw new IllegalArgumentException(
                    "Pilih data yang ingin diubah!"
                );
            }

            Barang b = ambilInput();

            dao.ubah(b);

            refreshTabel();
            bersihkanForm();

            JOptionPane.showMessageDialog(
                this, "Data barang berhasil diubah!"
            );

        } catch (NumberFormatException e) {

            tampilkanError("Jumlah atau harga harus berupa angka.");

        } catch (IllegalArgumentException | SQLException e) {

            tampilkanError(e.getMessage());
        }
    }

    // Menghapus data dari database
    private void hapusBarang() {

        try {
            if (tabel.getSelectedRow() == -1) {
                throw new IllegalArgumentException(
                    "Pilih data yang ingin dihapus!"
                );
            }

            String kode = txtKode.getText().trim();

            int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang " + kode + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {

                dao.hapus(kode);

                refreshTabel();
                bersihkanForm();

                JOptionPane.showMessageDialog(
                    this, "Data berhasil dihapus!"
                );
            }

        } catch (IllegalArgumentException | SQLException e) {

            tampilkanError(e.getMessage());
        }
    }

    // Melakukan pencarian berdasarkan kode atau nama
    private void cariBarang() {

        try {
            String keyword = txtCari.getText().trim();

            model.setData(dao.cari(keyword));

        } catch (SQLException e) {

            tampilkanError(e.getMessage());
        }
    }

    // Mengambil ulang data dari database
    private void refreshTabel() {

        try {
            model.setData(dao.getSemua());

        } catch (SQLException | IllegalStateException e) {

            tampilkanError(
                "Data gagal dimuat. Periksa koneksi database.\n"
                + e.getMessage()
            );
        }
    }

    // Mengosongkan form
    private void bersihkanForm() {

        txtKode.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");

        tabel.clearSelection();
    }

    // Menampilkan pesan kesalahan
    private void tampilkanError(String pesan) {

        JOptionPane.showMessageDialog(
            this,
            pesan,
            "Terjadi Kesalahan",
            JOptionPane.ERROR_MESSAGE
        );
    }

    // Mengatur event tambahan
    private void aturEvent() {

        // Kode barang tidak dapat diubah ketika memilih data
        tabel.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() != -1) {

                txtKode.setEditable(false);

            } else {

                txtKode.setEditable(true);
            }
        });
    }

    // Menjalankan aplikasi
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}