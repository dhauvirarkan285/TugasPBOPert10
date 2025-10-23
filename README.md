# Laporan Tugas Kuliah Pemrograman Berorientasi Objek Pertemuan Kesepuluh

## Informasi Umum
**Dosen Pembimbing:** Bayu Adhi Nugroho, Ph.D  
**Disusun Oleh:** Muhamad Dhauvir Arkan (09020624044)  
**Program Studi:** Sistem Informasi  
**Fakultas:** Sains dan Teknologi  
**Universitas:** Universitas Islam Negeri Sunan Ampel, Surabaya  
**Tahun:** 2025  

## Deskripsi
Praktikum ini berfokus pada pembuatan **aplikasi pengelolaan data armada di UPT Depo Gerbong Rewulu (RWL)** menggunakan **Java** dengan konsep **Pemrograman Berorientasi Objek (PBO)** dan basis data **PostgreSQL**. Tujuan utama adalah pembuatan laporan mutasi armada dengan **JasperReports** dan desain visual menggunakan **iReport Designer**.

Sebelumnya, data armada hanya tersimpan dalam tabel database dan ditampilkan secara mentah. Praktikum ini menambahkan **laporan resmi** yang rapi, informatif, dan siap cetak untuk keperluan administrasi dan pelaporan internal.

## Fitur Utama
- Menampilkan informasi armada seperti:
  - Nomor Armada
  - Jenis Gerbong
  - Kapasitas Muat
  - Tanggal MD
  - P24 Akhir
  - P24 Lanjut
- Header laporan mencakup **logo instansi** dan informasi **PT Kereta Api Indonesia (DAOP VI Yogyakarta)**.
- Bagian **tanda tangan pejabat** dan **tanggal cetak laporan**.
- Mendukung **parameter dinamis** seperti `$P{TANGGAL_CETAK}`.
- Fitur unggah file CSV untuk memasukkan data mentah.

## Dasar Teori
- **Pemrograman Berorientasi Objek (PBO):** Menggunakan enkapsulasi, inheritance, polimorfisme, dan abstraksi untuk membangun aplikasi modular.
- **PostgreSQL:** Digunakan untuk menyimpan dan mengelola data armada melalui JDBC.
- **JasperReports:** Library Java untuk membuat laporan dengan format PDF, HTML, XLS, CSV.
- **iReport Designer:** Plugin visual untuk merancang laporan JasperReports tanpa menulis XML secara manual.
- **Parameterisasi Laporan:** Memungkinkan nilai dinamis pada laporan tanpa mengubah desain dasar.

## Langkah Pelaksanaan Praktikum
1. Membuat data mentah di Microsoft Excel dan menyimpannya sebagai file `.csv`.
   <img width="702" height="131" alt="Screenshot 2025-10-24 022623" src="https://github.com/user-attachments/assets/25f3f7e1-f212-4bb5-becd-69eda4c0c253" />
   Tampilan Excel sebelum disave dalam bentuk .csv
   <img width="941" height="590" alt="Screenshot 2025-10-24 022742" src="https://github.com/user-attachments/assets/82840f13-8033-44cc-a7b1-965765f00213" />
   Saat save, diusahakan typenya CSV Comma delimited
2. Membuka GUI (`GUIMainClass`) berbasis JFrame.
<img width="992" height="547" alt="Screenshot 2025-10-24 025432" src="https://github.com/user-attachments/assets/c219a4bd-f2ab-4ae0-a661-ff916e255fd5" />
3. Mengunggah file CSV melalui tombol **Unggah** pada GUI.
<img width="768" height="632" alt="Screenshot 2025-10-24 030111" src="https://github.com/user-attachments/assets/43b6e004-6d24-4aed-b00e-a248bbf6029b" />
<img width="988" height="547" alt="Screenshot 2025-10-24 062644" src="https://github.com/user-attachments/assets/03dd6293-eb81-45f3-91ff-3e552b6c099e" />
4. Data CSV diolah dan ditampilkan dalam laporan menggunakan JasperReports.
5. Laporan dapat dicetak atau disimpan sesuai kebutuhan.

## Kesimpulan
Praktikum ini berhasil menunjukkan:
1. Pembuatan aplikasi modular berbasis **PBO** dan pengelolaan basis data **PostgreSQL**.
2. Perancangan laporan resmi menggunakan **JasperReports** dan **iReport Designer**.
3. Pemanfaatan **parameter dinamis** dan elemen laporan seperti band, field, dan static text.
4. Penggunaan file **CSV** untuk input data mentah.
5. Penanganan kendala umum dalam desain laporan, seperti path image yang salah.

Secara keseluruhan, praktikum ini meningkatkan keterampilan teknis dalam pembuatan laporan dan memperkuat pemahaman integrasi antara **Java, basis data, dan alat desain laporan visual**, mendukung kemampuan mahasiswa dalam menyajikan informasi secara profesional.

## Struktur Folder
