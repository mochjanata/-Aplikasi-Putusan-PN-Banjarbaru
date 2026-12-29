# Eksperimen Performa Graph

## 1. Tujuan

Eksperimen ini bertujuan mengukur performa implementasi Graph pada aplikasi Pengadilan Negeri Banjarbaru menggunakan dataset asli `putusan-50.csv`.

Pengujian dilakukan untuk mengetahui perubahan waktu eksekusi ketika jumlah data bertambah. Algoritma yang diuji meliputi pembangunan Graph, Breadth-First Search (BFS), Depth-First Search (DFS), dan Kruskal.

Pengujian menggunakan tiga ukuran dataset, yaitu 10, 25, dan 50 putusan.

## 2. Metode Pengujian

### 2.1 Lingkungan Pengujian

Pengujian dilakukan dengan lingkungan berikut:

| Komponen | Keterangan |
|---|---|
| Bahasa pemrograman | Java |
| IDE | IntelliJ IDEA |
| Dataset | `putusan-50.csv` |
| Jumlah data | 10, 25, dan 50 putusan |
| Warm-up | 5 kali |
| Jumlah pengulangan | 30 kali |
| Satuan waktu | Milidetik (ms) |
| Metode pengukuran | `System.nanoTime()` |

### 2.2 Tahapan Pengujian

Pengujian dilakukan melalui tahapan berikut:

1. Menyiapkan dataset asli `putusan-50.csv`.
2. Mengambil data sebanyak 10, 25, dan 50 putusan.
3. Melakukan warm-up sebanyak lima kali sebelum pengukuran.
4. Mengukur waktu pembangunan Graph.
5. Mengukur waktu traversal menggunakan BFS.
6. Mengukur waktu traversal menggunakan DFS.
7. Mengukur waktu pencarian Minimum Spanning Forest menggunakan Kruskal.
8. Mengulangi pengukuran sebanyak 30 kali untuk setiap ukuran dataset.
9. Mencatat hasil pengukuran dalam satuan milidetik.

Pengukuran waktu dilakukan menggunakan selisih nilai `System.nanoTime()` sebelum dan sesudah proses algoritma dijalankan.

Konversi nanodetik ke milidetik:

```text
Waktu (ms) = (waktu selesai - waktu mulai) / 1.000.000
```

## 3. Hasil Pengujian

Hasil pengukuran pada tiga ukuran dataset ditampilkan dalam tabel berikut.

| Data | Vertex | Edge | Build (ms) | BFS (ms) | DFS (ms) | Kruskal (ms) |
|---:|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 15 | 0.217410 | 0.003637 | 0.001630 | 0.050083 |
| 25 | 25 | 57 | 0.658553 | 0.017940 | 0.010780 | 0.130373 |
| 50 | 50 | 154 | 2.224270 | 0.021523 | 0.011520 | 0.350107 |

### 3.1 Pengamatan Hasil

Berdasarkan tabel pengujian:

- Jumlah vertex bertambah dari 10 menjadi 50.
- Jumlah edge bertambah dari 15 menjadi 154.
- Waktu pembangunan Graph meningkat seiring bertambahnya ukuran dataset.
- Waktu BFS dan DFS juga menunjukkan perubahan ketika jumlah data bertambah.
- Waktu Kruskal meningkat seiring bertambahnya jumlah edge yang harus diurutkan dan diperiksa.

## 4. Analisis Hasil Pengujian

### 4.1 Pembangunan Graph

Waktu pembangunan Graph meningkat seiring bertambahnya jumlah putusan.

Hal tersebut disebabkan proses GraphBuilder melakukan pemeriksaan pasangan putusan untuk menentukan apakah dua vertex memiliki hubungan berdasarkan aturan yang telah ditentukan.

Semakin banyak putusan yang diproses, semakin banyak pasangan yang perlu diperiksa.

### 4.2 Breadth-First Search (BFS)

BFS menggunakan Queue untuk mengunjungi vertex berdasarkan tingkat kedekatan dari vertex awal.

Waktu pengujian meningkat ketika ukuran dataset bertambah. Hal ini dipengaruhi oleh jumlah vertex dan edge yang perlu diperiksa selama proses traversal.

BFS memiliki kompleksitas waktu O(V + E).

### 4.3 Depth-First Search (DFS)

DFS menggunakan Stack untuk melakukan penelusuran secara mendalam sebelum kembali menjelajahi jalur lainnya.

Waktu pengujian menunjukkan perubahan seiring bertambahnya ukuran dataset. Proses DFS memerlukan pemeriksaan vertex dan edge yang dapat dijangkau dari vertex awal.

DFS memiliki kompleksitas waktu O(V + E).

### 4.4 Kruskal

Kruskal digunakan untuk mencari Minimum Spanning Tree atau Minimum Spanning Forest.

Prosesnya meliputi pengumpulan edge, pengurutan berdasarkan bobot, dan pemeriksaan siklus menggunakan Disjoint Set.

Waktu pengujian meningkat ketika jumlah edge bertambah karena proses pengurutan dan pemeriksaan edge membutuhkan pekerjaan tambahan.

Implementasi proyek menggunakan insertion sort untuk pengurutan edge.

## 5. Kompleksitas Algoritma

Kompleksitas waktu setiap algoritma berdasarkan implementasi proyek adalah:

| Algoritma | Kompleksitas Waktu |
|---|---|
| GraphBuilder | O(V²) |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Kruskal | O(E² + E α(V)) |

Keterangan:

- V adalah jumlah vertex.
- E adalah jumlah edge.
- α(V) adalah inverse Ackermann function pada operasi Disjoint Set.

### 5.1 Penjelasan Kompleksitas

**GraphBuilder – O(V²)**

Pembangunan Graph memeriksa pasangan putusan untuk menentukan hubungan antarvertex. Jumlah pemeriksaan pasangan bertambah secara kuadratik terhadap jumlah vertex.

**BFS – O(V + E)**

BFS memproses vertex dan memeriksa edge yang berhubungan dengan vertex yang dikunjungi.

**DFS – O(V + E)**

DFS memeriksa vertex dan edge yang dapat dijangkau menggunakan Stack.

**Kruskal – O(E² + E α(V))**

Kruskal menggunakan insertion sort dengan kompleksitas O(E²) untuk mengurutkan edge. Setelah itu, Disjoint Set digunakan untuk memeriksa dan menggabungkan komponen.

Dengan demikian, kompleksitas keseluruhan didominasi oleh proses pengurutan edge, yaitu O(E²).

## 6. Kesimpulan

Berdasarkan eksperimen yang dilakukan, seluruh algoritma berhasil diuji menggunakan dataset dengan 10, 25, dan 50 putusan.

Hasil pengukuran menunjukkan bahwa waktu eksekusi berubah seiring bertambahnya jumlah vertex dan edge.

GraphBuilder membutuhkan waktu untuk memeriksa pasangan putusan, BFS dan DFS melakukan penelusuran terhadap vertex yang dapat dijangkau, sedangkan Kruskal melakukan pengurutan edge dan pemeriksaan siklus menggunakan Disjoint Set.

Eksperimen ini menunjukkan bahwa implementasi Graph dapat digunakan untuk merepresentasikan hubungan antarputusan serta menjalankan algoritma BFS, DFS, dan Kruskal pada dataset aplikasi Pengadilan Negeri Banjarbaru.