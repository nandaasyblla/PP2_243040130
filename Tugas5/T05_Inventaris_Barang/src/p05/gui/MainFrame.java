package p05.gui;

import p05.*;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private final BarangService service;

    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtKategori;
    private JTextField txtJumlah;
    private JTextField txtHarga;
    private JTextField txtCari;

    private JTable tabel;
    private BarangTableModel model;
    private TableRowSorter<BarangTableModel> sorter;

    public MainFrame(BarangService service) {

        this.service = service;

        setTitle("Aplikasi Inventaris Barang - Tugas 05");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buatKomponen();
        muatData();
    }

    private void buatKomponen() {

        setLayout(new BorderLayout(10, 10));

        // Judul aplikasi
        JLabel judul = new JLabel(
            "SISTEM INVENTARIS BARANG",
            SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setBorder(BorderFactory.createEmptyBorder(
            15, 10, 15, 10
        ));

        add(judul, BorderLayout.NORTH);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(
            5, 15, 15, 15
        ));

        // Form barang
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder(
            "Form Data Barang"
        ));

        txtKode = new JTextField();
        txtNama = new JTextField();
        txtKategori = new JTextField();
        txtJumlah = new JTextField();
        txtHarga = new JTextField();

        form.add(new JLabel("Kode Barang"));
        form.add(txtKode);

        form.add(new JLabel("Nama Barang"));
        form.add(txtNama);

        form.add(new JLabel("Kategori"));
        form.add(txtKategori);

        form.add(new JLabel("Jumlah"));
        form.add(txtJumlah);

        form.add(new JLabel("Harga"));
        form.add(txtHarga);

        panelUtama.add(form, BorderLayout.NORTH);

        // Tombol CRUD
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");

        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersihkan);

        // Pencarian
        JPanel pencarian = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtCari = new JTextField(20);

        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");

        pencarian.add(new JLabel("Cari Kode/Nama:"));
        pencarian.add(txtCari);
        pencarian.add(btnCari);
        pencarian.add(btnSemua);

        JPanel panelAtasTabel = new JPanel(new BorderLayout());
        panelAtasTabel.add(tombol, BorderLayout.NORTH);
        panelAtasTabel.add(pencarian, BorderLayout.SOUTH);

        // Tabel
        model = new BarangTableModel();
        tabel = new JTable(model);

        sorter = new TableRowSorter<>(model);
        tabel.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(tabel);

        JPanel panelTabel = new JPanel(new BorderLayout(5, 5));
        panelTabel.setBorder(BorderFactory.createTitledBorder(
            "Daftar Inventaris Barang"
        ));

        panelTabel.add(panelAtasTabel, BorderLayout.NORTH);
        panelTabel.add(scroll, BorderLayout.CENTER);

        panelUtama.add(panelTabel, BorderLayout.CENTER);

        add(panelUtama, BorderLayout.CENTER);

        // Event tombol tambah
        btnTambah.addActionListener(e -> tambah());

        // Event tombol ubah
        btnUbah.addActionListener(e -> ubah());

        // Event tombol hapus
        btnHapus.addActionListener(e -> hapus());

        // Event tombol bersihkan
        btnBersihkan.addActionListener(e -> bersihkan());

        // Event pencarian
        btnCari.addActionListener(e -> cari());

        // Tampilkan semua data
        btnSemua.addActionListener(e -> muatData());

        // Memilih baris tabel
        tabel.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() >= 0) {

                int barisView = tabel.getSelectedRow();

                int barisModel = tabel.convertRowIndexToModel(
                    barisView
                );

                Barang b = model.getBarang(barisModel);

                isiForm(b);
            }
        });
    }

    // Mengambil data dari form
    private Barang ambilForm() {

        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = txtKategori.getText().trim();

        int jumlah = Integer.parseInt(
            txtJumlah.getText().trim()
        );

        double harga = Double.parseDouble(
            txtHarga.getText().trim()
        );

        return new Barang(
            kode, nama, kategori, jumlah, harga
        );
    }

    // Menambahkan barang
    private void tambah() {

        try {
            Barang b = ambilForm();

            service.simpan(b);

            JOptionPane.showMessageDialog(
                this, "Barang berhasil ditambahkan!"
            );

            bersihkan();
            muatData();

        } catch (NumberFormatException e) {

            pesan("Jumlah dan harga harus berupa angka!");

        } catch (Exception e) {

            pesan(e.getMessage());
        }
    }

    // Mengubah barang
    private void ubah() {

        try {
            Barang b = ambilForm();

            service.ubah(b);

            JOptionPane.showMessageDialog(
                this, "Barang berhasil diubah!"
            );

            bersihkan();
            muatData();

        } catch (NumberFormatException e) {

            pesan("Jumlah dan harga harus berupa angka!");

        } catch (Exception e) {

            pesan(e.getMessage());
        }
    }

    // Menghapus barang
    private void hapus() {

        try {
            String kode = txtKode.getText().trim();

            if (kode.isEmpty()) {
                pesan("Pilih barang yang akan dihapus!");
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang " + kode + "?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi != JOptionPane.YES_OPTION) {
                return;
            }

            service.hapus(kode);

            JOptionPane.showMessageDialog(
                this, "Barang berhasil dihapus!"
            );

            bersihkan();
            muatData();

        } catch (Exception e) {

            pesan(e.getMessage());
        }
    }

    // Mencari barang
    private void cari() {

        try {
            String keyword = txtCari.getText().trim();

            List<Barang> hasil = service.cari(keyword);

            model.setData(hasil);

            if (hasil.isEmpty()) {
                pesan("Data barang tidak ditemukan!");
            }

        } catch (Exception e) {

            pesan(e.getMessage());
        }
    }

    // Memuat seluruh data
    private void muatData() {

        try {
            model.setData(service.semua());

        } catch (Exception e) {

            pesan(e.getMessage());
        }
    }

    // Mengisi form dari tabel
    private void isiForm(Barang b) {

        txtKode.setText(b.getKode());
        txtNama.setText(b.getNama());
        txtKategori.setText(b.getKategori());
        txtJumlah.setText(String.valueOf(b.getJumlah()));
        txtHarga.setText(String.valueOf(b.getHarga()));

        txtKode.setEditable(false);
    }

    // Membersihkan form
    private void bersihkan() {

        txtKode.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");

        txtKode.setEditable(true);

        tabel.clearSelection();
    }

    private void pesan(String pesan) {

        JOptionPane.showMessageDialog(
            this,
            pesan,
            "Informasi",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}