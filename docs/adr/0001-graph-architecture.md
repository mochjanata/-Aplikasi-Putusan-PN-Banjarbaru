# ADR-0001: Keputusan Arsitektur Graph

## Status

Accepted

## Tanggal

29 Desember 2026

## Konteks

Project Pengadilan Negeri Banjarbaru membutuhkan struktur data Graph untuk merepresentasikan hubungan antara 50 putusan perkara narkotika.

Setiap putusan direpresentasikan sebagai vertex, sedangkan hubungan antara dua putusan direpresentasikan sebagai edge berbobot.

Implementasi Graph harus mendukung:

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

Alternatif adjacency matrix tidak dipilih karena membutuhkan ruang O(V²), sedangkan adjacency list membutuhkan ruang O(V + E).

## Keputusan 3: Aturan Pembentukan Edge

Edge dibuat apabila dua putusan memenuhi kondisi:

1. Memiliki pasal terbukti yang sama setelah normalisasi teks.
2. Memiliki nilai rata-rata vonis yang valid.

Bobot edge dihitung menggunakan rumus:

```text
W(A,B) = 1 + |Rata-rata vonis A - Rata-rata vonis B|
```

Nilai bobot yang lebih kecil menunjukkan perbedaan rata-rata vonis yang lebih kecil.

Putusan dengan vonis yang tidak valid atau tidak tersedia tetap menjadi vertex, tetapi tidak digunakan untuk membentuk edge.

## Keputusan 4: Menggunakan Queue untuk BFS

Breadth-First Search menggunakan Queue dengan prinsip FIFO (First In First Out).

### Alasan

Queue memungkinkan vertex yang ditemukan lebih dahulu diproses lebih dahulu sehingga penelusuran dilakukan berdasarkan tingkat kedekatan.

Vertex ditandai sebagai visited ketika dimasukkan ke Queue untuk mencegah penambahan vertex yang sama secara berulang.

Kompleksitas waktu:

```text
O(V + E)
```

## Keputusan 5: Menggunakan Stack untuk DFS

Depth-First Search menggunakan Stack dengan prinsip LIFO (Last In First Out).

### Alasan

Stack memungkinkan penelusuran dilakukan secara mendalam sebelum kembali ke vertex sebelumnya.

Implementasi menandai vertex sebagai visited ketika dimasukkan ke Stack agar vertex tidak dimasukkan berulang kali.

Kompleksitas waktu:

```text
O(V + E)
```

## Keputusan 6: Menggunakan Disjoint Set untuk Kruskal

Algoritma Kruskal menggunakan Disjoint Set dengan operasi:

- Find untuk mencari perwakilan kelompok.
- Union untuk menggabungkan kelompok.
- Path compression untuk mempercepat pencarian.
- Union by size untuk mengurangi kedalaman struktur.

### Alasan

Disjoint Set membantu menentukan apakah suatu edge akan membentuk siklus.

Edge hanya dipilih apabila kedua vertex berada dalam kelompok yang berbeda.

Implementasi Kruskal menggunakan insertion sort untuk mengurutkan edge berdasarkan bobot dan ID endpoint sebagai penentu urutan ketika bobot sama.

Kompleksitas keseluruhan:

```text
O(E² + E α(V))
```

Kompleksitas pengurutan didominasi oleh insertion sort, yaitu O(E²).

## Keputusan 7: Menghasilkan Minimum Spanning Forest

Graph dataset dapat memiliki beberapa komponen yang tidak saling terhubung.

Oleh karena itu, algoritma Kruskal harus mendukung Minimum Spanning Forest, bukan hanya Minimum Spanning Tree.

Jumlah edge terpilih mengikuti rumus:

```text
Jumlah edge terpilih = V - k
```

Keterangan:

- V adalah jumlah vertex.
- k adalah jumlah komponen terhubung.

## Keputusan 8: Urutan Tetangga Deterministik

Tetangga vertex disusun berdasarkan urutan `caseId`.

### Alasan

Urutan deterministik membuat hasil traversal lebih mudah diuji, dibandingkan, dan didokumentasikan.

Urutan ini juga membantu menghasilkan hasil BFS dan DFS yang konsisten selama struktur Graph dan titik awal traversal sama.

## Konsekuensi

### Keuntungan

- Struktur Graph menggunakan penyimpanan inti buatan sendiri.
- BFS dan DFS dapat dijalankan menggunakan adjacency list.
- Kruskal dapat mendeteksi siklus menggunakan Disjoint Set.
- Graph mendukung beberapa komponen terhubung.
- Hasil traversal lebih konsisten karena urutan tetangga deterministik.
- Invariant dapat digunakan untuk memeriksa konsistensi struktur Graph.

### Keterbatasan

- Pencarian vertex menggunakan pemeriksaan array secara berurutan.
- Kapasitas Graph saat ini dibatasi sesuai implementasi konstruktor, dengan kapasitas default 50.
- Pembangunan Graph membandingkan pasangan putusan sehingga membutuhkan waktu O(V²).
- Pengurutan edge pada Kruskal menggunakan insertion sort dengan kompleksitas O(E²).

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
| Total bobot | 209.0 |
| Invariant Graph | true |

### Validasi Minimum Spanning Forest

Rumus:

```text
Jumlah edge terpilih = V - k
```

Perhitungan:

```text
Jumlah edge terpilih = 50 - 17
Jumlah edge terpilih = 33
```

Jumlah edge terpilih sesuai dengan hasil perhitungan.

Pemeriksaan jumlah edge:

```text
Edge terpilih + Edge ditolak = Total edge

33 + 121 = 154
```

Dengan demikian, seluruh edge telah diklasifikasikan sebagai edge terpilih atau edge ditolak.

## Kesimpulan

Keputusan arsitektur ini menetapkan penggunaan undirected weighted graph dengan adjacency list, BFS menggunakan Queue, DFS menggunakan Stack, serta Kruskal menggunakan Disjoint Set.

Implementasi telah diuji menggunakan 50 data putusan asli dan menghasilkan Graph dengan 50 vertex serta 154 edge.

Hasil Kruskal menghasilkan Minimum Spanning Forest dengan 17 komponen terhubung, 33 edge terpilih, dan total bobot 209.0.

Hasil tersebut memenuhi ketentuan jumlah edge Minimum Spanning Forest dan invariant Graph.