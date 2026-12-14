package p06.gui;

import p06.Barang;
import p06.BarangService;
import p06.BarangTableModel;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;

import javax.swing.*;
import javax.swing.table.TableRowSorter;

public class MainFrame extends JFrame {

    // Service untuk mengelola data barang.
    private final BarangService service;

    // Komponen form input.
    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtKategori;
    private JTextField txtJumlah;
    private JTextField txtHarga;
    private JTextField txtCari;

    // Komponen tabel.
    private JTable tabel;
    private BarangTableModel model;
    private TableRowSorter<BarangTableModel> sorter;

    // Constructor utama.
    public MainFrame(BarangService service) {

        this.service = service;

        setTitle("Aplikasi Inventaris Barang - Tugas 06");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // =================================
        // JUDUL APLIKASI
        // =================================

        JLabel judul = new JLabel(
            "SISTEM INVENTARIS BARANG",
            JLabel.CENTER
        );

        judul.setFont(
            new java.awt.Font(
                "Arial",
                java.awt.Font.BOLD,
                22
            )
        );

        judul.setBorder(
            BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(judul, BorderLayout.NORTH);

        // =================================
        // FORM DATA BARANG
        // =================================

        JPanel panelForm = new JPanel(
            new GridLayout(5, 2, 10, 10)
        );

        panelForm.setBorder(
            BorderFactory.createTitledBorder("Form Data Barang")
        );

        txtKode = new JTextField();
        txtNama = new JTextField();
        txtKategori = new JTextField();
        txtJumlah = new JTextField();
        txtHarga = new JTextField();

        panelForm.add(new JLabel("Kode Barang"));
        panelForm.add(txtKode);

        panelForm.add(new JLabel("Nama Barang"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Kategori"));
        panelForm.add(txtKategori);

        panelForm.add(new JLabel("Jumlah"));
        panelForm.add(txtJumlah);

        panelForm.add(new JLabel("Harga"));
        panelForm.add(txtHarga);

        // =================================
        // TOMBOL CRUD DAN LAPORAN
        // =================================

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");

        // Tombol baru untuk Tugas 06.
        JButton btnLaporan = new JButton("Laporan Cetak");

        JPanel panelTombol = new JPanel();

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);
        panelTombol.add(btnLaporan);

        // =================================
        // PENCARIAN DATA
        // =================================

        txtCari = new JTextField(20);

        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");

        JPanel panelCari = new JPanel();

        panelCari.add(new JLabel("Cari Kode/Nama:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnSemua);

        // =================================
        // TABEL INVENTARIS BARANG
        // =================================

        model = new BarangTableModel();

        tabel = new JTable(model);
        tabel.setRowHeight(25);

        sorter = new TableRowSorter<>(model);
        tabel.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(tabel);

        // =================================
        // PANEL DAFTAR INVENTARIS
        // =================================

        JPanel panelTabel = new JPanel(
            new BorderLayout(5, 5)
        );

        panelTabel.setBorder(
            BorderFactory.createTitledBorder(
                "Daftar Inventaris Barang"
            )
        );

        // Panel kontrol menampung tombol dan pencarian.
        JPanel panelKontrol = new JPanel(
            new BorderLayout(5, 5)
        );

        panelKontrol.add(
            panelTombol,
            BorderLayout.NORTH
        );

        panelKontrol.add(
            panelCari,
            BorderLayout.SOUTH
        );

        // Kontrol diletakkan di atas tabel.
        panelTabel.add(
            panelKontrol,
            BorderLayout.NORTH
        );

        // Tabel mengisi area tengah.
        panelTabel.add(
            scroll,
            BorderLayout.CENTER
        );

        // =================================
        // PANEL UTAMA
        // =================================

        JPanel panelIsi = new JPanel(
            new BorderLayout(10, 10)
        );

        panelIsi.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        panelIsi.add(
            panelForm,
            BorderLayout.NORTH
        );

        panelIsi.add(
            panelTabel,
            BorderLayout.CENTER
        );

        add(panelIsi, BorderLayout.CENTER);

        // =================================
        // EVENT TOMBOL TAMBAH
        // =================================

        btnTambah.addActionListener(e -> tambah());

        // =================================
        // EVENT TOMBOL UBAH
        // =================================

        btnUbah.addActionListener(e -> ubah());

        // =================================
        // EVENT TOMBOL HAPUS
        // =================================

        btnHapus.addActionListener(e -> hapus());

        // =================================
        // EVENT TOMBOL BERSIHKAN
        // =================================

        btnBersihkan.addActionListener(e -> bersihkan());

        // =================================
        // EVENT PENCARIAN
        // =================================

        btnCari.addActionListener(e -> cari());

        btnSemua.addActionListener(e -> {
            txtCari.setText("");
            muatData();
        });

        // =================================
        // EVENT TOMBOL LAPORAN TUGAS 06
        // =================================

        btnLaporan.addActionListener(e -> {

            LaporanFrame laporan =
                new LaporanFrame(service);

            laporan.setVisible(true);
        });

        // =================================
        // EVENT PILIH BARIS TABEL
        // =================================

        tabel.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int baris = tabel.getSelectedRow();

                if (baris >= 0) {

                    int index =
                        tabel.convertRowIndexToModel(baris);

                    Barang b = model.getBarang(index);

                    txtKode.setText(b.getKode());
                    txtNama.setText(b.getNama());
                    txtKategori.setText(b.getKategori());

                    txtJumlah.setText(
                        String.valueOf(b.getJumlah())
                    );

                    txtHarga.setText(
                        String.valueOf(b.getHarga())
                    );
                }
            }
        });

        // Memuat data saat aplikasi dibuka.
        muatData();
    }

    // =================================
    // FUNGSI TAMBAH BARANG
    // =================================

    private void tambah() {

        try {

            Barang b = ambilInput();

            service.simpan(b);

            JOptionPane.showMessageDialog(
                this,
                "Data barang berhasil ditambahkan!"
            );

            bersihkan();
            muatData();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Jumlah dan harga harus berupa angka!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage()
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal menambahkan data: " + e.getMessage()
            );
        }
    }

    // =================================
    // FUNGSI UBAH BARANG
    // =================================

    private void ubah() {

        try {

            if (txtKode.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin diubah!"
                );

                return;
            }

            Barang b = ambilInput();

            service.ubah(b);

            JOptionPane.showMessageDialog(
                this,
                "Data barang berhasil diubah!"
            );

            bersihkan();
            muatData();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Jumlah dan harga harus berupa angka!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage()
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal mengubah data: " + e.getMessage()
            );
        }
    }

    // =================================
    // FUNGSI HAPUS BARANG
    // =================================

    private void hapus() {

        try {

            String kode = txtKode.getText().trim();

            if (kode.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin dihapus!"
                );

                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {

                service.hapus(kode);

                JOptionPane.showMessageDialog(
                    this,
                    "Data barang berhasil dihapus!"
                );

                bersihkan();
                muatData();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal menghapus data: " + e.getMessage()
            );
        }
    }

    // =================================
    // MENGAMBIL INPUT FORM
    // =================================

    private Barang ambilInput() {

        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = txtKategori.getText().trim();

        if (
            kode.isEmpty() ||
            nama.isEmpty() ||
            kategori.isEmpty() ||
            txtJumlah.getText().trim().isEmpty() ||
            txtHarga.getText().trim().isEmpty()
        ) {

            throw new IllegalArgumentException(
                "Semua data harus diisi!"
            );
        }

        int jumlah = Integer.parseInt(
            txtJumlah.getText().trim()
        );

        double harga = Double.parseDouble(
            txtHarga.getText().trim()
        );

        return new Barang(
            kode,
            nama,
            kategori,
            jumlah,
            harga
        );
    }

    // =================================
    // FUNGSI BERSIHKAN FORM
    // =================================

    private void bersihkan() {

        txtKode.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");

        tabel.clearSelection();
    }

    // =================================
    // MEMUAT DATA BARANG
    // =================================

    private void muatData() {

        try {

            List<Barang> data = service.semua();

            model.setData(data);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat data: " + e.getMessage()
            );
        }
    }

    // =================================
    // FUNGSI PENCARIAN BARANG
    // =================================

    private void cari() {

        try {

            String keyword = txtCari.getText().trim();

            List<Barang> hasil = service.cari(keyword);

            model.setData(hasil);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Pencarian gagal: " + e.getMessage()
            );
        }
    }
}