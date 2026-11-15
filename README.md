# Aplikasi Putusan PN Banjarbaru

Aplikasi berbasis Java untuk mengelola, mencari, mengurutkan, dan menganalisis data putusan perkara narkotika pada Pengadilan Negeri Banjarbaru. Aplikasi ini dikembangkan sebagai implementasi materi Struktur Data menggunakan Generic Singly Linked List dan Generic Stack.

---

## 1. Identitas Kelompok

**Nama Kelompok:** [Isi Nama Kelompok]

| No. | Nama Anggota | NIM |
|---|---|---|
| 1 | MOCH. JANATA DJAVA NUR SAPUTRA | 202510370110044 |
| 2 | M. RASYIDUTA PRASETYA | 202510370110042 |

---

## 2. Fitur Aplikasi

Aplikasi memiliki fitur-fitur berikut:

1. **Import Data CSV** – Memuat 50 data putusan dari file CSV.
2. **Menampilkan Data** – Menampilkan seluruh data putusan yang telah dimuat.
3. **Tambah Data** – Menambahkan data putusan baru.
4. **Hapus Data** – Menghapus data putusan berdasarkan identitas perkara.
5. **Pencarian Data** – Mencari data putusan berdasarkan kriteria tertentu.
6. **Filter Data** – Menyaring data putusan berdasarkan kriteria yang tersedia.
7. **Statistik dan Agregasi** – Menampilkan ringkasan dan perhitungan statistik data putusan.
8. **Pengurutan Data** – Mengurutkan data berdasarkan lama vonis.
9. **Audit Aktivitas** – Menyimpan riwayat aktivitas menggunakan struktur Stack.
10. **Ekspor Laporan TXT dan CSV** – Mengekspor hasil pengelolaan data ke dalam format TXT dan CSV.

---

## 3. Struktur Data yang Digunakan

Proyek ini menggunakan dua struktur data utama:

### 3.1 Generic Singly Linked List

Generic Singly Linked List digunakan untuk menyimpan dan mengelola kumpulan objek putusan secara dinamis.

Alasan pemilihan:
- Memungkinkan penambahan data secara dinamis.
- Mendukung penghapusan elemen.
- Memudahkan proses penelusuran data.
- Dapat digunakan untuk menyimpan objek dengan tipe data generik.

### 3.2 Generic Stack

Generic Stack digunakan untuk menyimpan riwayat aktivitas pengguna.

Struktur ini menggunakan prinsip **LIFO (Last In, First Out)**, yaitu data yang terakhir dimasukkan akan menjadi data pertama yang dikeluarkan.

Alasan pemilihan:
- Cocok untuk menyimpan riwayat aktivitas.
- Memudahkan akses aktivitas terbaru.
- Mendukung operasi push dan pop.

---

## 4. Teknologi yang Digunakan

- **Bahasa Pemrograman:** Java
- **Build Management:** Apache Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git
- **Repository:** GitHub
- **Format Dataset:** CSV
- **Unit Testing:** JUnit (jika sudah dikonfigurasi pada pom.xml)

---

## 5. Struktur Direktori Proyek

```text
Pengadilan-Negeri-Banjarbaru/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/kelompok/pnbanjarbaru/
│   │   │       ├── Main.java
│   │   │       ├── model/
│   │   │       ├── service/
│   │   │       └── structure/
│   │   │
│   │   └── resources/
│   │       └── data/
│   │           └── putusan-50.csv
│   │
│   └── test/
│       └── java/
│           └── com/kelompok/pnbanjarbaru/
│
├── data/
│   └── putusan-50.csv
│
├── docs/
│   ├── adr/
│   ├── data-provenance.csv
│   └── dataset.md
│
├── pom.xml
├── README.md
├── AI_USAGE.md
└── CONTRIBUTIONS.md
```

---

## 6. Dataset

Dataset yang digunakan berisi 50 data putusan perkara narkotika dari Pengadilan Negeri Banjarbaru.

Dataset disimpan dalam format CSV dengan nama:

`putusan-50.csv`

Lokasi dataset:
- `data/putusan-50.csv`
- `src/main/resources/data/putusan-50.csv`

Data yang digunakan mencakup informasi perkara, tanggal putusan, jenis narkotika, berat barang bukti, pasal, tuntutan, vonis, denda, serta informasi pendukung lainnya.

Identitas terdakwa disamarkan menggunakan kode untuk menjaga privasi.

---

## 7. Persyaratan Sistem

Sebelum menjalankan aplikasi, pastikan perangkat telah memiliki:

- Java Development Kit (JDK) sesuai versi yang dikonfigurasi pada `pom.xml`.
- Apache Maven.
- IntelliJ IDEA atau IDE Java lainnya.
- Git (opsional, untuk mengelola repository).

Untuk memeriksa instalasi Java:

```bash
java -version
```

Untuk memeriksa instalasi Maven:

```bash
mvn -version
```

---

## 8. Cara Build Proyek

Buka terminal pada direktori utama proyek yang berisi `pom.xml`.

Jalankan perintah berikut:

```bash
mvn clean compile
```

Perintah tersebut digunakan untuk membersihkan hasil build sebelumnya dan mengompilasi seluruh source code utama.

Untuk membuat paket proyek:

```bash
mvn clean package
```

---

## 9. Cara Test

Untuk menjalankan seluruh unit test yang tersedia, gunakan perintah:

```bash
mvn test
```

Maven akan menjalankan unit test yang berada pada direktori:

`src/test/java`

Pastikan konfigurasi JUnit dan dependensi pengujian sudah tersedia di `pom.xml`.

---

## 10. Cara Menjalankan Aplikasi

### Menggunakan IntelliJ IDEA

1. Buka IntelliJ IDEA.
2. Pilih Open Project.
3. Pilih folder proyek Aplikasi Putusan PN Banjarbaru.
4. Tunggu proses pemuatan dependensi Maven selesai.
5. Buka file `Main.java`.
6. Jalankan method `main()` dengan menekan tombol Run.

### Menggunakan Maven

Jika plugin Maven Exec sudah dikonfigurasi pada `pom.xml`, aplikasi dapat dijalankan menggunakan:

```bash
mvn exec:java -Dexec.mainClass="com.kelompok.pnbanjarbaru.Main"
```

---

## 11. Contoh Perintah Git

Mengambil perubahan terbaru dari repository:

```bash
git pull origin main
```

Memeriksa perubahan:

```bash
git status
```

Menambahkan perubahan:

```bash
git add .
```

Membuat commit:

```bash
git commit -m "Memperbarui proyek"
```

Mengirim perubahan ke GitHub:

```bash
git push origin main
```

---

## 12. Ekspor Laporan

Aplikasi menyediakan fitur ekspor laporan dalam dua format:

- **TXT:** Digunakan untuk menyimpan laporan dalam bentuk teks.
- **CSV:** Digunakan untuk menyimpan laporan dalam format tabel yang dapat dibuka menggunakan aplikasi spreadsheet.

Lokasi penyimpanan file ekspor mengikuti direktori kerja dan nama file yang ditentukan saat proses ekspor.

---

## 13. Repository GitHub

Repository proyek:

https://github.com/mochjanata/-Aplikasi-Putusan-PN-Banjarbaru

---

## 14. Dokumentasi Tambahan

Dokumentasi pendukung proyek tersedia pada direktori `docs/`, meliputi:

- Dokumentasi dataset.
- Data provenance.
- Architecture Decision Records (ADR).

Dokumentasi penggunaan AI dan kontribusi anggota kelompok tersedia pada:

- `AI_USAGE.md`
- `CONTRIBUTIONS.md`

---

## 15. Penutup

Aplikasi Putusan PN Banjarbaru dikembangkan untuk menerapkan konsep struktur data dan algoritma dalam pengelolaan data putusan pengadilan. Melalui penggunaan Generic Singly Linked List dan Generic Stack, aplikasi ini menyediakan fitur pengelolaan, pencarian, pengurutan, statistik, audit aktivitas, serta ekspor laporan data putusan.