# Trace Depth-First Search (DFS)

## 1. Tujuan

Menjelaskan proses DFS menggunakan stack dan visited.

## 2. Graph Fixture

Menggunakan graph yang sama dengan dokumentasi BFS.

Urutan tetangga ditetapkan ascending. Untuk implementasi stack iteratif, masukkan tetangga dalam urutan terbalik agar tetangga terkecil diproses terlebih dahulu.

## 3. Trace DFS dari F-01

| Langkah | Vertex diproses | Stack setelah proses | Visited |
|---|---|---|---|
| 0 | - | F-01 | - |
| 1 | F-01 | F-03, F-02 | F-01 |
| 2 | F-02 | F-03, F-05, F-04 | F-01, F-02 |
| 3 | F-04 | F-03, F-05 | F-01, F-02, F-04 |
| 4 | F-05 | F-03 | F-01, F-02, F-04, F-05 |
| 5 | F-03 | F-06 | F-01, F-02, F-03, F-04, F-05 |
| 6 | F-06 | Kosong | F-01, F-02, F-03, F-04, F-05, F-06 |

## 4. Hasil

Urutan DFS:

`F-01 → F-02 → F-04 → F-05 → F-03 → F-06`

F-07 tidak terjangkau dari F-01.

## 5. Perbandingan BFS dan DFS

| Aspek | BFS | DFS |
|---|---|---|
| Struktur bantu | Queue | Stack |
| Prinsip | FIFO | LIFO |
| Pola | Per level | Sedalam mungkin |
| Hasil dari F-01 | F-01, F-02, F-03, F-04, F-05, F-06 | F-01, F-02, F-04, F-05, F-03, F-06 |

## 6. Kesimpulan

BFS menjelajahi vertex berdasarkan tingkat kedekatan, sedangkan DFS menjelajahi satu jalur sedalam mungkin sebelum berpindah ke jalur lainnya. Keduanya menggunakan visited untuk mencegah kunjungan berulang.