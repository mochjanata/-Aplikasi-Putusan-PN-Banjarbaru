# Aplikasi Putusan PN Banjarbaru

Aplikasi berbasis Java untuk mengelola, mencari, mengolah, dan menganalisis dataset putusan perkara narkotika pada Pengadilan Negeri Banjarbaru.

Project ini dikembangkan sebagai kelanjutan tugas UTS dan UAS mata kuliah Struktur Data.

## Fitur Aplikasi

### Pengelolaan Data
- Import 50 data putusan dari CSV.
- Menampilkan seluruh data putusan.
- Menambah data putusan.
- Menghapus data putusan.
- Mencari data putusan.
- Filter data putusan.
- Statistik dan agregasi data.
- Mengurutkan putusan berdasarkan vonis.
- Ekspor laporan TXT dan CSV.

### Audit Aktivitas
- Mencatat aktivitas aplikasi menggunakan Stack.
- Melihat riwayat aktivitas.

### Struktur Data Tree
- Generic Singly Linked List.
- Binary Tree.
- Binary Search Tree (BST).
- AVL Tree.
- Pencarian berdasarkan Case ID.
- Traversal preorder, inorder, postorder, dan level-order sesuai implementasi masing-masing struktur.

### Struktur Data Graph
- Undirected Weighted Graph.
- Penyimpanan vertex menggunakan array.
- Penyimpanan hubungan menggunakan Adjacency List.
- Penambahan dan penghapusan vertex.
- Penambahan dan penghapusan edge.
- Pencarian vertex.
- Validasi invariant Graph.

### Algoritma Graph
- Breadth-First Search (BFS).
- Depth-First Search (DFS).
- Disjoint Set.
- Kruskal untuk Minimum Spanning Tree (MST) dan Minimum Spanning Forest (MSF).
- Deteksi siklus.
- Perhitungan bobot hubungan antarputusan.

## Aturan Pembentukan Graph

Setiap putusan direpresentasikan sebagai vertex dengan identitas `caseId`.

Edge dibentuk apabila dua putusan memiliki pasal terbukti yang sama dan nilai rata-rata vonis yang valid.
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

Bobot hubungan dihitung menggunakan:
```bash
java -version
```

`W(A,B) = 1 + |Rata-rata vonis A - Rata-rata vonis B|`

Graph menggunakan hubungan tidak berarah dan berbobot.

Apabila Graph tidak terhubung, algoritma Kruskal menghasilkan Minimum Spanning Forest.
Untuk memeriksa instalasi Maven:

```bash
mvn -version
```
## Teknologi

- Java
- IntelliJ IDEA
- Maven
- Git
- GitHub
- JUnit 5

## Dataset

Dataset terdiri dari 50 data putusan perkara narkotika Pengadilan Negeri Banjarbaru.

File dataset:

`src/main/resources/data/putusan-50.csv`

Dokumentasi sumber dan asal data:

`docs/data-provenance.csv`

`docs/dataset.md`

Identitas terdakwa telah dianonimkan menggunakan kode.

## Hasil Pengujian Graph

Pengujian menggunakan 50 data putusan asli menghasilkan:

| Informasi | Hasil |
|---|---:|
| Jumlah putusan | 50 |
| Jumlah vertex | 50 |
| Jumlah edge | 154 |
| Edge terpilih Kruskal | 33 |
| Edge ditolak | 121 |
| Komponen terhubung | 17 |
| Total bobot MSF | 209 |
| Invariant Graph | true |

### Hasil Traversal

Vertex awal: `PNBJB-001`

BFS dan DFS masing-masing mengunjungi empat vertex:

1. PNBJB-001
2. PNBJB-012
3. PNBJB-021
4. PNBJB-025

### Validasi Minimum Spanning Forest

Jumlah edge terpilih:

`E = V - k = 50 - 17 = 33`

Hasil tersebut sesuai dengan jumlah edge yang dipilih algoritma Kruskal.

## Eksperimen Performa

Pengujian performa dilakukan menggunakan 10, 25, dan 50 data putusan.

| Data | Vertex | Edge | Build (ms) | BFS (ms) | DFS (ms) | Kruskal (ms) |
|---:|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 15 | 0.217410 | 0.003637 | 0.001630 | 0.050083 |
| 25 | 25 | 57 | 0.658553 | 0.017940 | 0.010780 | 0.130373 |
| 50 | 50 | 154 | 2.224270 | 0.021523 | 0.011520 | 0.350107 |

Pengukuran menggunakan 30 pengulangan setelah 5 kali warm-up.

Dokumentasi lengkap tersedia di:

`docs/experiments/graph-performance.md`

## Dokumentasi Teknis

Dokumentasi project tersedia pada folder `docs`:

- `docs/adr/` — Architecture Decision Records.
- `docs/method/graph-algorithms.md` — Penjelasan algoritma Graph.
- `docs/method/graph-architecture.md` — Arsitektur dan alur algoritma.
- `docs/experiments/graph-performance.md` — Hasil eksperimen performa.
- `docs/data-provenance.csv` — Asal data setiap putusan.
- `docs/dataset.md` — Dokumentasi dataset.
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
## Cara Menjalankan

1. Clone repository GitHub.
2. Buka project menggunakan IntelliJ IDEA.
3. Tunggu Maven menyelesaikan proses import dependency.
4. Buka class `Main.java`.
5. Jalankan aplikasi.

Aplikasi akan memuat dataset CSV dan menampilkan menu utama.

### Menu Graph

Pilih nomor 10 pada menu utama untuk membuka fitur Graph.

Pilihan yang tersedia:

1. Tampilkan informasi Graph.
2. Tampilkan hubungan antarvertex.
3. Jalankan BFS.
4. Jalankan DFS.
5. Jalankan Kruskal (MST/MSF).
0. Kembali ke menu utama.

## Pengujian

Pengujian menggunakan JUnit 5.

Komponen Graph yang telah diuji:

- Graph.
- BFS.
- DFS.
- Disjoint Set.
- Kruskal.
- GraphBuilder.
- GraphIntegration.
- GraphMutationIntegration.

Seluruh pengujian yang telah dijalankan pada tahap tersebut berhasil.

## Struktur Project

```text
Pengadilan-Negeri-Banjarbaru/
├── data/
│   └── putusan-50.csv
├── docs/
│   ├── adr/
│   ├── experiments/
│   ├── method/
│   ├── data-provenance.csv
│   └── dataset.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/kelompok/pnbanjarbaru/
│   │   └── resources/
│   │       └── data/
│   │           └── putusan-50.csv
│   └── test/
│       └── java/
├── README.md
├── CONTRIBUTIONS.md
└── AI_USAGE.md
```

## Tujuan Pengembangan

Project ini bertujuan menerapkan konsep struktur data dan algoritma dalam aplikasi pengelolaan data putusan pengadilan, sekaligus mengevaluasi efisiensi pencarian, pengurutan, traversal, dan analisis hubungan antarputusan.