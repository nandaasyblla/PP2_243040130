package p12;

public class Main {

    public static void main(String[] args) {

        BarangDAO dao = new BarangDAO();

        String kodeUji = "BRG999";

        try {

            // 1. Tambah barang
            dao.tambah(
                    kodeUji,
                    "Barang Uji",
                    "Alat Tulis",
                    4,
                    5000
            );

            System.out.println("Barang berhasil ditambahkan!");

            // 2. Tampilkan seluruh barang
            System.out.println("\n=== DATA BARANG ===");

            for (Barang b : dao.semua()) {
                System.out.println(b);
            }

            // 3. Ubah barang menjadi jumlah 9
            dao.ubah(
                    kodeUji,
                    "Barang Uji",
                    "Alat Tulis",
                    9,
                    5000
            );

            System.out.println("\nJumlah berhasil diubah menjadi 9");

            // 4. Simulasi rollback
            dao.simulasiRollback(kodeUji);

            // 5. Periksa jumlah setelah rollback
            System.out.println("\n=== SETELAH ROLLBACK ===");

            for (Barang b : dao.semua()) {
                if (b.getKode().equals(kodeUji)) {
                    System.out.println(b);
                }
            }

            // 6. Hapus barang uji
            dao.hapus(kodeUji);

            System.out.println("\nBarang uji berhasil dihapus!");

            // 7. Uji hapus kedua kali
            try {
                dao.hapus(kodeUji);
            } catch (Exception e) {
                System.out.println(
                        "Pengujian berhasil: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
            e.printStackTrace();
        }
    }
}