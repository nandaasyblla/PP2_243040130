# Tugas 04 - Koneksi Basis Data melalui JDBC

## Identitas
Nama       : Ananda Meysa Syabilla
NIM        : 243040130
Mata Kuliah: Praktikum Pemrograman II

## Deskripsi
Aplikasi Inventaris Barang merupakan pengembangan
dari Tugas 03 dengan menambahkan koneksi basis data
MySQL menggunakan Java Database Connectivity (JDBC).

Aplikasi memiliki fitur:
1. Menampilkan data barang.
2. Menambahkan data barang.
3. Mengubah data barang.
4. Menghapus data barang.
5. Mencari barang berdasarkan kode atau nama.
6. Menyimpan data secara permanen menggunakan MySQL.

## Teknologi yang Digunakan
- **Bahasa Pemrograman:** Java
- **GUI:** Java Swing
- **IDE:** Visual Studio Code
- **Database Management System:** MySQL
- **Local Server Environment:** Laragon
- **Database Management Tool:** phpMyAdmin
- **Database Connectivity:** JDBC (Java Database Connectivity)
- **JDBC Driver:** MySQL Connector/J
- **Java Development Kit:** JDK

## Struktur Project
T04_Inventaris_Barang/
├── bin/
├── lib/
│   └── mysql-connector-j.jar
├── src/
│   └── p03/
│       ├── Main.java
│       ├── Barang.java
│       ├── BarangTableModel.java
│       ├── Db.java
│       └── BarangDAO.java
├── launch.json
└── README.md

## Database
Nama database: inventaris_barang
Nama tabel   : barang

Kolom:
- kode (VARCHAR 20) PRIMARY KEY
- nama (VARCHAR 100)
- kategori (VARCHAR 50)
- jumlah (INT)
- harga (DECIMAL 15,2)

## Konfigurasi Database
Aplikasi ini menggunakan MySQL sebagai sistem
manajemen basis data dengan bantuan Laragon
sebagai local server dan phpMyAdmin untuk
mengelola database.

### Langkah Konfigurasi
1. Jalankan Laragon.
2. Aktifkan layanan MySQL.
3. Buka phpMyAdmin melalui browser.
4. Buat database bernama inventaris_barang.
5. Import atau jalankan file database.sql.
6. Pastikan tabel barang berhasil dibuat.

### Koneksi JDBC
URL      : jdbc:mysql://localhost:3306/inventaris_barang
Username : root
Password : 


## Catatan Perubahan dari Tugas 03
1. Menambahkan koneksi database menggunakan JDBC.
2. Menambahkan kelas Db.java.
3. Menambahkan kelas BarangDAO.java.
4. Mengubah penyimpanan data dari memori menjadi MySQL.
5. Menambahkan operasi CRUD berbasis database.
6. Menambahkan pencarian menggunakan PreparedStatement.
7. Memperbarui JTable berdasarkan data database.

## Pengujian
Pengujian meliputi:
- Tambah, ubah, hapus, dan tampil data.
- Pencarian berdasarkan kode dan nama.
- Pengujian kode duplikat.
- Pengujian nama dengan apostrof.
- Pengujian persistensi.
- Pengujian kegagalan koneksi.