# Eksperimen Performa Graph

## 1. Tujuan

Eksperimen ini bertujuan mengukur performa implementasi Graph pada aplikasi Pengadilan Negeri Banjarbaru menggunakan dataset asli `putusan-50.csv`.

Pengujian dilakukan pada tiga ukuran dataset, yaitu 10, 25, dan 50 putusan.

## 2. Metode Pengujian

- Bahasa pemrograman: Java
- IDE: IntelliJ IDEA
- Dataset: `putusan-50.csv`
- Jumlah pengulangan: 30 kali
- Warm-up: 5 kali
- Satuan waktu: milidetik (ms)
- Pengukuran menggunakan `System.nanoTime()`.

## 3. Hasil Pengujian

| Data | Vertex | Edge | Build (ms) | BFS (ms) | DFS (ms) | Kruskal (ms) |
|---:|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 15 | 0.217410 | 0.003637 | 0.001630 | 0.050083 |
| 25 | 25 | 57 | 0.658553 | 0.017940 | 0.010780 | 0.130373 |
| 50 | 50 | 154 | 2.224270 | 0.021523 | 0.011520 | 0.350107 |

## 4. Analisis

### Pembangunan Graph
Waktu pembangunan Graph meningkat seiring bertambahnya jumlah putusan karena proses pemeriksaan pasangan putusan untuk menentukan hubungan edge.

### BFS
BFS menelusuri vertex dan edge yang dapat dijangkau dari vertex awal. Waktu pengujian meningkat seiring bertambahnya ukuran dataset.

### DFS
DFS menelusuri Graph secara mendalam menggunakan Stack. Waktu pengujian juga meningkat seiring bertambahnya ukuran dataset.

### Kruskal
Kruskal melakukan pengurutan edge dan menggunakan Disjoint Set untuk menghindari pembentukan siklus.

## 5. Kompleksitas Algoritma

| Algoritma | Kompleksitas waktu |
|---|---|
| GraphBuilder | O(V²) |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Kruskal | O(E log E) |

V adalah jumlah vertex dan E adalah jumlah edge.

## 6. Kesimpulan

Seluruh algoritma berhasil diuji pada dataset 10, 25, dan 50 putusan. Hasil pengukuran menunjukkan peningkatan waktu eksekusi ketika ukuran dataset bertambah.

Implementasi Graph berhasil digunakan untuk merepresentasikan hubungan antarputusan serta menjalankan BFS, DFS, dan Kruskal.