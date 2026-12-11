package p05;

import p05.gui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {

    // Ubah menjadi false untuk mencoba Memory DAO
    private static final boolean GUNAKAN_JDBC = true;

    public static void main(String[] args) {

        BarangDAO dao;

        if (GUNAKAN_JDBC) {

            dao = new JdbcBarangDAO();

            System.out.println("Menggunakan JDBC DAO");

        } else {

            MemoryBarangDAO memory = new MemoryBarangDAO();

            // Data awal agar pengujian Memory menyerupai database
            memory.simpan(new Barang(
                "BRG001", "Buku", "Alat Tulis", 10, 5000
            ));

            memory.simpan(new Barang(
                "BRG002", "Pensil", "Alat Tulis", 20, 2000
            ));

            memory.simpan(new Barang(
                "BRG003", "Penghapus", "Alat Tulis", 18, 1500
            ));

            memory.simpan(new Barang(
                "BRG004", "Buku Anak's", "Alat Tulis", 22, 5000
            ));

            dao = memory;

            System.out.println("Menggunakan Memory DAO");
        }

        // Constructor injection
        BarangService service = new BarangService(dao);

        // Menjalankan GUI
        SwingUtilities.invokeLater(() -> {

            MainFrame frame = new MainFrame(service);

            frame.setVisible(true);
        });
    }
}