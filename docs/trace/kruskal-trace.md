# Trace Kruskal - Minimum Spanning Forest

## 1. Tujuan

Dokumen ini menjelaskan proses pemilihan edge menggunakan algoritma Kruskal dengan bantuan struktur data Disjoint Set.

Algoritma Kruskal digunakan untuk mencari Minimum Spanning Tree (MST) pada Graph terhubung atau Minimum Spanning Forest (MSF) pada Graph yang tidak terhubung.

Proses dilakukan dengan mengurutkan seluruh edge berdasarkan bobot terkecil, kemudian memilih edge yang tidak membentuk siklus.

## 2. Graph Fixture

Simulasi menggunakan enam vertex:

F-01, F-02, F-03, F-04, F-05, dan F-06.

### 2.1 Daftar Edge dan Bobot

| Edge | Bobot |
|---|---:|
| F-01 -- F-02 | 2 |
| F-02 -- F-03 | 3 |
| F-01 -- F-03 | 4 |
| F-03 -- F-04 | 5 |
| F-04 -- F-05 | 6 |
| F-03 -- F-05 | 7 |

Bobot merupakan nilai simulasi untuk menguji algoritma, bukan hasil perhitungan dataset sebenarnya.

### 2.2 Ilustrasi Graph

```text
             F-01
            /    \
          2        4
          /          \
        F-02 ---3--- F-03
                       |
                       5
                       |
                     F-04
                    /    \
                   6      7
                  /        \
                F-05------F-03

        F-06 (terisolasi)
```

## 3. Prinsip Kerja Algoritma Kruskal

Algoritma Kruskal bekerja melalui beberapa tahapan:

1. Mengumpulkan seluruh edge pada Graph.
2. Mengurutkan edge berdasarkan bobot terkecil.
3. Memeriksa hubungan kedua vertex menggunakan Disjoint Set.
4. Memilih edge apabila kedua vertex berada dalam komponen berbeda.
5. Menolak edge apabila kedua vertex sudah berada dalam komponen yang sama karena akan membentuk siklus.
6. Mengulangi proses sampai seluruh edge selesai diperiksa.

Disjoint Set menggunakan operasi utama:

- `find`: mencari representasi atau root dari suatu komponen.
- `union`: menggabungkan dua komponen yang berbeda.
- Path compression: memperpendek jalur pencarian root.
- Union by size: menggabungkan komponen yang lebih kecil ke komponen yang lebih besar.

## 4. Pengurutan Edge

Sebelum proses pemilihan, seluruh edge diurutkan berdasarkan bobot dari yang terkecil.

| Urutan | Edge | Bobot |
|---|---|---:|
| 1 | F-01 -- F-02 | 2 |
| 2 | F-02 -- F-03 | 3 |
| 3 | F-01 -- F-03 | 4 |
| 4 | F-03 -- F-04 | 5 |
| 5 | F-04 -- F-05 | 6 |
| 6 | F-03 -- F-05 | 7 |

Pada implementasi proyek, pengurutan menggunakan insertion sort dengan pembanding bobot dan ID endpoint sebagai penentu urutan apabila bobot sama.

## 5. Proses Pemilihan Edge

Kondisi awal Disjoint Set:

```text
{F-01} {F-02} {F-03} {F-04} {F-05} {F-06}
```

Setiap vertex awalnya merupakan komponen tersendiri.

### 5.1 Tabel Proses Kruskal

| Urutan | Edge | Bobot | Keputusan | Alasan |
|---|---|---:|---|---|
| 1 | F-01 -- F-02 | 2 | Diterima | Menggabungkan dua komponen berbeda |
| 2 | F-02 -- F-03 | 3 | Diterima | Menggabungkan dua komponen berbeda |
| 3 | F-01 -- F-03 | 4 | Ditolak | Kedua vertex sudah dalam komponen yang sama |
| 4 | F-03 -- F-04 | 5 | Diterima | Menggabungkan komponen berbeda |
| 5 | F-04 -- F-05 | 6 | Diterima | Menggabungkan komponen berbeda |
| 6 | F-03 -- F-05 | 7 | Ditolak | Kedua vertex sudah dalam komponen yang sama |

### 5.2 Perubahan Komponen Disjoint Set

**Kondisi awal**

```text
{F-01} {F-02} {F-03} {F-04} {F-05} {F-06}
```

Jumlah komponen: 6.

**Langkah 1: F-01 -- F-02, bobot 2**

Edge diterima karena kedua vertex berada dalam komponen berbeda.

```text
{F-01, F-02} {F-03} {F-04} {F-05} {F-06}
```

Jumlah komponen: 5.

**Langkah 2: F-02 -- F-03, bobot 3**

Edge diterima karena F-02 dan F-03 berada dalam komponen berbeda.

```text
{F-01, F-02, F-03} {F-04} {F-05} {F-06}
```

Jumlah komponen: 4.

**Langkah 3: F-01 -- F-03, bobot 4**

Edge ditolak karena F-01 dan F-03 sudah berada dalam komponen yang sama. Jika diterima, edge akan membentuk siklus.

```text
{F-01, F-02, F-03} {F-04} {F-05} {F-06}
```

Jumlah komponen: 4.

**Langkah 4: F-03 -- F-04, bobot 5**

Edge diterima karena kedua vertex berada dalam komponen berbeda.

```text
{F-01, F-02, F-03, F-04} {F-05} {F-06}
```

Jumlah komponen: 3.

**Langkah 5: F-04 -- F-05, bobot 6**

Edge diterima karena F-04 dan F-05 berada dalam komponen berbeda.

```text
{F-01, F-02, F-03, F-04, F-05} {F-06}
```

Jumlah komponen: 2.

**Langkah 6: F-03 -- F-05, bobot 7**

Edge ditolak karena F-03 dan F-05 sudah berada dalam komponen yang sama. Penambahan edge akan membentuk siklus.

```text
{F-01, F-02, F-03, F-04, F-05} {F-06}
```

Jumlah komponen tetap: 2.

## 6. Hasil Minimum Spanning Forest

### 6.1 Edge Terpilih

Edge yang berhasil dipilih:

1. F-01 -- F-02
2. F-02 -- F-03
3. F-03 -- F-04
4. F-04 -- F-05

### 6.2 Edge Ditolak

Edge yang tidak dipilih:

1. F-01 -- F-03
2. F-03 -- F-05

Kedua edge ditolak karena akan membentuk siklus.

### 6.3 Perhitungan Total Bobot

Total bobot dihitung dengan menjumlahkan bobot seluruh edge terpilih.

```text
Total Bobot = 2 + 3 + 5 + 6

Total Bobot = 16
```

Dengan demikian, total bobot Minimum Spanning Forest adalah **16**.

### 6.4 Ilustrasi Hasil

```text
F-01 ---2--- F-02 ---3--- F-03 ---5--- F-04 ---6--- F-05

F-06 (terisolasi)
```

## 7. Validasi Hasil

Hasil algoritma diperiksa berdasarkan jumlah vertex, komponen, dan edge terpilih.

| Keterangan | Hasil |
|---|---:|
| Jumlah vertex (n) | 6 |
| Jumlah edge awal | 6 |
| Jumlah edge terpilih | 4 |
| Jumlah edge ditolak | 2 |
| Jumlah komponen (k) | 2 |
| Total bobot | 16 |

### 7.1 Validasi Rumus

Untuk Graph dengan n vertex dan k komponen terhubung, jumlah edge dalam Minimum Spanning Forest adalah:

```text
Jumlah edge = n - k
```

Perhitungan:

```text
Jumlah edge = 6 - 2
Jumlah edge = 4
```

Hasil tersebut sesuai dengan empat edge yang dipilih oleh algoritma Kruskal.

### 7.2 Pemeriksaan Invariant

Hasil memenuhi ketentuan berikut:

- Tidak terdapat siklus pada edge terpilih.
- Setiap vertex termasuk dalam salah satu komponen.
- Komponen pertama mencakup F-01 sampai F-05.
- Komponen kedua hanya mencakup F-06.
- Jumlah edge terpilih sesuai dengan rumus n - k.
- Total bobot edge terpilih adalah 16.

## 8. Kompleksitas Algoritma

Implementasi Kruskal pada proyek menggunakan insertion sort untuk mengurutkan edge dan Disjoint Set untuk mendeteksi siklus.

Kompleksitas:

- Pengurutan edge dengan insertion sort: O(E²).
- Operasi Disjoint Set: O(E α(V)) secara keseluruhan untuk pemeriksaan dan penggabungan edge.
- Kompleksitas keseluruhan: O(E² + E α(V)), atau didominasi O(E²).

Keterangan:

- V adalah jumlah vertex.
- E adalah jumlah edge.
- α(V) adalah inverse Ackermann function yang bertumbuh sangat lambat.

## 9. Kesimpulan

Berdasarkan simulasi, algoritma Kruskal berhasil menghasilkan Minimum Spanning Forest dengan total bobot 16.

Dari enam edge yang tersedia, empat edge diterima dan dua edge ditolak karena akan membentuk siklus.

Graph memiliki enam vertex dan dua komponen terhubung, sehingga jumlah edge terpilih sesuai dengan rumus n - k, yaitu empat edge.

Disjoint Set membantu mendeteksi hubungan antarvertex dan mencegah terbentuknya siklus selama proses pemilihan edge.

Karena Graph tidak terhubung, hasil yang diperoleh merupakan Minimum Spanning Forest (MSF), bukan satu Minimum Spanning Tree (MST) yang mencakup seluruh vertex dalam satu komponen.