# Dokumentasi Teknis Graph dan Algoritma

## 1. Gambaran Umum

Graph digunakan untuk merepresentasikan hubungan antara putusan perkara narkotika pada Pengadilan Negeri Banjarbaru.

Setiap putusan direpresentasikan sebagai vertex, sedangkan hubungan antara dua putusan direpresentasikan sebagai edge berbobot.

Implementasi Graph menggunakan pendekatan undirected weighted graph, yaitu hubungan antarvertex tidak memiliki arah dan setiap edge memiliki bobot.

### Komponen Graph

| Komponen | Fungsi |
|---|---|
| Vertex | Merepresentasikan satu data putusan |
| Edge | Merepresentasikan hubungan dua putusan |
| Bobot | Mengukur selisih rata-rata vonis |
| Adjacency List | Menyimpan daftar tetangga setiap vertex |
| Disjoint Set | Membantu mendeteksi siklus pada Kruskal |

## 2. Aturan Pembentukan Graph

### 2.1 Vertex

Setiap putusan memiliki satu vertex dengan identitas menggunakan `caseId`.

Contoh:

- PNBJB-001
- PNBJB-002
- PNBJB-003

Identitas vertex harus unik.

### 2.2 Edge

Edge dibuat jika dua putusan memiliki pasal terbukti yang sama dan nilai vonis yang valid.

Graph menggunakan hubungan tidak berarah.

### 2.3 Bobot Edge

Bobot dihitung menggunakan rumus:

W(A,B) = 1 + |Rata-rata vonis A - Rata-rata vonis B|

Keterangan:

- W(A,B): bobot hubungan antara putusan A dan B.
- Rata-rata vonis A: rata-rata vonis terdakwa pada putusan A.
- Rata-rata vonis B: rata-rata vonis terdakwa pada putusan B.
- Nilai 1 digunakan agar bobot selalu positif.

Putusan dengan vonis yang tidak valid atau tidak tersedia tidak digunakan untuk membentuk edge.

Bobot yang lebih kecil menunjukkan perbedaan rata-rata vonis yang lebih kecil.

## 3. Struktur Penyimpanan Graph

Graph menggunakan array untuk menyimpan vertex dan adjacency list berbasis linked node untuk menyimpan hubungan antarvertex.

Array digunakan sebagai penyimpanan utama vertex, sedangkan adjacency list menyimpan hubungan antarvertex.

Daftar tetangga disusun secara deterministik berdasarkan `caseId`.

### Ilustrasi

```text
PNBJB-001
    |
    |-- PNBJB-012 (Bobot 4)
    |
    |-- PNBJB-021 (Bobot 28)
    |
    |-- PNBJB-025 (Bobot 10)
```

Contoh tersebut menunjukkan bahwa PNBJB-001 memiliki tiga tetangga.

## 4. Kontrak Operasi Graph

| Operasi | Fungsi | Kondisi |
|---|---|---|
| addVertex | Menambahkan vertex | ID harus unik |
| addEdge | Menambahkan hubungan | Kedua vertex harus tersedia |
| removeVertex | Menghapus vertex | Seluruh hubungan terkait ikut dihapus |
| removeEdge | Menghapus hubungan | Edge harus tersedia |
| searchVertex | Mencari vertex | Berdasarkan caseId |
| getNeighbors | Mengambil tetangga | Berdasarkan caseId |
| getWeight | Mengambil bobot edge | Mengembalikan penanda jika edge tidak ditemukan |
| validateInvariant | Memeriksa konsistensi Graph | Memeriksa vertex dan hubungan |

### Invariant Graph

Graph dinyatakan valid apabila:

1. Tidak terdapat vertex dengan ID duplikat.
2. Tidak terdapat self-loop.
3. Setiap edge memiliki bobot positif dan valid.
4. Setiap hubungan memiliki pasangan adjacency yang berlawanan.
5. Tidak terdapat adjacency yang menunjuk ke vertex yang sudah tidak tersedia.
6. Jumlah seluruh adjacency sama dengan dua kali jumlah edge.

Rumus:

Jumlah adjacency = 2 × jumlah edge

## 5. Breadth-First Search (BFS)

BFS digunakan untuk menelusuri Graph secara melebar.

Algoritma menggunakan Queue dengan prinsip FIFO (First In First Out).

### Pseudocode

```text
BFS(Graph, start):
    jika start tidak ditemukan:
        kembalikan hasil kosong

    buat Queue
    buat visited

    masukkan start ke Queue
    tandai start sebagai visited

    selama Queue tidak kosong:
        current = keluarkan elemen depan Queue
        masukkan current ke hasil traversal

        untuk setiap tetangga current:
            jika tetangga belum dikunjungi:
                tandai sebagai visited
                masukkan tetangga ke Queue

    kembalikan hasil traversal
```

### Kompleksitas

- Waktu: O(V + E)
- Ruang: O(V)

V adalah jumlah vertex dan E adalah jumlah edge.

## 6. Depth-First Search (DFS)

DFS digunakan untuk menelusuri Graph dengan mendalami satu jalur terlebih dahulu sebelum kembali ke jalur lainnya.

Implementasi menggunakan Stack dengan prinsip LIFO (Last In First Out).

### Pseudocode

```text
DFS(Graph, start):
    jika start tidak ditemukan:
        kembalikan hasil kosong

    buat Stack
    buat visited

    masukkan start ke Stack

    selama Stack tidak kosong:
        current = keluarkan elemen atas Stack

        jika current belum dikunjungi:
            tandai sebagai visited
            masukkan current ke hasil traversal

            untuk setiap tetangga dalam urutan terbalik:
                jika tetangga belum dikunjungi:
                    masukkan tetangga ke Stack

    kembalikan hasil traversal
```

### Kompleksitas

- Waktu: O(V + E)
- Ruang: O(V)

## 7. Disjoint Set

Disjoint Set digunakan dalam algoritma Kruskal untuk mengetahui apakah dua vertex sudah berada dalam komponen yang sama.

Struktur ini memiliki operasi:

- `find`: mencari perwakilan kelompok.
- `union`: menggabungkan dua kelompok.
- `connected`: memeriksa apakah dua elemen sudah terhubung.

Implementasi menggunakan path compression dan union by size untuk meningkatkan efisiensi operasi.

Kompleksitas amortisasi operasi Disjoint Set mendekati O(α(V)), dengan α merupakan fungsi inverse Ackermann.

## 8. Algoritma Kruskal

Kruskal digunakan untuk mencari Minimum Spanning Tree apabila Graph terhubung.

Jika Graph tidak terhubung, algoritma menghasilkan Minimum Spanning Forest.

### Langkah Algoritma

1. Ambil seluruh edge Graph.
2. Urutkan edge berdasarkan bobot terkecil.
3. Periksa edge satu per satu.
4. Gunakan Disjoint Set untuk memeriksa apakah edge membentuk siklus.
5. Pilih edge apabila tidak membentuk siklus.
6. Hentikan ketika seluruh edge selesai diperiksa.

### Pseudocode

```text
KRUSKAL(Graph):
    urutkan seluruh edge berdasarkan bobot

    buat Disjoint Set untuk seluruh vertex
    buat hasil kosong

    untuk setiap edge:
        u = vertex sumber
        v = vertex tujuan

        jika find(u) tidak sama dengan find(v):
            tambahkan edge ke hasil
            union(u, v)
        selain itu:
            tolak edge karena membentuk siklus

    kembalikan hasil
```

### Kompleksitas

- Pengurutan edge: O(E log E)
- Operasi Disjoint Set: O(E α(V))
- Kompleksitas keseluruhan: O(E log E)

## 9. Hasil Pengujian Dataset Asli

Dataset terdiri dari 50 putusan perkara.

| Informasi | Hasil |
|---|---:|
| Jumlah data putusan | 50 |
| Jumlah vertex | 50 |
| Jumlah edge | 154 |
| Edge terpilih Kruskal | 33 |
| Edge ditolak | 121 |
| Jumlah komponen | 17 |
| Total bobot | 209 |

### Validasi Minimum Spanning Forest

Rumus:

E = V - k

E = 50 - 17

E = 33

Hasil program menghasilkan 33 edge terpilih sehingga sesuai dengan rumus Minimum Spanning Forest.

## 10. Hasil Traversal

Berdasarkan pengujian dengan vertex awal PNBJB-001:

| Urutan | BFS | DFS |
|---:|---|---|
| 1 | PNBJB-001 | PNBJB-001 |
| 2 | PNBJB-012 | PNBJB-012 |
| 3 | PNBJB-021 | PNBJB-021 |
| 4 | PNBJB-025 | PNBJB-025 |

Kedua algoritma mengunjungi empat vertex dan tidak menjangkau 46 vertex lainnya dari titik awal tersebut.

## 11. Kesimpulan

Implementasi Graph berhasil merepresentasikan hubungan antarputusan menggunakan undirected weighted graph.

BFS dan DFS berhasil melakukan traversal pada komponen yang terhubung. Kruskal berhasil menghasilkan Minimum Spanning Forest dengan 33 edge terpilih dari 50 vertex yang terbagi menjadi 17 komponen.

Pengujian dataset asli menunjukkan bahwa struktur Graph memenuhi invariant dan hasil Minimum Spanning Forest memenuhi rumus V - k.