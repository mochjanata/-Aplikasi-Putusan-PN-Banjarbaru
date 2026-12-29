# Dokumentasi Teknis Graph dan Algoritma

## 1. Gambaran Umum

Graph digunakan untuk merepresentasikan hubungan antara putusan perkara narkotika pada Pengadilan Negeri Banjarbaru.

Setiap putusan direpresentasikan sebagai **vertex**, sedangkan hubungan antara dua putusan direpresentasikan sebagai **edge berbobot**.

Implementasi Graph menggunakan pendekatan **undirected weighted graph**, yaitu hubungan antarvertex tidak memiliki arah dan setiap edge memiliki bobot.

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

Setiap putusan memiliki satu vertex dengan identitas menggunakan atribut `caseId`.

Contoh:

- PNBJB-001
- PNBJB-002
- PNBJB-003

Identitas setiap vertex harus unik.

### 2.2 Edge

Edge dibuat jika dua putusan memiliki:

1. Pasal terbukti yang sama setelah proses normalisasi.
2. Nilai vonis yang valid pada masing-masing putusan.

Graph menggunakan hubungan tidak berarah (undirected).

Jika terdapat hubungan antara vertex A dan B, hubungan sebaliknya antara B dan A juga disimpan.

Putusan yang tidak memiliki pasal terbukti atau vonis valid tetap menjadi vertex, tetapi tidak digunakan untuk membentuk edge.

### 2.3 Bobot Edge

Bobot dihitung menggunakan rumus:

\[
W(A,B)=1+|\overline{V_A}-\overline{V_B}|
\]

Keterangan:

- \(W(A,B)\): bobot hubungan putusan A dan B.
- \(\overline{V_A}\): rata-rata vonis terdakwa pada putusan A.
- \(\overline{V_B}\): rata-rata vonis terdakwa pada putusan B.
- Nilai 1 digunakan agar bobot selalu positif.

Contoh:

Jika rata-rata vonis putusan A adalah 12 bulan dan putusan B adalah 15 bulan:

\[
W(A,B)=1+|12-15|
\]

\[
W(A,B)=4
\]

Bobot yang lebih kecil menunjukkan perbedaan rata-rata vonis yang lebih kecil.

## 3. Struktur Penyimpanan Graph

Graph menggunakan array untuk menyimpan vertex dan adjacency list berbasis linked node untuk menyimpan hubungan antarvertex.

Array digunakan sebagai penyimpanan utama vertex, sedangkan adjacency list menyimpan hubungan antarvertex.

Daftar tetangga disusun secara deterministik berdasarkan `caseId`.

### Ilustrasi

Contoh hubungan vertex:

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

### Komponen implementasi

| Kelas | Tanggung jawab |
|---|---|
| Vertex.java | Menyimpan identitas dan data putusan |
| Edge.java | Menyimpan hubungan dan bobot |
| Graph.java | Mengelola vertex dan edge |
| GraphBuilder.java | Membentuk Graph berdasarkan dataset |
| BFS.java | Melakukan traversal melebar |
| DFS.java | Melakukan traversal mendalam |
| DisjointSet.java | Mengelola kelompok vertex |
| Kruskal.java | Menghasilkan Minimum Spanning Tree atau Forest |

## 4. Kontrak Operasi Graph

| Operasi | Fungsi | Kondisi |
|---|---|---|
| `addVertex` | Menambahkan vertex | ID harus unik |
| `addEdge` | Menambahkan hubungan | Kedua vertex harus tersedia |
| `removeVertex` | Menghapus vertex | Seluruh hubungan terkait ikut dihapus |
| `removeEdge` | Menghapus hubungan | Edge harus tersedia |
| `searchVertex` | Mencari vertex | Berdasarkan caseId |
| `getNeighbors` | Mengambil tetangga | Berdasarkan caseId |
| `getWeight` | Mengambil bobot edge | Mengembalikan penanda jika edge tidak ditemukan |
| `validateInvariant` | Memeriksa konsistensi Graph | Memeriksa vertex dan hubungan |

### 4.1 Invariant Graph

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

## 5. Breadth-First Search (BFS)

BFS digunakan untuk menelusuri Graph secara melebar.

Algoritma menggunakan Queue dengan prinsip FIFO (First In First Out).

### 5.1 Cara Kerja

1. Memastikan vertex awal tersedia.
2. Membuat Queue dan penanda visited.
3. Memasukkan vertex awal ke Queue.
4. Menandai vertex awal sebagai visited.
5. Mengambil vertex dari bagian depan Queue.
6. Memasukkan vertex ke hasil traversal.
7. Memeriksa seluruh tetangga vertex.
8. Jika tetangga belum dikunjungi, tandai sebagai visited dan masukkan ke Queue.
9. Mengulangi proses sampai Queue kosong.

Vertex ditandai sebagai visited ketika dimasukkan ke Queue untuk mencegah penambahan vertex yang sama secara berulang.

### 5.2 Pseudocode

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

                tandai tetangga sebagai visited

                masukkan tetangga ke Queue

    kembalikan hasil traversal
```

### 5.3 Kompleksitas

| Jenis | Kompleksitas |
|---|---|
| Waktu | \(O(V+E)\) |
| Ruang | \(O(V)\) |

Keterangan:

- V adalah jumlah vertex.
- E adalah jumlah edge.

### 5.4 Karakteristik BFS

- Menggunakan Queue.
- Menelusuri vertex berdasarkan tingkat kedekatan.
- Mengunjungi seluruh vertex yang dapat dijangkau dari vertex awal.
- Tidak otomatis mengunjungi komponen Graph lainnya yang tidak terhubung.

## 6. Depth-First Search (DFS)

DFS digunakan untuk menelusuri Graph dengan mendalami satu jalur terlebih dahulu sebelum kembali ke jalur lainnya.

Implementasi menggunakan Stack dengan prinsip LIFO (Last In First Out).

### 6.1 Cara Kerja

1. Memastikan vertex awal tersedia.
2. Membuat Stack dan penanda visited.
3. Menandai vertex awal sebagai visited.
4. Memasukkan vertex awal ke Stack.
5. Mengambil vertex dari bagian atas Stack.
6. Memasukkan vertex ke hasil traversal.
7. Memeriksa tetangga dalam urutan terbalik.
8. Jika tetangga belum dikunjungi, tandai sebagai visited dan masukkan ke Stack.
9. Mengulangi proses sampai Stack kosong.

Vertex ditandai sebagai visited ketika dimasukkan ke Stack untuk menghindari penambahan vertex yang sama secara berulang.

### 6.2 Pseudocode

```text
DFS(Graph, start):

    jika start tidak ditemukan:
        kembalikan hasil kosong

    buat Stack
    buat visited

    tandai start sebagai visited
    masukkan start ke Stack

    selama Stack tidak kosong:

        current = keluarkan elemen atas Stack

        masukkan current ke hasil traversal

        untuk setiap tetangga dalam urutan terbalik:

            jika tetangga belum dikunjungi:

                tandai tetangga sebagai visited

                masukkan tetangga ke Stack

    kembalikan hasil traversal
```

Tetangga dimasukkan ke Stack dalam urutan terbalik agar vertex dengan urutan `caseId` terkecil diproses terlebih dahulu.

### 6.3 Kompleksitas

| Jenis | Kompleksitas |
|---|---|
| Waktu | \(O(V+E)\) |
| Ruang | \(O(V)\) |

### 6.4 Karakteristik DFS

- Menggunakan Stack.
- Menelusuri jalur sedalam mungkin.
- Menggunakan penanda visited untuk menghindari kunjungan berulang.
- Mengunjungi seluruh vertex yang dapat dijangkau dari vertex awal.

## 7. Disjoint Set

Disjoint Set digunakan dalam algoritma Kruskal untuk mengetahui apakah dua vertex sudah berada dalam komponen yang sama.

Struktur ini memiliki operasi:

| Operasi | Fungsi |
|---|---|
| `find` | Mencari perwakilan kelompok |
| `union` | Menggabungkan dua kelompok |
| `connected` | Memeriksa apakah dua elemen sudah terhubung |

Implementasi menggunakan dua optimasi:

- **Path Compression:** memperpendek jalur menuju root ketika operasi find dilakukan.
- **Union by Size:** menggabungkan kelompok yang lebih kecil ke kelompok yang lebih besar.

### 7.1 Pseudocode Find

```text
FIND(x):

    jika parent[x] != x:

        parent[x] = FIND(parent[x])

    kembalikan parent[x]
```

### 7.2 Pseudocode Union

```text
UNION(a, b):

    rootA = FIND(a)
    rootB = FIND(b)

    jika rootA == rootB:

        kembalikan false

    jika size[rootA] < size[rootB]:

        tukar rootA dan rootB

    parent[rootB] = rootA

    size[rootA] = size[rootA] + size[rootB]

    jumlahKomponen = jumlahKomponen - 1

    kembalikan true
```

### 7.3 Kompleksitas

Dengan Path Compression dan Union by Size, kompleksitas amortisasi operasi mendekati:

\[
O(\alpha(V))
\]

Keterangan:

- \(\alpha(V)\) merupakan fungsi inverse Ackermann.
- Dalam praktik, pertumbuhan fungsi tersebut sangat lambat.

## 8. Algoritma Kruskal

Kruskal digunakan untuk mencari Minimum Spanning Tree apabila Graph terhubung.

Jika Graph tidak terhubung, algoritma menghasilkan Minimum Spanning Forest.

Minimum Spanning Forest merupakan kumpulan spanning tree yang mencakup seluruh komponen Graph dengan total bobot minimum.

### 8.1 Langkah Algoritma

1. Ambil seluruh edge Graph.
2. Urutkan edge berdasarkan bobot terkecil.
3. Jika bobot sama, gunakan urutan identitas endpoint sebagai pembanding deterministik.
4. Periksa edge satu per satu.
5. Gunakan Disjoint Set untuk memeriksa apakah edge membentuk siklus.
6. Pilih edge apabila kedua vertex belum berada dalam komponen yang sama.
7. Gabungkan kedua komponen menggunakan operasi union.
8. Tolak edge apabila akan membentuk siklus.
9. Hentikan ketika seluruh edge sudah diperiksa atau jumlah edge terpilih mencapai target maksimum.

### 8.2 Pseudocode

```text
KRUSKAL(Graph):

    urutkan seluruh edge berdasarkan:
        1. bobot terkecil
        2. identitas endpoint

    buat Disjoint Set untuk seluruh vertex

    buat hasil kosong
    buat daftar edge ditolak

    untuk setiap edge:

        u = vertex sumber
        v = vertex tujuan

        jika FIND(u) tidak sama dengan FIND(v):

            tambahkan edge ke hasil

            UNION(u, v)

        selain itu:

            tolak edge karena membentuk siklus

    kembalikan hasil, edge ditolak,
    total bobot, dan jumlah komponen
```

### 8.3 Kompleksitas

| Proses | Kompleksitas |
|---|---|
| Pengurutan edge | \(O(E\log E)\) |
| Operasi Disjoint Set | \(O(E\alpha(V))\) |
| Kompleksitas keseluruhan | \(O(E\log E)\) |

### 8.4 Validasi Minimum Spanning Forest

Untuk Graph dengan:

- V = jumlah vertex.
- k = jumlah komponen terhubung.

Jumlah edge terpilih pada Minimum Spanning Forest adalah:

\[
E_{MSF}=V-k
\]

Jika Graph terhubung, maka \(k=1\), sehingga:

\[
E_{MST}=V-1
\]

Jika Graph tidak terhubung, setiap komponen memiliki spanning tree masing-masing.

## 9. Hasil Pengujian Dataset Asli

Pengujian dilakukan menggunakan dataset asli yang berisi 50 putusan perkara.

### 9.1 Informasi Graph

| Informasi | Hasil |
|---|---:|
| Jumlah data putusan | 50 |
| Jumlah vertex | 50 |
| Jumlah edge | 154 |
| Invariant Graph | true |

### 9.2 Hasil Kruskal

| Informasi | Hasil |
|---|---:|
| Jumlah vertex | 50 |
| Jumlah edge awal | 154 |
| Edge terpilih | 33 |
| Edge ditolak | 121 |
| Jumlah komponen | 17 |
| Total bobot | 209.0 |

### 9.3 Validasi Minimum Spanning Forest

Rumus:

\[
E=V-k
\]

Substitusi:

\[
E=50-17
\]

\[
E=33
\]

Hasil program menghasilkan 33 edge terpilih sehingga sesuai dengan rumus jumlah edge Minimum Spanning Forest.

Selain itu:

\[
33+121=154
\]

Seluruh edge telah dikategorikan menjadi edge terpilih dan edge ditolak.

### 9.4 Hasil Traversal BFS dan DFS

Berdasarkan pengujian dengan vertex awal `PNBJB-001`:

| Urutan | BFS | DFS |
|---:|---|---|
| 1 | PNBJB-001 | PNBJB-001 |
| 2 | PNBJB-012 | PNBJB-012 |
| 3 | PNBJB-021 | PNBJB-021 |
| 4 | PNBJB-025 | PNBJB-025 |

Ringkasan:

| Informasi | Hasil |
|---|---:|
| Vertex awal | PNBJB-001 |
| Vertex dikunjungi | 4 |
| Vertex tidak terjangkau | 46 |
| Total vertex | 50 |

Kedua algoritma mengunjungi empat vertex pada komponen yang dapat dijangkau dari titik awal tersebut.

## 10. Analisis Hasil

### 10.1 Graph

Graph berhasil merepresentasikan hubungan antarputusan menggunakan undirected weighted graph.

Setiap putusan memiliki satu vertex dan hubungan antarputusan disimpan melalui adjacency list.

### 10.2 BFS dan DFS

BFS dan DFS berhasil melakukan traversal pada komponen Graph yang terhubung.

BFS menggunakan Queue untuk penelusuran melebar, sedangkan DFS menggunakan Stack untuk penelusuran mendalam.

Keduanya menggunakan penanda visited untuk mencegah kunjungan berulang.

### 10.3 Kruskal

Kruskal berhasil menghasilkan Minimum Spanning Forest dengan bantuan Disjoint Set.

Dari 154 edge awal, sebanyak 33 edge dipilih dan 121 edge ditolak.

Sebanyak 17 komponen terbentuk, sehingga hasilnya merupakan Minimum Spanning Forest, bukan satu Minimum Spanning Tree untuk seluruh Graph.

## 11. Kesimpulan

Implementasi Graph berhasil merepresentasikan hubungan antarputusan menggunakan undirected weighted graph.

Graph menggunakan array untuk menyimpan vertex dan adjacency list berbasis linked node untuk menyimpan hubungan antarvertex.

BFS dan DFS berhasil melakukan traversal pada komponen yang terhubung menggunakan struktur Queue dan Stack.

Kruskal berhasil menghasilkan Minimum Spanning Forest dengan 33 edge terpilih dari 50 vertex yang terbagi menjadi 17 komponen.

Hasil pengujian dataset asli menunjukkan bahwa struktur Graph memenuhi invariant dan jumlah edge Minimum Spanning Forest sesuai dengan rumus:

\[
E_{MSF}=V-k
\]

Dengan demikian, implementasi Graph, BFS, DFS, Disjoint Set, dan Kruskal telah didokumentasikan sesuai rancangan algoritma yang digunakan pada aplikasi Pengadilan Negeri Banjarbaru.