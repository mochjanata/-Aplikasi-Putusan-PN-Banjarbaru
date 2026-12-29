# Aplikasi Putusan PN Banjarbaru

Aplikasi berbasis Java untuk mengelola, mencari, mengolah, dan menganalisis dataset putusan perkara narkotika pada Pengadilan Negeri Banjarbaru.

Proyek ini dikembangkan sebagai implementasi materi mata kuliah Struktur Data, khususnya penggunaan struktur data linear, tree, graph, serta algoritma pencarian, pengurutan, traversal, dan analisis hubungan antarputusan.

## 1. Identitas Kelompok

**Nama Kelompok:** [Isi Nama Kelompok]

| No. | Nama Anggota | NIM |
|---|---|---|
| 1 | MOCH. JANATA DJAVA NUR SAPUTRA | 202510370110044 |
| 2 | M. Rasyiduta Prasetya | 202510370110042 |

## 2. Fitur Aplikasi

### 2.1 Pengelolaan Data

- Import 50 data putusan dari CSV.
- Menampilkan seluruh data putusan.
- Menambahkan data putusan.
- Menghapus data putusan.
- Mencari data putusan.
- Filter data putusan.
- Menampilkan statistik dan agregasi data.
- Mengurutkan putusan berdasarkan lama vonis.
- Mengekspor laporan ke format TXT dan CSV.

### 2.2 Audit Aktivitas

- Mencatat aktivitas aplikasi menggunakan struktur Stack.
- Menampilkan riwayat aktivitas.
- Mengakses aktivitas terbaru berdasarkan prinsip LIFO (Last In, First Out).

### 2.3 Struktur Data Tree

- Generic Singly Linked List.
- Binary Tree.
- Binary Search Tree (BST).
- AVL Tree.
- Pencarian berdasarkan Case ID.
- Traversal preorder, inorder, postorder, dan level-order sesuai implementasi masing-masing struktur.

### 2.4 Struktur Data Graph

- Undirected Weighted Graph.
- Penyimpanan vertex menggunakan array.
- Penyimpanan hubungan menggunakan Adjacency List.
- Penambahan dan penghapusan vertex.
- Penambahan dan penghapusan edge.
- Pencarian vertex.
- Validasi invariant Graph.

### 2.5 Algoritma Graph

- Breadth-First Search (BFS).
- Depth-First Search (DFS).
- Disjoint Set.
- Algoritma Kruskal untuk Minimum Spanning Tree (MST) dan Minimum Spanning Forest (MSF).
- Deteksi siklus melalui Disjoint Set.
- Perhitungan bobot hubungan antarputusan.

## 3. Struktur Data dan Algoritma

Proyek ini menerapkan beberapa struktur data untuk mendukung pengelolaan dataset.

| Struktur Data | Penggunaan |
|---|---|
| Generic Singly Linked List | Menyimpan dan mengelola kumpulan data putusan |
| Generic Stack | Menyimpan riwayat aktivitas |
| Binary Tree | Menyimpan data dalam struktur pohon |
| Binary Search Tree | Mendukung pencarian berdasarkan Case ID |
| AVL Tree | Mendukung pencarian dengan pohon seimbang |
| Graph | Merepresentasikan hubungan antarputusan |
| Disjoint Set | Mengelola komponen terhubung dan mendeteksi siklus |

Algoritma yang digunakan meliputi Linear Search, Selection Sort, BFS, DFS, dan Kruskal.

## 4. Aturan Pembentukan Graph

Setiap data putusan direpresentasikan sebagai vertex dengan identitas `caseId`.

Edge dibentuk apabila dua putusan memiliki pasal terbukti yang sama dan nilai rata-rata vonis yang valid.

Bobot hubungan dihitung menggunakan rumus:

```text
W(A,B) = 1 + |Rata-rata vonis A - Rata-rata vonis B|
```

Graph yang digunakan merupakan graph tidak berarah dan berbobot (*Undirected Weighted Graph*).

Apabila Graph tidak terhubung, algoritma Kruskal menghasilkan Minimum Spanning Forest (MSF), bukan satu Minimum Spanning Tree (MST).

## 5. Teknologi yang Digunakan

- **Bahasa Pemrograman:** Java
- **Build Management:** Apache Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git
- **Repository:** GitHub
- **Format Dataset:** CSV
- **Unit Testing:** JUnit 5

## 6. Struktur Direktori Proyek

```text
Pengadilan-Negeri-Banjarbaru/
├── data/
│   └── putusan-50.csv
│
├── docs/
│   ├── adr/
│   ├── experiments/
│   ├── method/
│   ├── trace/
│   ├── data-provenance.csv
│   └── dataset.md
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
├── pom.xml
├── README.md
├── AI_USAGE.md
├── CONTRIBUTIONS.md
├── laporan-putusan.csv
└── laporan-putusan.txt
```

## 7. Dataset

Dataset yang digunakan terdiri dari 50 data putusan perkara narkotika Pengadilan Negeri Banjarbaru.

Nama file:

```text
putusan-50.csv
```

Lokasi dataset:

- `data/putusan-50.csv`
- `src/main/resources/data/putusan-50.csv`

Data mencakup informasi perkara, tanggal putusan, jenis narkotika, berat barang bukti, pasal, tuntutan, vonis, denda, dan informasi pendukung lainnya.

Identitas terdakwa disamarkan menggunakan kode untuk menjaga privasi.

Dokumentasi dataset dan sumber data tersedia pada:

- `docs/dataset.md`
- `docs/data-provenance.csv`

## 8. Persyaratan Sistem

Sebelum menjalankan aplikasi, pastikan perangkat telah memiliki:

- Java Development Kit (JDK) sesuai versi yang dikonfigurasi pada `pom.xml`.
- Apache Maven.
- IntelliJ IDEA atau IDE Java lainnya.
- Git (opsional, untuk pengelolaan repository).

Untuk memeriksa instalasi Java:

```bash
java -version
```

Untuk memeriksa instalasi Maven:

```bash
mvn -version
```

## 9. Cara Menjalankan Aplikasi

### 9.1 Menggunakan IntelliJ IDEA

1. Buka IntelliJ IDEA.
2. Pilih **Open Project**.
3. Pilih folder proyek Aplikasi Putusan PN Banjarbaru.
4. Tunggu proses pemuatan dependensi Maven selesai.
5. Buka file `Main.java`.
6. Jalankan method `main()` dengan menekan tombol **Run**.

Aplikasi akan memuat dataset CSV dan menampilkan menu utama.

### 9.2 Menggunakan Maven

Buka terminal pada direktori utama proyek yang berisi `pom.xml`.

Untuk membersihkan dan mengompilasi proyek:

```bash
mvn clean compile
```

Untuk menjalankan pengujian:

```bash
mvn test
```

Untuk membuat paket proyek:

```bash
mvn clean package
```

Jika plugin Maven Exec telah dikonfigurasi pada `pom.xml`, aplikasi dapat dijalankan menggunakan:

```bash
mvn exec:java -Dexec.mainClass="com.kelompok.pnbanjarbaru.Main"
```

## 10. Menu Utama Aplikasi

Menu utama aplikasi menyediakan fitur-fitur berikut:

| Nomor | Fitur |
|---|---|
| 1 | Menampilkan seluruh data putusan |
| 2 | Menambahkan data putusan |
| 3 | Menghapus data putusan |
| 4 | Mencari data putusan |
| 5 | Memfilter data putusan |
| 6 | Menampilkan statistik |
| 7 | Mengurutkan data putusan |
| 8 | Melihat audit aktivitas |
| 9 | Mengekspor laporan |
| 10 | Membuka menu Graph |
| 0 | Keluar dari aplikasi |

### 10.1 Menu Graph

Pilih nomor **10** pada menu utama untuk membuka fitur Graph.

Pilihan yang tersedia:

| Nomor | Fitur |
|---|---|
| 1 | Tampilkan informasi Graph |
| 2 | Tampilkan hubungan antarvertex |
| 3 | Jalankan BFS |
| 4 | Jalankan DFS |
| 5 | Jalankan Kruskal (MST/MSF) |
| 0 | Kembali ke menu utama |

## 11. Hasil Pengujian Graph

Pengujian menggunakan 50 data putusan menghasilkan:

| Informasi | Hasil |
|---|---:|
| Jumlah putusan | 50 |
| Jumlah vertex | 50 |
| Jumlah edge | 154 |
| Edge terpilih Kruskal | 33 |
| Edge ditolak | 121 |
| Komponen terhubung | 17 |
| Total bobot MSF | 209.0 |
| Invariant Graph | true |

### 11.1 Hasil Traversal

Vertex awal: `PNBJB-001`

BFS dan DFS masing-masing mengunjungi empat vertex:

1. PNBJB-001
2. PNBJB-012
3. PNBJB-021
4. PNBJB-025

### 11.2 Validasi Minimum Spanning Forest

Jumlah edge terpilih memenuhi rumus:

```text
E = V - k
E = 50 - 17
E = 33
```

Keterangan:

- `V` = jumlah vertex.
- `k` = jumlah komponen terhubung.
- `E` = jumlah edge pada Minimum Spanning Forest.

Hasil tersebut sesuai dengan jumlah edge yang dipilih algoritma Kruskal.

## 12. Eksperimen Performa

Pengujian performa dilakukan menggunakan 10, 25, dan 50 data putusan.

| Data | Vertex | Edge | Build (ms) | BFS (ms) | DFS (ms) | Kruskal (ms) |
|---:|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 15 | 0.217410 | 0.003637 | 0.001630 | 0.050083 |
| 25 | 25 | 57 | 0.658553 | 0.017940 | 0.010780 | 0.130373 |
| 50 | 50 | 154 | 2.224270 | 0.021523 | 0.011520 | 0.350107 |

Dokumentasi lengkap eksperimen tersedia pada:

`docs/experiments/graph-performance.md`

## 13. Pengujian Unit

Pengujian menggunakan JUnit 5.

Komponen Graph yang telah diuji meliputi:

- Graph.
- BFS.
- DFS.
- Disjoint Set.
- Kruskal.
- GraphBuilder.
- GraphIntegration.
- GraphMutationIntegration.

Pengujian unit juga mencakup struktur data lain yang tersedia pada proyek.

Untuk menjalankan seluruh pengujian:

```bash
mvn test
```

## 14. Dokumentasi Teknis

Dokumentasi pendukung proyek tersedia pada direktori `docs/`:

- `docs/adr/` — Architecture Decision Records.
- `docs/method/graph-algorithms.md` — Penjelasan algoritma Graph.
- `docs/method/graph-architecture.md` — Arsitektur dan alur algoritma Graph.
- `docs/experiments/graph-performance.md` — Hasil eksperimen performa.
- `docs/trace/` — Dokumentasi simulasi langkah algoritma.
- `docs/data-provenance.csv` — Asal data setiap putusan.
- `docs/dataset.md` — Dokumentasi dataset.

Dokumentasi penggunaan AI dan kontribusi anggota kelompok tersedia pada:

- `AI_USAGE.md`
- `CONTRIBUTIONS.md`

## 15. Repository GitHub

Repository proyek:

https://github.com/mochjanata/-Aplikasi-Putusan-PN-Banjarbaru

## 16. Kontribusi dan Version Control

Proyek dikelola menggunakan Git dan GitHub.

Untuk mengambil perubahan terbaru dari branch pengerjaan:

```bash
git pull origin uas
```

Untuk memeriksa perubahan:

```bash
git status
```

Untuk menambahkan perubahan:

```bash
git add .
```

Untuk membuat commit:

```bash
git commit -m "Memperbarui dokumentasi proyek"
```

Untuk mengirim perubahan ke GitHub:

```bash
git push origin uas
```

## 17. Tujuan Pengembangan

Proyek Aplikasi Putusan PN Banjarbaru bertujuan menerapkan konsep struktur data dan algoritma dalam pengelolaan data putusan pengadilan.

Melalui penggunaan Generic Singly Linked List, Stack, Binary Tree, Binary Search Tree, AVL Tree, dan Graph, aplikasi ini menyediakan fitur pengelolaan, pencarian, pengurutan, statistik, audit aktivitas, serta analisis hubungan antarputusan.

Proyek ini juga menjadi sarana penerapan dan evaluasi algoritma pencarian, pengurutan, traversal, dan Minimum Spanning Forest dalam pengolahan dataset.