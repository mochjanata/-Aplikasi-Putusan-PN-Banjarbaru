# ADR-0001: Keputusan Arsitektur Graph

## Status

Accepted

## Tanggal

29 Desember 2026

## Konteks

Project Pengadilan Negeri Banjarbaru membutuhkan struktur data Graph untuk merepresentasikan hubungan antara 50 putusan perkara narkotika.

Setiap putusan menjadi vertex, sedangkan hubungan antara dua putusan menjadi edge berbobot.

Implementasi harus mendukung:

- Penambahan dan penghapusan vertex.
- Penambahan dan penghapusan edge.
- Pencarian vertex.
- Traversal menggunakan BFS dan DFS.
- Pencarian Minimum Spanning Tree atau Minimum Spanning Forest.
- Validasi konsistensi struktur Graph.

Implementasi juga harus menggunakan struktur data dan algoritma yang dibuat sendiri, bukan menyerahkan penyimpanan inti kepada koleksi Graph bawaan Java.

## Keputusan 1: Menggunakan Undirected Weighted Graph

Graph dibuat sebagai undirected weighted graph.

Artinya, hubungan antara dua putusan tidak memiliki arah dan setiap hubungan mempunyai bobot.

### Alasan

Hubungan kesamaan pasal terbukti berlaku dua arah. Jika putusan A terhubung dengan putusan B, maka putusan B juga terhubung dengan putusan A.

Bobot digunakan untuk merepresentasikan perbedaan rata-rata vonis antara kedua putusan.

## Keputusan 2: Menggunakan Adjacency List

Penyimpanan hubungan Graph menggunakan adjacency list berbasis linked node.

Vertex disimpan menggunakan array, sedangkan setiap vertex memiliki daftar tetangga.

### Alasan

1. Lebih hemat ruang ketika Graph relatif jarang.
2. Memudahkan proses mendapatkan tetangga vertex.
3. Mendukung BFS dan DFS.
4. Mendukung penambahan dan penghapusan edge.

Alternatif adjacency matrix tidak dipilih karena membutuhkan ruang O(V²), sedangkan adjacency list membutuhkan O(V + E).

## Keputusan 3: Aturan Pembentukan Edge

Edge dibuat apabila dua putusan memenuhi kondisi:

1. Memiliki pasal terbukti yang sama setelah normalisasi teks.
2. Memiliki nilai rata-rata vonis yang valid.

Bobot edge dihitung menggunakan:

W(A,B) = 1 + |Rata-rata vonis A - Rata-rata vonis B|

Nilai bobot yang lebih kecil menunjukkan perbedaan rata-rata vonis yang lebih kecil.

Putusan dengan vonis yang tidak valid atau tidak tersedia tetap menjadi vertex, tetapi tidak digunakan untuk membentuk edge.

## Keputusan 4: Menggunakan Queue untuk BFS

Breadth-First Search menggunakan Queue dengan prinsip FIFO.

### Alasan

Queue memungkinkan vertex yang ditemukan lebih dahulu diproses lebih dahulu sehingga penelusuran dilakukan berdasarkan tingkat kedekatan.

Kompleksitas waktu:

O(V + E)

## Keputusan 5: Menggunakan Stack untuk DFS

Depth-First Search menggunakan Stack dengan prinsip LIFO.

### Alasan

Stack memungkinkan penelusuran dilakukan secara mendalam sebelum kembali ke vertex sebelumnya.

Kompleksitas waktu:

O(V + E)

## Keputusan 6: Menggunakan Disjoint Set untuk Kruskal

Algoritma Kruskal menggunakan Disjoint Set dengan:

- Find untuk mencari perwakilan kelompok.
- Union untuk menggabungkan kelompok.
- Path compression untuk mempercepat pencarian.
- Union by size untuk mengurangi kedalaman struktur.

### Alasan

Disjoint Set membantu menentukan apakah suatu edge akan membentuk siklus.

Edge hanya dipilih apabila kedua vertex berada dalam kelompok yang berbeda.

Kompleksitas waktu keseluruhan Kruskal:

O(E log E)

## Keputusan 7: Menghasilkan Minimum Spanning Forest

Graph dataset dapat memiliki beberapa komponen yang tidak saling terhubung.

Oleh karena itu, algoritma Kruskal harus mendukung Minimum Spanning Forest, bukan hanya Minimum Spanning Tree.

Jumlah edge terpilih mengikuti rumus:

E = V - k

Keterangan:

- V adalah jumlah vertex.
- k adalah jumlah komponen terhubung.

## Keputusan 8: Urutan Tetangga Deterministik

Tetangga vertex disusun berdasarkan urutan `caseId`.

### Alasan

Urutan deterministik membuat hasil traversal lebih mudah diuji, dibandingkan, dan didokumentasikan.

## Konsekuensi

### Keuntungan

- Struktur Graph menggunakan penyimpanan inti buatan sendiri.
- BFS dan DFS dapat dijalankan menggunakan adjacency list.
- Kruskal dapat mendeteksi siklus menggunakan Disjoint Set.
- Graph mendukung beberapa komponen terhubung.
- Hasil traversal lebih konsisten karena urutan tetangga deterministik.

### Keterbatasan

- Pencarian vertex menggunakan pemeriksaan array secara berurutan.
- Kapasitas Graph saat ini dibatasi sesuai implementasi konstruktor, dengan kapasitas default 50.
- Pembangunan Graph membandingkan pasangan putusan sehingga membutuhkan waktu O(V²).

## Hasil Validasi

Pengujian menggunakan dataset asli menghasilkan:

| Informasi | Hasil |
|---|---:|
| Data putusan | 50 |
| Vertex | 50 |
| Edge | 154 |
| Edge terpilih | 33 |
| Edge ditolak | 121 |
| Komponen terhubung | 17 |
| Total bobot | 209 |
| Invariant Graph | true |

Validasi Minimum Spanning Forest:

E = V - k

E = 50 - 17 = 33

Jumlah edge terpilih sesuai dengan hasil perhitungan.

## Kesimpulan

Keputusan arsitektur ini menetapkan penggunaan undirected weighted graph dengan adjacency list, BFS menggunakan Queue, DFS menggunakan Stack, serta Kruskal menggunakan Disjoint Set.

Implementasi telah diuji menggunakan 50 data putusan asli dan menghasilkan Graph yang memenuhi invariant serta Minimum Spanning Forest dengan 17 komponen terhubung.