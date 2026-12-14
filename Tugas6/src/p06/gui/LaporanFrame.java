package p06.gui;

import p06.Barang;
import p06.BarangService;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.print.PrinterException;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LaporanFrame extends JFrame {

    // Service untuk mengambil data barang dari DAO.
    private final BarangService service;

    // Komponen antarmuka.
    private JComboBox<String> cmbKategori;
    private JTable tabel;
    private DefaultTableModel model;

    private JLabel lblTanggal;
    private JLabel lblTotal;
    private JLabel lblStatus;

    private JButton btnTampilkan;
    private JButton btnMuatUlang;
    private JButton btnCetak;

    // Menyimpan data laporan.
    private List<Barang> dataLaporan = new ArrayList<>();

    // Format angka rupiah.
    private final NumberFormat rupiah =
        NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("id-ID")
        );

    // Constructor.
    public LaporanFrame(BarangService service) {

        this.service = service;

        setTitle("Laporan Inventaris Barang - Tugas 06");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // =================================
        // JUDUL LAPORAN
        // =================================

        JLabel judul = new JLabel(
            "LAPORAN INVENTARIS BARANG",
            JLabel.CENTER
        );

        judul.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        judul.setBorder(
            BorderFactory.createEmptyBorder(15, 5, 5, 5)
        );

        lblTanggal = new JLabel();

        lblTanggal.setHorizontalAlignment(
            JLabel.CENTER
        );

        JPanel panelJudul = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        panelJudul.add(judul);
        panelJudul.add(lblTanggal);

        add(panelJudul, BorderLayout.NORTH);

        // =================================
        // FILTER KATEGORI
        // =================================

        cmbKategori = new JComboBox<>();

        btnTampilkan = new JButton("Tampilkan");
        btnMuatUlang = new JButton("Muat Ulang");

        JPanel panelFilter = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        panelFilter.setBorder(
            BorderFactory.createTitledBorder(
                "Filter Laporan"
            )
        );

        panelFilter.add(new JLabel("Kategori:"));
        panelFilter.add(cmbKategori);
        panelFilter.add(btnTampilkan);
        panelFilter.add(btnMuatUlang);

        // =================================
        // TABEL LAPORAN
        // =================================

        model = new DefaultTableModel(
            new Object[]{
                "No",
                "Kode Barang",
                "Nama Barang",
                "Kategori",
                "Jumlah",
                "Harga",
                "Nilai Persediaan"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        tabel = new JTable(model);

        tabel.setRowHeight(25);

        tabel.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabel);

        // =================================
        // PANEL TOTAL DAN STATUS
        // =================================

        lblTotal = new JLabel(
            "Total Nilai Persediaan: Rp0"
        );

        lblTotal.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        lblStatus = new JLabel("Siap menampilkan laporan.");

        JPanel panelBawah = new JPanel(
            new BorderLayout(10, 10)
        );

        panelBawah.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        panelBawah.add(lblTotal, BorderLayout.NORTH);
        panelBawah.add(lblStatus, BorderLayout.CENTER);

        // =================================
        // TOMBOL CETAK
        // =================================

        btnCetak = new JButton("Cetak Laporan");

        JPanel panelCetak = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        panelCetak.add(btnCetak);

        panelBawah.add(
            panelCetak,
            BorderLayout.SOUTH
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
            panelFilter,
            BorderLayout.NORTH
        );

        panelIsi.add(
            scroll,
            BorderLayout.CENTER
        );

        panelIsi.add(
            panelBawah,
            BorderLayout.SOUTH
        );

        add(panelIsi, BorderLayout.CENTER);

        // =================================
        // EVENT TOMBOL
        // =================================

        btnTampilkan.addActionListener(
            e -> tampilkanLaporan()
        );

        btnMuatUlang.addActionListener(e -> {
            muatKategori();
            tampilkanLaporan();
        });

        btnCetak.addActionListener(
            e -> cetakLaporan()
        );

        // Memuat kategori dan laporan awal.
        muatKategori();
        tampilkanLaporan();
    }

    // =================================
    // MEMUAT PILIHAN KATEGORI
    // =================================

    private void muatKategori() {

        try {

            String pilihanLama =
                (String) cmbKategori.getSelectedItem();

            List<Barang> semuaBarang = service.semua();

            cmbKategori.removeAllItems();

            cmbKategori.addItem("Semua Kategori");

            // Mengambil kategori unik.
            TreeSet<String> kategori =
                new TreeSet<>();

            for (Barang b : semuaBarang) {
                kategori.add(b.getKategori());
            }

            for (String k : kategori) {
                cmbKategori.addItem(k);
            }

            // Pilihan khusus untuk pengujian data kosong.
            cmbKategori.addItem("Makanan");

            if (pilihanLama != null) {

                cmbKategori.setSelectedItem(pilihanLama);

                if (cmbKategori.getSelectedItem() == null) {
                    cmbKategori.setSelectedIndex(0);
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat kategori: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =================================
    // MENAMPILKAN LAPORAN
    // =================================

    private void tampilkanLaporan() {

        try {

            // Mengambil seluruh data melalui service.
            List<Barang> semuaBarang = service.semua();

            dataLaporan.clear();
            model.setRowCount(0);

            String kategori =
                (String) cmbKategori.getSelectedItem();

            if (kategori == null) {
                kategori = "Semua Kategori";
            }

            // Memfilter data sesuai kategori.
            for (Barang b : semuaBarang) {

                if (kategori.equals("Semua Kategori")) {

                    dataLaporan.add(b);

                } else if (
                    kategori.equals("Makanan (Uji Data Kosong)")
                ) {

                    // Kategori khusus untuk menguji hasil kosong.
                    continue;

                } else if (
                    b.getKategori().equalsIgnoreCase(kategori)
                ) {

                    dataLaporan.add(b);
                }
            }

            // Menghitung total nilai persediaan.
            double total = 0;

            int nomor = 1;

            for (Barang b : dataLaporan) {

                double nilai =
                    b.getJumlah() * b.getHarga();

                total += nilai;

                model.addRow(new Object[]{
                    nomor++,
                    b.getKode(),
                    b.getNama(),
                    b.getKategori(),
                    b.getJumlah(),
                    rupiah.format(b.getHarga()),
                    rupiah.format(nilai)
                });
            }

            // Memperbarui tanggal.
            String tanggal =
                new SimpleDateFormat(
                    "dd-MM-yyyy HH:mm:ss"
                ).format(new Date());

            lblTanggal.setText(
                "Tanggal Cetak: " + tanggal
            );

            // Menampilkan total.
            lblTotal.setText(
                "Total Nilai Persediaan: "
                + rupiah.format(total)
            );

            // Memperbarui status.
            if (dataLaporan.isEmpty()) {

                lblStatus.setText(
                    "Tidak ada data barang pada kategori ini."
                );

                btnCetak.setEnabled(false);

            } else {

                lblStatus.setText(
                    "Jumlah barang: " + dataLaporan.size()
                );

                btnCetak.setEnabled(true);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat laporan: " + e.getMessage(),
                "Laporan Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =================================
    // FUNGSI CETAK LAPORAN
    // =================================

    private void cetakLaporan() {

        if (dataLaporan.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Tidak ada data yang dapat dicetak."
            );

            return;
        }

        try {

            String kategori =
                (String) cmbKategori.getSelectedItem();

            // Menggunakan fasilitas Java Printing.
            boolean selesai = tabel.print(
                JTable.PrintMode.FIT_WIDTH,

                new MessageFormat(
                    "Laporan Inventaris Barang - " + kategori
                ),

                new MessageFormat(
                    "Halaman {0}"
                )
            );

            if (selesai) {

                lblStatus.setText(
                    "Proses cetak selesai menurut sistem pencetakan."
                );

            } else {

                lblStatus.setText(
                    "Pencetakan dibatalkan oleh pengguna."
                );
            }

        } catch (PrinterException e) {

            JOptionPane.showMessageDialog(
                this,
                "Pencetakan gagal: " + e.getMessage(),
                "Printer Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}