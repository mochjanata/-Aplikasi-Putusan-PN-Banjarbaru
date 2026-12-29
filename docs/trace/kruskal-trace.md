# Trace Kruskal - Minimum Spanning Forest

## 1. Tujuan

Menjelaskan pemilihan edge menggunakan algoritma Kruskal dan Disjoint Set.

## 2. Graph Fixture

Gunakan enam vertex:

F-01, F-02, F-03, F-04, F-05, F-06.

Edge dan bobot fixture:

| Edge | Bobot |
|---|---:|
| F-01 -- F-02 | 2 |
| F-02 -- F-03 | 3 |
| F-01 -- F-03 | 4 |
| F-03 -- F-04 | 5 |
| F-04 -- F-05 | 6 |
| F-03 -- F-05 | 7 |

Bobot hanya merupakan nilai simulasi untuk menguji algoritma, bukan hasil perhitungan dataset sebenarnya.

## 3. Proses Kruskal

Edge diurutkan berdasarkan bobot terkecil.

| Urutan | Edge | Bobot | Keputusan | Alasan |
|---|---|---:|---|---|
| 1 | F-01 -- F-02 | 2 | Diterima | Menghubungkan dua komponen |
| 2 | F-02 -- F-03 | 3 | Diterima | Tidak membentuk siklus |
| 3 | F-01 -- F-03 | 4 | Ditolak | Membentuk siklus |
| 4 | F-03 -- F-04 | 5 | Diterima | Menghubungkan komponen baru |
| 5 | F-04 -- F-05 | 6 | Diterima | Tidak membentuk siklus |
| 6 | F-03 -- F-05 | 7 | Ditolak | Membentuk siklus |

## 4. Hasil

Edge terpilih:

- F-01 -- F-02
- F-02 -- F-03
- F-03 -- F-04
- F-04 -- F-05

Total bobot:

`2 + 3 + 5 + 6 = 16`

F-06 merupakan vertex terisolasi.

## 5. Validasi

Jumlah vertex: 6

Jumlah komponen: 2

Jumlah edge terpilih:

`n - k = 6 - 2 = 4`

Graph hasil tidak memiliki siklus dan setiap vertex dalam komponen yang terhubung tercakup.

## 6. Kesimpulan

Kruskal memilih edge berdasarkan bobot terkecil dan menggunakan Disjoint Set untuk mendeteksi apakah penambahan edge akan membentuk siklus. Karena graph tidak terhubung, hasilnya merupakan Minimum Spanning Forest (MSF), bukan satu MST yang mencakup seluruh vertex.