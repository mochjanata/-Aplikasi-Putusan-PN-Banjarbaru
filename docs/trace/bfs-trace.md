# Breadth-First Search (BFS) Trace

## 1. Tujuan

Dokumen ini menjelaskan simulasi proses penelusuran Graph menggunakan algoritma Breadth-First Search (BFS).

BFS merupakan algoritma traversal yang mengunjungi vertex berdasarkan tingkat kedekatan dari vertex awal. Vertex yang berada pada tingkat terdekat akan dikunjungi terlebih dahulu sebelum melanjutkan ke tingkat berikutnya.

Implementasi BFS pada proyek ini menggunakan:
- Queue berbasis array untuk menyimpan vertex yang akan diproses.
- Array `visited` untuk menandai vertex yang sudah ditemukan.
- `IndexTable` untuk membantu pencarian indeks vertex berdasarkan ID.
- Adjacency list untuk mendapatkan daftar tetangga setiap vertex.

## 2. Graph yang Digunakan

Simulasi menggunakan tujuh vertex dengan ID F-01 sampai F-07.

### 2.1 Daftar Edge

| Vertex Awal | Vertex Tujuan |
|---|---|
| F-01 | F-02 |
| F-01 | F-03 |
| F-02 | F-04 |
| F-02 | F-05 |
| F-03 | F-06 |

Vertex F-07 tidak memiliki hubungan dengan vertex lainnya sehingga menjadi vertex terisolasi.

### 2.2 Ilustrasi Graph

```text
             F-01
            /    \
          F-02   F-03
          /  \     \
        F-04 F-05  F-06

        F-07 (terisolasi)
```

## 3. Prinsip Kerja BFS

BFS menggunakan prinsip Queue, yaitu First In First Out (FIFO). Vertex yang pertama masuk ke dalam Queue akan menjadi vertex pertama yang diproses.

Tahapan BFS:

1. Memasukkan vertex awal ke dalam Queue.
2. Menandai vertex awal sebagai sudah dikunjungi.
3. Mengambil vertex paling depan dari Queue.
4. Memeriksa seluruh tetangga vertex tersebut.
5. Memasukkan tetangga yang belum dikunjungi ke dalam Queue.
6. Menandai vertex sebagai dikunjungi ketika dimasukkan ke Queue.
7. Mengulangi proses sampai Queue kosong.

Penandaan dilakukan ketika vertex dimasukkan ke Queue agar vertex yang sama tidak dimasukkan berulang kali.

## 4. Simulasi Proses BFS

Vertex awal yang digunakan adalah **F-01**.

Urutan tetangga diproses berdasarkan urutan ID secara menaik.

Keterangan:
- Queue: daftar vertex yang menunggu untuk diproses.
- Visited: daftar vertex yang sudah ditemukan.
- Proses: vertex yang sedang dikeluarkan dari Queue.

### 4.1 Tabel Penelusuran

| Langkah | Proses | Queue Setelah Proses | Visited |
|---|---|---|---|
| 0 | Inisialisasi | F-01 | F-01 |
| 1 | F-01 | F-02, F-03 | F-01, F-02, F-03 |
| 2 | F-02 | F-03, F-04, F-05 | F-01, F-02, F-03, F-04, F-05 |
| 3 | F-03 | F-04, F-05, F-06 | F-01, F-02, F-03, F-04, F-05, F-06 |
| 4 | F-04 | F-05, F-06 | F-01, F-02, F-03, F-04, F-05, F-06 |
| 5 | F-05 | F-06 | F-01, F-02, F-03, F-04, F-05, F-06 |
| 6 | F-06 | Kosong | F-01, F-02, F-03, F-04, F-05, F-06 |

Setelah langkah terakhir, Queue kosong sehingga proses BFS berhenti.

### 4.2 Penjelasan Setiap Langkah

**Langkah 0 – Inisialisasi**

Vertex awal F-01 dimasukkan ke Queue dan langsung ditandai sebagai visited.

**Langkah 1 – Memproses F-01**

F-01 memiliki dua tetangga, yaitu F-02 dan F-03. Keduanya dimasukkan ke Queue dan ditandai sebagai visited.

**Langkah 2 – Memproses F-02**

F-02 memiliki tetangga F-01, F-04, dan F-05. F-01 sudah dikunjungi sehingga dilewati. F-04 dan F-05 dimasukkan ke Queue.

**Langkah 3 – Memproses F-03**

F-03 memiliki tetangga F-01 dan F-06. F-01 sudah dikunjungi sehingga dilewati. F-06 dimasukkan ke Queue.

**Langkah 4 – Memproses F-04**

F-04 tidak memiliki tetangga baru yang belum dikunjungi. Queue dilanjutkan ke F-05.

**Langkah 5 – Memproses F-05**

F-05 tidak memiliki tetangga baru yang belum dikunjungi. Queue dilanjutkan ke F-06.

**Langkah 6 – Memproses F-06**

F-06 tidak memiliki tetangga baru yang belum dikunjungi. Queue menjadi kosong sehingga proses BFS selesai.

## 5. Hasil Penelusuran

Urutan vertex yang berhasil dikunjungi:

```text
F-01 → F-02 → F-03 → F-04 → F-05 → F-06
```

| Keterangan | Hasil |
|---|---:|
| Total vertex | 7 |
| Vertex dikunjungi | 6 |
| Vertex tidak terjangkau | 1 |
| Vertex awal | F-01 |
| Vertex terisolasi | F-07 |

Vertex F-07 tidak dikunjungi karena tidak memiliki hubungan dengan komponen Graph yang dimulai dari F-01.

## 6. Penelusuran dari Vertex Terisolasi

Apabila BFS dimulai dari F-07, hasilnya hanya:

```text
F-07
```

Hal tersebut terjadi karena F-07 tidak mempunyai tetangga yang dapat dijelajahi.

Dengan demikian, BFS hanya mengunjungi vertex yang berada dalam komponen terhubung dari vertex awal.

## 7. Kompleksitas Algoritma

Kompleksitas BFS:

- **Kompleksitas waktu:** O(V + E)
- **Kompleksitas ruang:** O(V)

Keterangan:
- V adalah jumlah vertex.
- E adalah jumlah edge.

Kompleksitas waktu berasal dari proses mengunjungi vertex dan memeriksa hubungan antarvertex. Queue dan array visited membutuhkan ruang tambahan yang sebanding dengan jumlah vertex.

## 8. Kesimpulan

Berdasarkan simulasi, algoritma Breadth-First Search berhasil menelusuri enam vertex yang terhubung dengan vertex awal F-01.

BFS mengunjungi vertex berdasarkan tingkat kedekatan menggunakan Queue dengan prinsip FIFO. Vertex F-07 tidak terjangkau karena berada pada komponen terpisah.

Implementasi BFS pada proyek ini membantu mengetahui keterhubungan data putusan dan memastikan setiap vertex yang dapat dijangkau hanya diproses satu kali.