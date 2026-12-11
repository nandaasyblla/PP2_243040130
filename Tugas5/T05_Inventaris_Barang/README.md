# T05 - Inventaris Barang
## Refaktorisasi Akses Data dengan DAO

### Identitas
- Nama: Ananda Meysa Syabilla
- NIM: 243040130
- Kelas: A

### Deskripsi
Aplikasi Inventaris Barang merupakan aplikasi
Java Swing yang menggunakan konsep Data Access
Object (DAO) untuk memisahkan akses database
dengan antarmuka pengguna.

### Teknologi
- Java JDK
- Visual Studio Code
- Java Swing
- MySQL
- Laragon
- phpMyAdmin
- JDBC MySQL Connector/J

### Database
Nama database: inventaris_barang
Nama tabel: barang

Kolom:
- kode
- nama
- kategori
- jumlah
- harga

### Struktur Program
- Barang.java: Model data barang.
- BarangDAO.java: Interface DAO.
- JdbcBarangDAO.java: Implementasi DAO MySQL.
- MemoryBarangDAO.java: Implementasi DAO ArrayList.
- BarangService.java: Layanan aplikasi.
- BarangTableModel.java: Model tabel.
- Db.java: Pengelola koneksi.
- MainFrame.java: Antarmuka aplikasi.
- Main.java: Program utama.

### Fitur
1. Tambah barang.
2. Ubah barang.
3. Hapus barang.
4. Pencarian berdasarkan kode.
5. Pencarian berdasarkan nama.
6. Menampilkan seluruh barang.
7. Menghitung nilai persediaan.
8. Menggunakan JDBC DAO.
9. Menggunakan Memory DAO.

### Cara Menjalankan
1. Jalankan Laragon.
2. Aktifkan MySQL.
3. Pastikan database inventaris_barang tersedia.
4. Buka project di Visual Studio Code.
5. Pastikan MySQL Connector/J tersedia.
6. Jalankan Main.java.

### Pengujian
- Pengujian CRUD.
- Pengujian pencarian.
- Pengujian kode duplikat.
- Pengujian data tidak ditemukan.
- Pengujian koneksi database.
- Perbandingan JDBC DAO dan Memory DAO.

### Kesimpulan
Aplikasi berhasil menerapkan konsep DAO,
abstraksi, enkapsulasi, dan polimorfisme.
Pemisahan akses database membuat aplikasi
lebih terstruktur dan memungkinkan pergantian
implementasi DAO tanpa mengubah kode GUI.