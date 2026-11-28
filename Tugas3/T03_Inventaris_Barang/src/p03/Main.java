package p03;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import javax.swing.event.ListSelectionEvent;

public class Main extends JFrame {

    // Komponen form input
    private final JTextField txtKode = new JTextField(18);
    private final JTextField txtNama = new JTextField(18);
    private final JComboBox<String> cmbKategori =
            new JComboBox<>(new String[]{
                "Elektronik", "ATK", "Perlengkapan"
            });
    private final JTextField txtJumlah = new JTextField(18);
    private final JTextField txtHarga = new JTextField(18);

    // Komponen tabel
    private final BarangTableModel tableModel;
    private final JTable tabel;

    // Menyimpan identitas barang yang sedang dipilih
    private String kodeTerpilih = null;

    public Main() {
        super("Aplikasi Inventaris Barang");

        // Membuat model tabel dengan data awal
        tableModel = new BarangTableModel(dataAwal());

        // Menghubungkan JTable dengan TableModel
        tabel = new JTable(tableModel);

        aturTampilan();
        pasangEvent();
    }

    // Membuat 10 data barang awal
    private List<Barang> dataAwal() {
        List<Barang> daftar = new ArrayList<>();

        daftar.add(new Barang("BRG001", "Laptop",
                "Elektronik", 5, new BigDecimal("7500000")));

        daftar.add(new Barang("BRG002", "Mouse",
                "Elektronik", 15, new BigDecimal("85000")));

        daftar.add(new Barang("BRG003", "Keyboard",
                "Elektronik", 10, new BigDecimal("150000")));

        daftar.add(new Barang("BRG004", "Monitor",
                "Elektronik", 4, new BigDecimal("1850000")));

        daftar.add(new Barang("BRG005", "Buku Tulis",
                "ATK", 50, new BigDecimal("5000")));

        daftar.add(new Barang("BRG006", "Pulpen",
                "ATK", 100, new BigDecimal("3000")));

        daftar.add(new Barang("BRG007", "Pensil",
                "ATK", 75, new BigDecimal("2500")));

        daftar.add(new Barang("BRG008", "Kertas A4",
                "ATK", 20, new BigDecimal("55000")));

        daftar.add(new Barang("BRG009", "Kursi",
                "Perlengkapan", 8, new BigDecimal("275000")));

        daftar.add(new Barang("BRG010", "Meja",
                "Perlengkapan", 6, new BigDecimal("650000")));

        return daftar;
    }

    // Mengatur seluruh tampilan aplikasi
    private void aturTampilan() {

        setTitle("Aplikasi Inventaris Barang");
        setSize(1050, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Judul aplikasi
        JLabel judul = new JLabel("DATA INVENTARIS BARANG");
        judul.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 4, 12)
        );

        add(judul, BorderLayout.NORTH);

        // Panel form input
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(
                BorderFactory.createTitledBorder("Form Data Barang")
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        tambahBarisForm(panelForm, gbc, 0, "Kode Barang", txtKode);
        tambahBarisForm(panelForm, gbc, 1, "Nama Barang", txtNama);
        tambahBarisForm(panelForm, gbc, 2, "Kategori", cmbKategori);
        tambahBarisForm(panelForm, gbc, 3, "Jumlah", txtJumlah);
        tambahBarisForm(panelForm, gbc, 4, "Harga Satuan", txtHarga);

        // Tombol operasi data
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;

        panelForm.add(panelTombol, gbc);

        JPanel panelKiri = new JPanel(new BorderLayout());
        panelKiri.add(panelForm, BorderLayout.NORTH);
        panelKiri.setBorder(
                BorderFactory.createEmptyBorder(8, 8, 8, 4)
        );

        // Mengatur JTable
        tabel.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        // Mengaktifkan fitur sorting pada header tabel
        tabel.setAutoCreateRowSorter(true);
        tabel.setFillsViewportHeight(true);

        // JScrollPane agar tabel dapat digulir
        JScrollPane scrollTabel = new JScrollPane(tabel);

        scrollTabel.setBorder(
                BorderFactory.createTitledBorder("Daftar Inventaris")
        );

        add(panelKiri, BorderLayout.WEST);
        add(scrollTabel, BorderLayout.CENTER);

        // Event tombol
        btnTambah.addActionListener(e -> tambahData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersihkan.addActionListener(e -> bersihkanForm());
    }

    // Menambahkan label dan input ke dalam panel form
    private void tambahBarisForm(
            JPanel panel,
            GridBagConstraints gbc,
            int baris,
            String label,
            java.awt.Component input) {

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = baris;

        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(input, gbc);
    }

    // Mengatur event ketika pengguna memilih baris JTable
    private void pasangEvent() {

        tabel.getSelectionModel().addListSelectionListener(
                (ListSelectionEvent event) -> {

            if (!event.getValueIsAdjusting()) {

                int barisView = tabel.getSelectedRow();

                if (barisView >= 0) {

                    // Mengubah indeks view menjadi indeks model
                    int barisModel =
                            tabel.convertRowIndexToModel(barisView);

                    Barang barang =
                            tableModel.getBarang(barisModel);

                    // Mengisi form berdasarkan barang terpilih
                    kodeTerpilih = barang.getKode();

                    txtKode.setText(barang.getKode());
                    txtNama.setText(barang.getNama());
                    cmbKategori.setSelectedItem(barang.getKategori());
                    txtJumlah.setText(
                            String.valueOf(barang.getJumlah())
                    );
                    txtHarga.setText(
                            barang.getHarga().toPlainString()
                    );
                }
            }
        });
    }

    // Membaca dan memvalidasi input form
    private Barang bacaInputForm(String kodeLama) {

        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();

        Object kategoriInput = cmbKategori.getSelectedItem();

        String kategori = kategoriInput == null
                ? ""
                : kategoriInput.toString().trim();

        // Validasi input kosong
        if (kode.isEmpty() || nama.isEmpty() || kategori.isEmpty()) {
            tampilkanPesan(
                    "Kode, nama, dan kategori wajib diisi."
            );
            return null;
        }

        // Validasi kode duplikat
        if (tableModel.kodeSudahAda(kode, kodeLama)) {
            tampilkanPesan(
                    "Kode barang sudah digunakan."
            );
            txtKode.requestFocus();
            return null;
        }

        int jumlah;
        BigDecimal harga;

        // Validasi jumlah
        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());

            if (jumlah < 0) {
                tampilkanPesan("Jumlah tidak boleh negatif.");
                txtJumlah.requestFocus();
                return null;
            }

        } catch (NumberFormatException ex) {
            tampilkanPesan(
                    "Jumlah harus berupa bilangan bulat."
            );
            txtJumlah.requestFocus();
            return null;
        }

        // Validasi harga
        try {
            harga = new BigDecimal(txtHarga.getText().trim());

            if (harga.compareTo(BigDecimal.ZERO) < 0) {
                tampilkanPesan("Harga tidak boleh negatif.");
                txtHarga.requestFocus();
                return null;
            }

        } catch (NumberFormatException ex) {
            tampilkanPesan(
                    "Harga harus berupa angka yang valid."
            );
            txtHarga.requestFocus();
            return null;
        }

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    // Proses menambahkan barang
    private void tambahData() {

        Barang barang = bacaInputForm(null);

        if (barang == null) {
            return;
        }

        tableModel.tambahBarang(barang);

        tampilkanPesan(
                "Data barang berhasil ditambahkan."
        );

        bersihkanForm();
    }

    // Proses mengubah barang
    private void ubahData() {

        if (kodeTerpilih == null) {
            tampilkanPesan(
                    "Pilih barang yang akan diubah terlebih dahulu."
            );
            return;
        }

        Barang barangBaru = bacaInputForm(kodeTerpilih);

        if (barangBaru == null) {
            return;
        }

        boolean berhasil = tableModel.ubahBarang(
                kodeTerpilih, barangBaru
        );

        if (berhasil) {
            tampilkanPesan("Data barang berhasil diubah.");
            bersihkanForm();
        } else {
            tampilkanPesan("Data barang tidak ditemukan.");
            bersihkanForm();
        }
    }

    // Proses menghapus barang
    private void hapusData() {

        if (kodeTerpilih == null) {
            tampilkanPesan(
                    "Pilih barang yang akan dihapus terlebih dahulu."
            );
            return;
        }

        // Menampilkan dialog konfirmasi
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang dengan kode "
                        + kodeTerpilih + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            boolean berhasil =
                    tableModel.hapusBarang(kodeTerpilih);

            if (berhasil) {
                tampilkanPesan(
                        "Data barang berhasil dihapus."
                );
            } else {
                tampilkanPesan(
                        "Data barang tidak ditemukan."
                );
            }

            bersihkanForm();
        }
    }

    // Mengosongkan seluruh input form
    private void bersihkanForm() {

        kodeTerpilih = null;

        txtKode.setText("");
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");

        tabel.clearSelection();
        txtKode.requestFocus();
    }

    // Menampilkan pesan informasi
    private void tampilkanPesan(String pesan) {
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Method utama untuk menjalankan aplikasi
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Main aplikasi = new Main();
            aplikasi.setVisible(true);
        });
    }
}