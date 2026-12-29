# Arsitektur Graph dan Alur Algoritma

## 1. Tujuan

Dokumen ini menjelaskan arsitektur implementasi Graph pada aplikasi Pengadilan Negeri Banjarbaru.

Graph digunakan untuk merepresentasikan hubungan antarputusan berdasarkan kesamaan pasal terbukti dan perbedaan rata-rata vonis.

## 2. Arsitektur Sistem

Alur pengolahan data:

```text
putusan-50.csv
      |
      v
  CsvLoader
      |
      v
 PutusanService
      |
      v
  GraphBuilder
      |
      v
     Graph
      |
      +------------------+
      |        |         |
      v        v         v
     BFS      DFS     Kruskal
                       |
                       v
                   DisjointSet
                       |
                       v
                Minimum Spanning
                     Forest
```

### Penjelasan Komponen

| Komponen | Tanggung Jawab |
|---|---|
| CsvLoader | Membaca dataset CSV |
| PutusanService | Menyimpan dan mengelola data putusan |
| GraphBuilder | Membentuk vertex dan edge |
| Graph | Menyimpan struktur Graph |
| Vertex | Merepresentasikan putusan |
| Edge | Merepresentasikan hubungan berbobot |
| BFS | Melakukan traversal melebar |
| DFS | Melakukan traversal mendalam |
| DisjointSet | Mengelola kelompok vertex |
| Kruskal | Menghasilkan Minimum Spanning Forest |

## 3. Diagram Struktur Graph

Graph menggunakan undirected weighted graph dengan adjacency list.

```text
              PNBJB-012
                  |
                4.0
                  |
PNBJB-001 -------+
    |
    | 28.0
    |
PNBJB-021

PNBJB-001 juga memiliki hubungan dengan PNBJB-025
dengan bobot 10.0.
```

Contoh ini diambil dari hasil pengujian hubungan antarvertex pada dataset asli.

## 4. Diagram Alur GraphBuilder

```text
       MULAI
          |
          v
   Ambil data PutusanService
          |
          v
   Periksa setiap pasangan
       data putusan
          |
          v
   Apakah pasal terbukti
       sama dan vonis valid?
       /          \
     Ya            Tidak
      |               |
      v               |
 Hitung bobot         |
      |               |
      v               |
 Tambahkan edge       |
      |               |
      +-------+-------+
              |
              v
      Semua pasangan
        sudah diperiksa?
         /       \
       Tidak      Ya
         |         |
         +---------+
                   |
                   v
             GRAPH SELESAI
```

## 5. Diagram Alur BFS

```text
          MULAI
             |
             v
       Tentukan vertex awal
             |
             v
        Masukkan ke Queue
             |
             v
       Queue masih berisi?
          /       \
        Ya         Tidak
         |           |
         v           v
    Ambil vertex   Selesai
    dari Queue
         |
         v
    Catat kunjungan
         |
         v
    Periksa tetangga
         |
         v
    Belum dikunjungi?
       /       \
     Ya         Tidak
      |            |
      v            |
 Masukkan Queue    |
      |            |
      +------------+
           |
           v
      Ulangi proses
```

## 6. Diagram Alur DFS

```text
          MULAI
             |
             v
       Tentukan vertex awal
             |
             v
         Masukkan Stack
             |
             v
        Stack masih berisi?
          /       \
        Ya         Tidak
         |           |
         v           v
    Ambil vertex   Selesai
    dari Stack
         |
         v
    Apakah sudah dikunjungi?
       /          \
     Ya            Tidak
      |              |
      |              v
      |        Tandai dikunjungi
      |              |
      |              v
      |       Catat hasil traversal
      |              |
      |              v
      |       Masukkan tetangga
      |       yang belum dikunjungi
      |              |
      +--------------+
             |
             v
        Ulangi proses
```

## 7. Diagram Alur Kruskal

```text
           MULAI
              |
              v
       Ambil seluruh edge
              |
              v
       Urutkan berdasarkan
         bobot terkecil
              |
              v
       Buat Disjoint Set
              |
              v
       Ambil edge berikutnya
              |
              v
       Periksa kelompok kedua
          vertex dengan find
          /             \
       Berbeda          Sama
          |              |
          v              v
       Pilih edge      Tolak edge
          |            karena siklus
          v              |
       Union dua         |
       kelompok          |
          |              |
          +--------------+
                 |
                 v
          Masih ada edge?
            /       \
          Ya         Tidak
           |           |
           +-----------+
                       |
                       v
              Hasil MST / MSF
                       |
                       v
                    SELESAI
```

## 8. Hasil Implementasi pada Dataset Asli

Pengujian dilakukan menggunakan 50 putusan dari dataset `putusan-50.csv`.

| Komponen | Hasil |
|---|---:|
| Data putusan | 50 |
| Vertex | 50 |
| Edge | 154 |
| Edge terpilih Kruskal | 33 |
| Edge ditolak | 121 |
| Komponen terhubung | 17 |
| Total bobot | 209 |

### Hasil BFS dan DFS

Vertex awal yang digunakan adalah PNBJB-001.

Kedua algoritma mengunjungi:

1. PNBJB-001
2. PNBJB-012
3. PNBJB-021
4. PNBJB-025

Jumlah vertex yang dikunjungi adalah 4 dari 50 vertex.

## 9. Kesimpulan

Arsitektur Graph berhasil menghubungkan data putusan dengan algoritma BFS, DFS, dan Kruskal.

Graph menggunakan adjacency list sebagai penyimpanan hubungan antarvertex. BFS dan DFS digunakan untuk traversal, sedangkan Kruskal menggunakan Disjoint Set untuk menghasilkan Minimum Spanning Forest.

Hasil implementasi pada dataset asli menunjukkan 50 vertex, 154 edge, dan 17 komponen terhubung dengan 33 edge terpilih pada Minimum Spanning Forest.