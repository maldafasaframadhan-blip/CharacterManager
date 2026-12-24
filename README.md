# Character Manager – TP8

**Sprint #3 – MainWindow, Data Dinamis, dan Analisis MVC**

**Nama:** M Aldafa Saf Ramadhan  
**NIM:** 253303621214  
**Mata Kuliah:** Java Visual  
**Dosen:** Dr. Evta Indra  
**Universitas:** Universitas Prima Indonesia (UNPRI)

---

## 1. Deskripsi

TP8 merupakan pengembangan aplikasi Character Manager dari aplikasi berbasis console menjadi Graphical User Interface (GUI) menggunakan Java Swing.

Aplikasi memungkinkan pengguna melihat daftar karakter, menambahkan karakter melalui form, serta melihat jumlah karakter dan rata-rata level secara dinamis.

## 2. Implementasi

Implementasi yang dilakukan meliputi:

1. Membuat class `MainWindow` pada package `view`.
2. Menggunakan `JFrame` sebagai dasar jendela aplikasi.
3. Menampilkan data karakter secara dinamis menggunakan perulangan.
4. Menggunakan `SwingUtilities.invokeLater()` untuk menjalankan GUI.
5. Menyediakan form penambahan karakter.
6. Menampilkan total karakter.
7. Menampilkan rata-rata level secara dinamis.
8. Memperbarui tampilan setelah karakter berhasil ditambahkan.

## 3. Struktur dan Penerapan MVC

### 3.1 Model

Model terdiri dari:

- `Character.java`
- `CharacterType.java`
- `CharacterManager.java`

Model bertanggung jawab menyimpan dan mengelola data karakter, tipe karakter, penambahan karakter, pencarian, serta pengelolaan statistik.

### 3.2 View

View diimplementasikan melalui:

`src/com/unpri/charactermanager/view/MainWindow.java`

Class `MainWindow` menggunakan Java Swing untuk menampilkan jendela aplikasi, form input karakter, daftar karakter, total karakter, dan rata-rata level.

### 3.3 Alur Program

Program dimulai dari `Main.java`. Kelas ini membuat objek `CharacterManager`, memasukkan lima karakter awal, kemudian mengirimkan objek manager ke `MainWindow`.

Setelah aplikasi berjalan, `MainWindow` mengambil data dari `CharacterManager` dan menampilkannya menggunakan perulangan.

Ketika pengguna menambahkan karakter melalui form, aplikasi melakukan validasi data. Jika data valid, objek `Character` dibuat dan ditambahkan melalui `CharacterManager`.

Setelah karakter berhasil ditambahkan, metode `refreshCharacters()` dipanggil untuk memperbarui daftar karakter, jumlah karakter, dan rata-rata level secara otomatis.

Pada implementasi ini, penanganan interaksi pengguna dilakukan melalui event handler di `MainWindow`, sedangkan pengelolaan data tetap dilakukan oleh Model.

## 4. Screenshot Pengujian

### 4.1 Tampilan Awal

![alt text](Screenshot/output_tp8_sebelum.png.png)

### 4.2 Tampilan Setelah Penambahan Karakter

![alt text](Screenshot/output_tp8_sesudah.png.png)

## 5. Laporan Google Docs

https://docs.google.com/document/d/1bdu5RAcyXAxEfzQ5LGQ98l7vPmnc2filePrlTQoK8mQ/edit?usp=sharing

---

## Teknologi

- Java
- Java Swing
- JFrame
- Object-Oriented Programming (OOP)
- Model-View-Controller (MVC)
- Visual Studio Code

---

**Universitas Prima Indonesia (UNPRI)**
