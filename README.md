# CHARACTER MANAGER – TP10

## Sprint #4 – Theming, Component Properties, dan Analisis MVC

### A. Identitas Mahasiswa

- **Nama:** M Aldafa Saf Ramadhan
- **NIM:** 253303621214
- **Mata Kuliah:** Java Visual
- **Dosen Pengampu:** Dr. Evta Indra
- **Universitas:** Universitas Prima Indonesia (UNPRI)

### B. Deskripsi Tugas

TP10 merupakan pengembangan aplikasi Character Manager pada Sprint #4. Pada tahap ini, aplikasi dikembangkan dengan menerapkan pengaturan tema menggunakan class `AppTheme`, pengaturan warna dan font, border komponen, serta properti tambahan pada komponen Java Swing.

Pengembangan ini bertujuan menghasilkan tampilan aplikasi yang lebih konsisten, terstruktur, dan informatif dengan tetap mempertahankan konsep Object-Oriented Programming (OOP) dan Model-View-Controller (MVC).

### C. Implementasi TP10

Berikut implementasi yang diterapkan dalam aplikasi Character Manager:

1. **AppTheme**

   Membuat class `AppTheme` pada package View sebagai pusat pengaturan tema aplikasi.

2. **Pengaturan Warna**

   Menyediakan beberapa pilihan warna untuk membedakan tampilan kartu karakter berdasarkan jenis karakter atau role.

3. **Pengaturan Font**

   Menggunakan beberapa jenis dan ukuran font agar tampilan judul, nama karakter, serta informasi karakter lebih mudah dibaca.

4. **Border Komponen**

   Mengatur border pada komponen agar tampilan kartu karakter lebih rapi dan konsisten.

5. **Role-Based Color**

   Menggunakan method `colorFor()` untuk menentukan warna kartu berdasarkan role karakter.

6. **High-Level Character**

   Memberikan penanda khusus berupa tulisan tebal berwarna emas kepada karakter dengan level minimal 5.

7. **Component Properties**

   Menggunakan `setToolTipText()` pada komponen kartu dan label untuk memberikan informasi tambahan ketika kursor diarahkan ke komponen.

8. **Dynamic Character Data**

   Menampilkan data karakter secara dinamis menggunakan perulangan sehingga daftar karakter dapat ditampilkan berdasarkan data yang tersedia.

9. **Pengaturan Komponen**

   Menggunakan pengaturan ukuran dan tampilan komponen agar antarmuka aplikasi lebih teratur.

### D. Screenshot Hasil Implementasi

#### 1. Tampilan Sebelum Implementasi TP10

Tampilan aplikasi sebelum penerapan perubahan tema dan properti komponen pada Sprint #4.

![Screenshot Sebelum TP10](<Screenshot/output_tp10_sebelum.png - Salin.png>)

#### 2. Tampilan Setelah Implementasi TP10

Tampilan aplikasi setelah penerapan AppTheme, pengaturan warna, font, border, dan properti tambahan komponen.

![Screenshot Sesudah TP10](Screenshot/output_tp10_sesudah.png.png)

### E. Analisis Penerapan MVC

Penerapan konsep Model-View-Controller (MVC) pada aplikasi Character Manager dilakukan dengan memisahkan tanggung jawab setiap bagian aplikasi.

**1. Model**

Model bertanggung jawab mengelola data karakter, termasuk nama, jenis karakter, dan level.

**2. View**

View bertanggung jawab menampilkan antarmuka aplikasi menggunakan Java Swing. Pengaturan tampilan dilakukan melalui class `AppTheme` agar warna, font, dan border dapat dikelola secara terpusat.

**3. Controller**

Controller mengatur alur interaksi antara pengguna, tampilan, dan pengelolaan data karakter.

Dengan pemisahan tersebut, pengembangan aplikasi menjadi lebih terstruktur dan memudahkan pemeliharaan kode.

### F. Kesimpulan

Berdasarkan pengerjaan TP10, aplikasi Character Manager telah menerapkan pengaturan tema melalui class `AppTheme`, penggunaan warna berdasarkan role karakter, pengaturan font dan border, serta properti tambahan pada komponen Swing.

Implementasi tersebut membuat tampilan aplikasi lebih konsisten dan informatif. Selain itu, pemisahan Model, View, dan Controller membantu menjaga struktur program agar lebih mudah dikembangkan.

### G. Dokumentasi Analisis TP10

Dokumen analisis TP10 berisi pembahasan mengenai JavaBeans, properti komponen Swing, pengaturan ukuran komponen, dan penerapan konsep MVC.

**Link Google Docs / Dokumen Analisis TP10:**

[Klik di sini untuk membuka Dokumentasi Analisis TP10](https://1drv.ms/w/c/2131cfafda44bcb4/IQBe7LYcm5ZcQadYf8-xkqaSAQ88HBPRUobSkjbLD-A8A2w?e=vOPHmE)

### H. Teknologi yang Digunakan

- Java
- Java Swing
- JavaBeans Properties
- Object-Oriented Programming (OOP)
- Model-View-Controller (MVC)
- Visual Studio Code
