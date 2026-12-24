# TP14 — Character Manager Sprint #6
## Form Input, Validasi & Analisis MVC

**Nama:** M Aldafa Saf Ramadhan  
**NIM:** 253303621214  
**Kelas:** Pagi A

---

## A. Deskripsi Proyek

Pada TP14, aplikasi Character Manager dikembangkan dengan menambahkan form input karakter, validasi data, serta penerapan prinsip Model-View-Controller (MVC).

Pengembangan ini berfokus pada validasi nama karakter, pemilihan role, pengaturan level, pencegahan nama duplikat, dan pembatasan level khusus untuk karakter MAGE.

## B. Implementasi Fitur

Fitur yang diterapkan pada Sprint 6:

1. **CharacterFormPanel** — Panel form untuk memasukkan data karakter.
2. **JTextField** — Digunakan untuk memasukkan nama karakter.
3. **JComboBox** — Digunakan untuk memilih role karakter berdasarkan enum `CharacterType`.
4. **JSpinner** — Digunakan untuk mengatur level karakter dari 1 sampai 99.
5. **Validasi Nama** — Memeriksa nama kosong, panjang maksimal 20 karakter, format nama, dan nama duplikat.
6. **Inline Validation** — Menampilkan pesan kesalahan langsung pada form dan memberikan border merah pada input nama.
7. **CharacterManager.isNameTaken()** — Memeriksa apakah nama karakter sudah digunakan.
8. **Model Validation** — Constructor `Character` memvalidasi nama, role, dan level sesuai aturan bisnis.
9. **Dynamic Refresh** — `MainWindow` memperbarui daftar karakter setelah menerima pemberitahuan bahwa karakter berhasil ditambahkan.

## C. Mini-Challenge

Mini-Challenge yang diterapkan:

1. Karakter MAGE memiliki batas level maksimal 60.
2. Nama karakter dibatasi maksimal 20 karakter.
3. Nama karakter tidak boleh mengandung angka atau format yang tidak sesuai.

Validasi batas level MAGE ditempatkan pada Model agar aturan bisnis tetap berlaku meskipun objek karakter dibuat dari bagian aplikasi yang berbeda.

## D. Hasil Pengujian

Pengujian dilakukan untuk memastikan validasi input dan aturan bisnis berjalan sesuai ketentuan.

| No. | Skenario Pengujian | Hasil yang Diharapkan | Hasil Nyata | Catatan dan Tindakan Perbaikan |
|---|---|---|---|---|
| 1 | Nama kosong | Ditolak | Isi sesuai pengujian | Jika diterima, perbaiki validasi nama kosong pada View dan Model. |
| 2 | Nama hanya berisi spasi | Ditolak | Isi sesuai pengujian | Jika diterima, tambahkan pemeriksaan `trim()` dan `isBlank()`. |
| 3 | Nama lebih dari 20 karakter | Ditolak | Isi sesuai pengujian | Jika diterima, periksa validasi panjang nama maksimal 20 karakter. |
| 4 | Nama mengandung angka | Ditolak | Isi sesuai pengujian | Jika diterima, periksa pola regex pada validasi nama di View. |
| 5 | Nama duplikat | Ditolak | Isi sesuai pengujian | Jika diterima, periksa pemanggilan `manager.isNameTaken()`. |
| 6 | MAGE dengan level 61 | Ditolak | Isi sesuai pengujian | Jika diterima, periksa aturan maksimal level MAGE pada Model. |
| 7 | WARRIOR dengan level 1 | Berhasil | Isi sesuai pengujian | Jika ditolak, periksa pengaturan level dan proses penambahan karakter. |
| 8 | Karakter valid dengan level 10 | Berhasil | Isi sesuai pengujian | Jika ditolak, periksa data input, role, level, dan proses penyimpanan. |

**Catatan:** Kolom hasil nyata harus diisi berdasarkan pengujian aplikasi yang benar-benar dilakukan. Apabila hasil nyata berbeda dari hasil yang diharapkan, tuliskan penyebab dan tindakan perbaikannya setelah melakukan pemeriksaan.

## E. Screenshot Pengujian

Screenshot berikut merupakan dokumentasi pengujian fitur validasi dan penambahan karakter.

### 1. Validasi Nama Kosong

Menunjukkan pesan kesalahan ketika pengguna mencoba menambahkan karakter tanpa mengisi nama.

![alt text](Screenshot/tp14-error-nama-kosong.png)

### 2. Validasi Nama Duplikat

Menunjukkan pesan kesalahan ketika pengguna memasukkan nama karakter yang sudah terdaftar.

![alt text](Screenshot/tp14-error-nama-duplikat.png)

### 3. Penambahan Karakter Berhasil

Menunjukkan proses penambahan karakter dengan data valid dan kartu karakter baru yang muncul pada daftar.

![alt text](Screenshot/tp14-success-tambah-character.png)

## F. Kompromi Sementara dalam Penerapan MVC

Pada Sprint 6, `ActionListener` masih digunakan secara minimal dengan memanggil metode `addCharacter()` langsung dari View ketika tombol ditekan. Selain itu, `CharacterFormPanel` masih memanggil `manager.addCharacter()` secara langsung untuk menyimpan karakter. Cara ini mempermudah implementasi fitur pada tahap awal, tetapi membuat View masih memiliki tanggung jawab terhadap alur proses penambahan data. Pada pengembangan berikutnya, pola MVC dapat disempurnakan dengan menambahkan Controller sebagai penghubung antara View dan Model sehingga View hanya menangani tampilan dan interaksi pengguna.

## G. Dokumentasi Analisis TP14

Dokumen analisis TP14 membahas proses validasi input, pemisahan tanggung jawab View dan Model, penerapan aturan bisnis, penggunaan komponen Swing, serta kompromi sementara dalam penerapan MVC.

**Google Docs — Bagian D:**

https://docs.google.com/document/d/1rrlDJ42pH64tp_PcD0J7LMoqMbq9U-9unxxM-fniDII/edit?usp=sharing

## H. Kesimpulan

Melalui TP14, aplikasi Character Manager berhasil dikembangkan dengan form input dan validasi data. Validasi dilakukan pada View dan Model sesuai tanggung jawab masing-masing. Aplikasi juga menerapkan aturan tambahan berupa batas level MAGE maksimal 60, pembatasan panjang nama karakter, validasi format nama, dan pencegahan nama duplikat.

Dengan penerapan tersebut, aplikasi menjadi lebih terstruktur dan memiliki perlindungan terhadap data yang tidak sesuai aturan.