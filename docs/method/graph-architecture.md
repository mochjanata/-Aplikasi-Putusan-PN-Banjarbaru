# Arsitektur Graph dan Alur Algoritma

## 1. Tujuan

Dokumen ini menjelaskan arsitektur implementasi Graph pada aplikasi Pengadilan Negeri Banjarbaru.

Graph digunakan untuk merepresentasikan hubungan antarputusan berdasarkan kesamaan pasal terbukti dan perbedaan rata-rata vonis.

Dokumentasi ini mencakup:

- Arsitektur sistem Graph.
- Struktur penyimpanan vertex dan edge.
- Proses pembentukan Graph.
- Alur algoritma BFS dan DFS.
- Alur algoritma Kruskal.
- Penggunaan Disjoint Set.
- Hasil implementasi dan pengujian dataset asli.

## 2. Arsitektur Sistem

Alur pengolahan data Graph dimulai dari pembacaan dataset CSV, pengelolaan data putusan, pembentukan Graph, kemudian pemrosesan menggunakan algoritma BFS, DFS, dan Kruskal.

### 2.1 Diagram Arsitektur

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
             +------------+------------+
             |            |            |
             v            v            v
            BFS          DFS        Kruskal
             |            |            |
             v            v            v
          Queue         Stack      DisjointSet
                                      |
                                      v
                              Minimum Spanning
                                   Forest
```

### 2.2 Penjelasan Komponen

| Komponen | Tanggung Jawab |
|---|---|
| CsvLoader | Membaca dataset CSV dan mengubah data menjadi objek Putusan |
| PutusanService | Menyimpan dan mengelola data putusan |
| GraphBuilder | Membentuk vertex dan edge berdasarkan aturan hubungan |
| Graph | Menyimpan struktur Graph dan mengelola hubungan antarvertex |
| Vertex | Merepresentasikan satu putusan |
| Edge | Merepresentasikan hubungan berbobot |
| BFS | Melakukan traversal melebar menggunakan Queue |
| DFS | Melakukan traversal mendalam menggunakan Stack |
| DisjointSet | Mengelola kelompok vertex dan mendeteksi siklus |
| Kruskal | Menghasilkan Minimum Spanning Tree atau Minimum Spanning Forest |

### 2.3 Hubungan Antarkelas

- `CsvLoader` membaca data dari file CSV.
- `PutusanService` mengelola kumpulan objek Putusan.
- `GraphBuilder` menggunakan data dari PutusanService untuk membangun Graph.
- `Graph` menyimpan kumpulan Vertex dan hubungan Edge.
- `BFS` dan `DFS` menggunakan Graph sebagai sumber traversal.
- `Kruskal` menggunakan Graph dan DisjointSet untuk menentukan edge yang dipilih.

## 3. Struktur Graph

Graph menggunakan pendekatan **undirected weighted graph** dengan adjacency list.

Setiap putusan direpresentasikan sebagai satu vertex. Hubungan antara dua putusan direpresentasikan sebagai edge yang memiliki bobot.

### 3.1 Aturan Pembentukan Vertex

Setiap putusan memiliki satu vertex dengan identitas menggunakan atribut `caseId`.

Contoh:

```text
PNBJB-001
PNBJB-002
PNBJB-003
PNBJB-004
```

Identitas setiap vertex harus unik agar tidak terjadi duplikasi data.

### 3.2 Aturan Pembentukan Edge

Edge dibuat apabila dua putusan memenuhi ketentuan:

1. Memiliki pasal terbukti yang sama setelah normalisasi.
2. Memiliki nilai vonis yang valid.

Hubungan Graph bersifat tidak berarah. Artinya, hubungan A ke B juga berlaku sebagai hubungan B ke A.

Putusan yang tidak memiliki pasal terbukti atau nilai vonis yang valid tetap disimpan sebagai vertex, tetapi tidak digunakan untuk membentuk edge.

### 3.3 Perhitungan Bobot

Bobot edge dihitung menggunakan rumus:

\[
W(A,B)=1+|\overline{V_A}-\overline{V_B}|
\]

Keterangan:

- W(A,B): bobot hubungan putusan A dan B.
- Rata-rata vonis A: rata-rata vonis terdakwa pada putusan A.
- Rata-rata vonis B: rata-rata vonis terdakwa pada putusan B.
- Nilai 1 digunakan agar bobot selalu positif.

Contoh:

Jika rata-rata vonis putusan A adalah 12 bulan dan putusan B adalah 15 bulan:

\[
W(A,B)=1+|12-15|=4
\]

Bobot yang lebih kecil menunjukkan perbedaan rata-rata vonis yang lebih kecil.

### 3.4 Ilustrasi Hubungan Antarvertex

```text
                PNBJB-012
                    |
                  4.0
                    |
PNBJB-001 ----------+
     |
     | 28.0
     |
PNBJB-021

PNBJB-001 juga memiliki hubungan dengan PNBJB-025
dengan bobot 10.0.
```

Contoh ini diambil dari hasil pengujian hubungan antarvertex pada dataset asli.

## 4. Struktur Penyimpanan Graph

Graph menggunakan array untuk menyimpan vertex dan adjacency list berbasis linked node untuk menyimpan hubungan antarvertex.

Array digunakan sebagai penyimpanan utama vertex, sedangkan adjacency list digunakan untuk menyimpan daftar tetangga setiap vertex.

Daftar tetangga disusun secara deterministik berdasarkan `caseId`.

### 4.1 Struktur Penyimpanan

```text
Graph
 |
 +-- Vertex[]
 |     |
 |     +-- Vertex 1
 |     +-- Vertex 2
 |     +-- Vertex 3
 |     +-- ...
 |
 +-- AdjacencyNode[]
       |
       +-- Daftar tetangga Vertex 1
       +-- Daftar tetangga Vertex 2
       +-- Daftar tetangga Vertex 3
       +-- ...
```

### 4.2 Operasi Graph

| Operasi | Fungsi | Kondisi |
|---|---|---|
| addVertex | Menambahkan vertex | ID harus unik |
| addEdge | Menambahkan hubungan | Kedua vertex harus tersedia |
| removeVertex | Menghapus vertex | Seluruh hubungan terkait ikut dihapus |
| removeEdge | Menghapus hubungan | Edge harus tersedia |
| searchVertex | Mencari vertex | Berdasarkan caseId |
| getNeighbors | Mengambil tetangga | Berdasarkan caseId |
| getWeight | Mengambil bobot edge | Berdasarkan pasangan vertex |
| validateInvariant | Memeriksa konsistensi Graph | Memeriksa vertex dan hubungan |

### 4.3 Invariant Graph

Graph dinyatakan valid apabila:

1. Tidak terdapat vertex dengan ID duplikat.
2. Tidak terdapat self-loop.
3. Setiap edge memiliki bobot positif dan valid.
4. Setiap hubungan memiliki pasangan adjacency yang berlawanan.
5. Tidak terdapat adjacency yang menunjuk ke vertex yang sudah tidak tersedia.
6. Tidak terdapat hubungan duplikat pada daftar tetangga.
7. Daftar adjacency tersusun berdasarkan identitas vertex.
8. Jumlah seluruh adjacency sama dengan dua kali jumlah edge.

Rumus:

\[
\text{Jumlah adjacency}=2\times\text{jumlah edge}
\]

## 5. Diagram Alur GraphBuilder

GraphBuilder bertugas membangun Graph berdasarkan data yang tersimpan pada PutusanService.

Proses dilakukan dengan memasukkan seluruh putusan sebagai vertex, kemudian memeriksa setiap pasangan putusan untuk menentukan apakah hubungan edge dapat dibentuk.

### 5.1 Flowchart

```text
                 MULAI
                    |
                    v
          Ambil data PutusanService
                    |
                    v
           Buat Graph baru
                    |
                    v
        Masukkan seluruh putusan
              sebagai vertex
                    |
                    v
        Periksa setiap pasangan
             data putusan
                    |
                    v
       Apakah pasal terbukti sama
          dan vonis valid?
              /          \
            Ya           Tidak
             |              |
             v              |
       Hitung bobot         |
             |              |
             v              |
       Tambahkan edge       |
             |              |
             +------+-------+
                    |
                    v
        Masih ada pasangan data?
              /          \
            Ya           Tidak
             |              |
             +----> Ulangi  |
                            v
                    Validasi Graph
                            |
                            v
                      GRAPH SELESAI
```

### 5.2 Kompleksitas

GraphBuilder memeriksa pasangan putusan untuk membentuk edge.

Kompleksitas waktu:

\[
O(V^2)
\]

Keterangan:

V merupakan jumlah vertex atau data putusan.

## 6. Diagram Alur Breadth-First Search (BFS)

BFS digunakan untuk melakukan traversal Graph secara melebar.

Algoritma menggunakan Queue dengan prinsip FIFO (First In First Out).

### 6.1 Flowchart

```text
                    MULAI
                       |
                       v
              Tentukan vertex awal
                       |
                       v
              Vertex awal ditemukan?
                 /          \
               Tidak         Ya
                 |            |
                 v            v
            Hasil kosong   Buat Queue
                           Buat visited
                               |
                               v
                     Tandai vertex awal
                         sebagai visited
                               |
                               v
                     Masukkan ke Queue
                               |
                               v
                       Queue kosong?
                        /        \
                      Ya          Tidak
                      |             |
                      v             v
                   SELESAI     Ambil vertex
                               dari Queue
                                    |
                                    v
                             Catat kunjungan
                                    |
                                    v
                             Periksa tetangga
                                    |
                                    v
                          Tetangga belum dikunjungi?
                              /          \
                            Ya           Tidak
                             |              |
                             v              |
                       Tandai visited      |
                             |              |
                             v              |
                       Masukkan Queue      |
                             |              |
                             +------+-------+
                                    |
                                    v
                              Ulangi proses
```

### 6.2 Alur Proses BFS

1. Memastikan vertex awal tersedia.
2. Membuat Queue dan penanda visited.
3. Menandai vertex awal sebagai visited.
4. Memasukkan vertex awal ke Queue.
5. Mengambil vertex dari bagian depan Queue.
6. Menambahkan vertex ke hasil traversal.
7. Memeriksa seluruh tetangga vertex.
8. Menandai tetangga yang belum dikunjungi sebagai visited.
9. Memasukkan tetangga ke Queue.
10. Mengulangi proses sampai Queue kosong.

Vertex ditandai sebagai visited ketika dimasukkan ke Queue agar tidak dimasukkan berulang kali.

### 6.3 Kompleksitas

| Jenis | Kompleksitas |
|---|---|
| Waktu | O(V + E) |
| Ruang | O(V) |

## 7. Diagram Alur Depth-First Search (DFS)

DFS digunakan untuk melakukan traversal Graph dengan mendalami satu jalur terlebih dahulu sebelum kembali ke jalur lainnya.

Implementasi menggunakan Stack dengan prinsip LIFO (Last In First Out).

### 7.1 Flowchart

```text
                    MULAI
                       |
                       v
              Tentukan vertex awal
                       |
                       v
              Vertex awal ditemukan?
                 /          \
               Tidak         Ya
                 |            |
                 v            v
            Hasil kosong   Buat Stack
                           Buat visited
                               |
                               v
                     Tandai vertex awal
                         sebagai visited
                               |
                               v
                      Masukkan ke Stack
                               |
                               v
                       Stack kosong?
                        /        \
                      Ya          Tidak
                      |             |
                      v             v
                   SELESAI     Ambil vertex
                               dari Stack
                                    |
                                    v
                             Catat kunjungan
                                    |
                                    v
                             Periksa tetangga
                          dalam urutan terbalik
                                    |
                                    v
                          Tetangga belum dikunjungi?
                              /          \
                            Ya           Tidak
                             |              |
                             v              |
                       Tandai visited      |
                             |              |
                             v              |
                       Masukkan Stack      |
                             |              |
                             +------+-------+
                                    |
                                    v
                              Ulangi proses
```

### 7.2 Alur Proses DFS

1. Memastikan vertex awal tersedia.
2. Membuat Stack dan penanda visited.
3. Menandai vertex awal sebagai visited.
4. Memasukkan vertex awal ke Stack.
5. Mengambil vertex dari bagian atas Stack.
6. Menambahkan vertex ke hasil traversal.
7. Memeriksa tetangga dalam urutan terbalik.
8. Menandai tetangga yang belum dikunjungi sebagai visited.
9. Memasukkan tetangga ke Stack.
10. Mengulangi proses sampai Stack kosong.

Tetangga dimasukkan ke Stack dalam urutan terbalik agar vertex dengan urutan caseId terkecil diproses terlebih dahulu.

Vertex ditandai sebagai visited ketika dimasukkan ke Stack agar tidak dimasukkan berulang kali.

### 7.3 Kompleksitas

| Jenis | Kompleksitas |
|---|---|
| Waktu | O(V + E) |
| Ruang | O(V) |

## 8. Diagram Alur Disjoint Set

Disjoint Set digunakan dalam algoritma Kruskal untuk mengetahui apakah dua vertex sudah berada dalam komponen yang sama.

### 8.1 Operasi Disjoint Set

| Operasi | Fungsi |
|---|---|
| find | Mencari perwakilan kelompok |
| union | Menggabungkan dua kelompok |
| connected | Memeriksa apakah dua elemen sudah terhubung |

Implementasi menggunakan:

- Path Compression.
- Union by Size.

### 8.2 Diagram

```text
                 MULAI
                    |
                    v
           Inisialisasi elemen
                    |
                    v
            Setiap elemen menjadi
              kelompok sendiri
                    |
                    v
             Operasi FIND
                    |
                    v
          Tentukan root elemen
                    |
                    v
          Operasi UNION diperlukan?
               /          \
             Ya           Tidak
              |              |
              v              |
       Bandingkan ukuran     |
          kedua kelompok     |
              |              |
              v              |
       Gabungkan kelompok    |
              |              |
              +------+-------+
                     |
                     v
              Perbarui jumlah
                komponen
                     |
                     v
                  SELESAI
```

## 9. Diagram Alur Algoritma Kruskal

Kruskal digunakan untuk mencari Minimum Spanning Tree apabila Graph terhubung.

Jika Graph tidak terhubung, algoritma menghasilkan Minimum Spanning Forest.

### 9.1 Flowchart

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
             Periksa root kedua vertex
                       |
                       v
                Apakah root berbeda?
                   /          \
                 Ya           Tidak
                  |              |
                  v              v
              Pilih edge     Tolak edge
                  |          karena siklus
                  v              |
             Union dua           |
              kelompok           |
                  |              |
                  +-------+------+
                          |
                          v
                    Masih ada edge?
                     /          \
                   Ya           Tidak
                    |              |
                    +--> Ulangi   |
                                  v
                        Hit