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

Bobot hubungan dihitung menggunakan:

`W(A,B) = 1 + |Rata-rata vonis A - Rata-rata vonis B|`

Graph menggunakan hubungan tidak berarah dan berbobot.

Apabila Graph tidak terhubung, algoritma Kruskal menghasilkan Minimum Spanning Forest.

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