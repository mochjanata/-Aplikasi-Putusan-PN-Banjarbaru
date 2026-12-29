# Trace Breadth-First Search (BFS)

## 1. Tujuan

Menunjukkan proses BFS menggunakan queue dan visited untuk menghindari kunjungan berulang.

## 2. Graph Fixture

Gunakan graph tak berarah berikut:

```text
       F-01
      /    \
   F-02    F-03
   /  \      \
 F-04 F-05   F-06

 F-07 (terisolasi)
```

Edge:
- F-01 -- F-02
- F-01 -- F-03
- F-02 -- F-04
- F-02 -- F-05
- F-03 -- F-06

Urutan tetangga menggunakan key ascending.

## 3. Trace BFS dari F-01

| Langkah | Vertex diproses | Queue setelah proses | Visited |
|---|---|---|---|
| 0 | - | F-01 | F-01 |
| 1 | F-01 | F-02, F-03 | F-01, F-02, F-03 |
| 2 | F-02 | F-03, F-04, F-05 | F-01, F-02, F-03, F-04, F-05 |
| 3 | F-03 | F-04, F-05, F-06 | F-01, F-02, F-03, F-04, F-05, F-06 |
| 4 | F-04 | F-05, F-06 | Tetap |
| 5 | F-05 | F-06 | Tetap |
| 6 | F-06 | Kosong | Tetap |

## 4. Hasil

Urutan BFS:

`F-01 → F-02 → F-03 → F-04 → F-05 → F-06`

F-07 tidak terjangkau dari F-01 karena merupakan vertex terisolasi.

## 5. BFS dari Vertex Berbeda

Jika traversal dimulai dari F-07, hasilnya hanya:

`F-07`

Hal ini menunjukkan bahwa graph memiliki dua komponen terhubung.

## 6. Kesimpulan

BFS menggunakan prinsip FIFO (First In First Out). Vertex yang lebih dahulu masuk queue akan diproses lebih dahulu. Kompleksitas waktu dengan adjacency list adalah O(V + E).