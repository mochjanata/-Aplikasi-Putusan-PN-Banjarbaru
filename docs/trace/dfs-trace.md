# Trace Depth-First Search (DFS)

## 1. Tujuan

Dokumentasi ini menjelaskan proses traversal menggunakan algoritma Depth-First Search (DFS) pada struktur Graph.

DFS digunakan untuk menelusuri vertex dengan mendalami satu jalur terlebih dahulu sebelum kembali dan memeriksa jalur lainnya.

Implementasi DFS menggunakan:

- Stack sebagai struktur penyimpanan sementara.
- Visited untuk menandai vertex yang sudah ditemukan.
- Adjacency list untuk memperoleh daftar tetangga.
- Urutan tetangga ascending berdasarkan key.

Dokumentasi ini menggunakan graph fixture untuk memperlihatkan proses traversal secara bertahap.

## 2. Graph Fixture

Pengujian menggunakan graph tak berarah dengan tujuh vertex.

### 2.1 Daftar Vertex

- F-01
- F-02
- F-03
- F-04
- F-05
- F-06
- F-07

### 2.2 Daftar Edge

| No. | Vertex 1 | Vertex 2 |
|---:|---|---|
| 1 | F-01 | F-02 |
| 2 | F-01 | F-03 |
| 3 | F-02 | F-04 |
| 4 | F-02 | F-05 |
| 5 | F-03 | F-06 |

F-07 merupakan vertex terisolasi karena tidak memiliki hubungan dengan vertex lainnya.

### 2.3 Ilustrasi Graph

```text id="h4e3k1"
              F-01
             /    \
          F-02    F-03
          /  \      \
       F-04 F-05    F-06


       F-07 (terisolasi)
```

Graph memiliki tujuh vertex dan lima edge.

Jumlah komponen terhubung adalah dua, yaitu:

1. Komponen pertama: F-01, F-02, F-03, F-04, F-05, F-06.
2. Komponen kedua: F-07.

### 2.4 Aturan Urutan Tetangga

Urutan tetangga ditetapkan secara ascending berdasarkan key.

Pada implementasi DFS iteratif menggunakan Stack, tetangga dimasukkan dalam urutan terbalik agar tetangga dengan key terkecil diproses terlebih dahulu.

Vertex ditandai sebagai visited ketika dimasukkan ke Stack untuk menghindari penambahan vertex yang sama secara berulang.

## 3. Prinsip Kerja DFS

DFS menggunakan Stack dengan prinsip LIFO (Last In First Out).

Artinya, vertex yang terakhir dimasukkan ke Stack akan menjadi vertex pertama yang dikeluarkan.

Tahapan proses DFS:

1. Memeriksa apakah vertex awal tersedia.
2. Membuat Stack dan penanda visited.
3. Menandai vertex awal sebagai visited.
4. Memasukkan vertex awal ke Stack.
5. Mengambil vertex dari bagian atas Stack.
6. Menambahkan vertex ke hasil traversal.
7. Memeriksa tetangga dalam urutan terbalik.
8. Menandai tetangga yang belum dikunjungi sebagai visited.
9. Memasukkan tetangga tersebut ke Stack.
10. Mengulangi proses sampai Stack kosong.

## 4. Trace DFS dari F-01

Traversal dimulai dari vertex F-01.

### 4.1 Proses Awal

Kondisi awal:

- Stack: F-01
- Visited: F-01
- Hasil traversal: kosong

### 4.2 Tabel Trace

| Langkah | Vertex diproses | Stack setelah proses | Visited |
|---:|---|---|---|
| 0 | - | F-01 | F-01 |
| 1 | F-01 | F-03, F-02 | F-01, F-02, F-03 |
| 2 | F-02 | F-03, F-05, F-04 | F-01, F-02, F-03, F-04, F-05 |
| 3 | F-04 | F-03, F-05 | F-01, F-02, F-03, F-04, F-05 |
| 4 | F-05 | F-03 | F-01, F-02, F-03, F-04, F-05 |
| 5 | F-03 | F-06 | F-01, F-02, F-03, F-04, F-05, F-06 |
| 6 | F-06 | Kosong | F-01, F-02, F-03, F-04, F-05, F-06 |

Keterangan:

- Stack ditampilkan dari bawah ke atas, sehingga elemen paling kanan merupakan elemen teratas.
- Visited menunjukkan seluruh vertex yang sudah ditemukan dan ditandai.
- F-07 tidak masuk ke Stack karena tidak terhubung dengan komponen F-01.

### 4.3 Penjelasan Setiap Langkah

**Langkah 0**

Vertex awal F-01 ditandai sebagai visited dan dimasukkan ke Stack.

**Langkah 1**

F-01 dikeluarkan dari Stack dan dicatat dalam hasil traversal.

Tetangganya adalah F-02 dan F-03.

Karena urutan pemrosesan yang diinginkan adalah ascending, tetangga dimasukkan ke Stack secara terbalik:

1. Masukkan F-03.
2. Masukkan F-02.

F-02 berada di posisi teratas Stack sehingga diproses lebih dahulu.

**Langkah 2**

F-02 dikeluarkan dari Stack.

Tetangga F-02 adalah F-01, F-04, dan F-05.

F-01 sudah dikunjungi sehingga tidak dimasukkan kembali.

F-05 dan F-04 dimasukkan secara terbalik sehingga F-04 menjadi elemen teratas.

**Langkah 3**

F-04 dikeluarkan dari Stack.

F-04 tidak memiliki tetangga lain yang belum dikunjungi.

**Langkah 4**

F-05 dikeluarkan dari Stack.

F-05 juga tidak memiliki tetangga lain yang belum dikunjungi.

**Langkah 5**

F-03 dikeluarkan dari Stack.

Tetangga F-03 adalah F-01 dan F-06.

F-01 sudah dikunjungi, sedangkan F-06 belum dikunjungi.

F-06 kemudian ditandai sebagai visited dan dimasukkan ke Stack.

**Langkah 6**

F-06 dikeluarkan dari Stack.

Tidak terdapat tetangga lain yang belum dikunjungi.

Stack menjadi kosong dan proses traversal selesai.

## 5. Hasil Traversal DFS

Urutan hasil traversal:

```text id="2a0y4g"
F-01 → F-02 → F-04 → F-05 → F-03 → F-06
```

Ringkasan hasil:

| Informasi | Hasil |
|---|---:|
| Vertex awal | F-01 |
| Total vertex Graph | 7 |
| Vertex dikunjungi | 6 |
| Vertex tidak terjangkau | 1 |
| Vertex tidak terjangkau | F-07 |
| Jumlah komponen Graph | 2 |

F-07 tidak terjangkau dari F-01 karena merupakan vertex terisolasi.

## 6. DFS dari Vertex Berbeda

Untuk menguji komponen Graph lainnya, traversal juga dilakukan dengan vertex awal F-07.

Karena F-07 tidak memiliki hubungan dengan vertex lainnya, hasil traversal hanya berisi F-07.

Hasil:

```text id="k1q9ww"
F-07
```

Ringkasan:

| Informasi | Hasil |
|---|---:|
| Vertex awal | F-07 |
| Vertex dikunjungi | 1 |
| Vertex tidak terjangkau | 6 |

Pengujian ini menunjukkan bahwa DFS hanya mengunjungi vertex yang dapat dijangkau dari vertex awal.

## 7. Perbandingan BFS dan DFS

BFS dan DFS merupakan algoritma traversal yang digunakan untuk mengunjungi vertex dalam Graph.

Perbedaannya terletak pada struktur data dan pola penelusuran.

| Aspek | BFS | DFS |
|---|---|---|
| Struktur bantu | Queue | Stack |
| Prinsip | FIFO | LIFO |
| Pola traversal | Per tingkat | Sedalam mungkin |
| Penandaan visited | Saat masuk Queue | Saat masuk Stack |
| Hasil dari F-01 | F-01, F-02, F-03, F-04, F-05, F-06 | F-01, F-02, F-04, F-05, F-03, F-06 |
| Kompleksitas waktu | O(V + E) | O(V + E) |
| Kompleksitas ruang | O(V) | O(V) |

### 7.1 Hasil BFS

```text id="k1f3pg"
F-01 → F-02 → F-03 → F-04 → F-05 → F-06
```

BFS mengunjungi vertex berdasarkan tingkat kedekatan dari vertex awal.

### 7.2 Hasil DFS

```text id="d7p1qw"
F-01 → F-02 → F-04 → F-05 → F-03 → F-06
```

DFS menelusuri jalur sedalam mungkin sebelum kembali memeriksa jalur lainnya.

## 8. Komple