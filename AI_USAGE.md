# AI Usage Documentation

## 1. AI Tools Used

Kelompok menggunakan **ChatGPT (OpenAI)** sebagai alat bantu selama proses pengembangan proyek Aplikasi Putusan PN Banjarbaru.

AI digunakan untuk membantu pembelajaran konsep, memberikan referensi implementasi, menganalisis kesalahan program, dan menyusun dokumentasi proyek.

## 2. Purpose of AI Usage

AI digunakan untuk mendukung proses:

- Memahami konsep struktur data dan algoritma.
- Membantu pengembangan program Java.
- Menganalisis dan memperbaiki kesalahan kode.
- Menyusun skenario pengujian.
- Memahami hasil eksperimen performa.
- Menyusun dokumentasi teknis dan dokumentasi repository.

## 3. Scope of AI Usage

### 3.1 Programming Assistance

AI digunakan sebagai referensi dalam pengembangan program, meliputi:

**Pengembangan UTS:**
- Generic Singly Linked List.
- Generic Stack.
- Pengelolaan data putusan.
- Import dan validasi dataset CSV.
- Fitur pencarian, filter, statistik, dan pengurutan.

**Pengembangan UAS:**
- Binary Tree.
- Binary Search Tree (BST).
- AVL Tree.
- Integrasi struktur data Tree dengan PutusanService.
- Graph menggunakan Adjacency List.
- Implementasi Vertex dan Edge.
- GraphBuilder untuk membentuk hubungan antarputusan.
- Breadth-First Search (BFS).
- Depth-First Search (DFS).
- Disjoint Set.
- Algoritma Kruskal untuk Minimum Spanning Tree dan Minimum Spanning Forest.

AI juga membantu memberikan referensi mengenai kompleksitas waktu dan ruang dari algoritma yang digunakan.

### 3.2 Debugging and Problem Solving

AI digunakan untuk membantu menganalisis dan menyelesaikan masalah teknis, seperti:

- Kesalahan sintaks dan kompilasi Java.
- Masalah pembacaan file CSV.
- Kesalahan integrasi struktur data.
- Validasi invariant pada struktur data.
- Pemeriksaan hubungan vertex dan edge.
- Pengujian traversal BFS dan DFS.
- Pemeriksaan hasil algoritma Kruskal.
- Kesalahan pada implementasi eksperimen performa.

Perbaikan kode dilakukan dengan memperhatikan pesan error dan hasil pengujian di IntelliJ IDEA.

### 3.3 Testing Assistance

AI membantu menyusun ide dan skenario pengujian untuk memastikan implementasi berjalan sesuai kebutuhan.

Pengujian mencakup:

- Unit test Binary Tree, BST, dan AVL Tree.
- Pengujian Graph.
- Pengujian BFS dan DFS.
- Pengujian Disjoint Set.
- Pengujian Kruskal.
- Pengujian integrasi Graph dengan dataset asli.
- Pengujian perubahan data melalui operasi tambah, hapus, dan pembaruan.
- Eksperimen performa pada 10, 25, dan 50 data putusan.

Hasil pengujian diperiksa menggunakan JUnit di IntelliJ IDEA.

### 3.4 Documentation Assistance

AI membantu menyusun dan memperbaiki dokumentasi proyek, meliputi:

- README.md.
- CONTRIBUTIONS.md.
- AI_USAGE.md.
- Dokumentasi algoritma Graph.
- Dokumentasi arsitektur Graph.
- Architecture Decision Records (ADR).
- Dokumentasi eksperimen performa.
- Penjelasan kompleksitas algoritma.
- Panduan penggunaan Git dan GitHub.

## 4. Summary of AI-Assisted Activities

| No. | Aktivitas | Bentuk Bantuan AI | Verifikasi |
|---|---|---|---|
| 1 | Pengembangan struktur data | Referensi implementasi Java | Unit test |
| 2 | Pengembangan Tree | Referensi Binary Tree, BST, dan AVL | JUnit |
| 3 | Pengembangan Graph | Referensi Graph dan Adjacency List | GraphTest |
| 4 | Implementasi BFS dan DFS | Penjelasan algoritma dan referensi kode | BFSTest dan DFSTest |
| 5 | Implementasi Kruskal | Referensi Disjoint Set dan MST/MSF | KruskalTest |
| 6 | Integrasi dataset | Bantuan analisis integrasi data | GraphIntegrationTest |
| 7 | Pengujian perubahan data | Penyusunan skenario Insert, Delete, dan Update | GraphMutationIntegrationTest |
| 8 | Eksperimen performa | Referensi metode pengukuran | GraphPerformanceExperiment |
| 9 | Dokumentasi | Penyusunan dan perbaikan isi dokumentasi | Pemeriksaan repository |

## 5. AI Output Verification

Hasil yang diberikan AI tidak langsung digunakan tanpa pemeriksaan.

Anggota kelompok melakukan beberapa langkah verifikasi:

1. Memeriksa kode sebelum diterapkan ke dalam proyek.
2. Menyesuaikan kode dengan struktur package dan class yang digunakan.
3. Menjalankan program melalui IntelliJ IDEA.
4. Melakukan unit testing dan integration testing menggunakan JUnit.
5. Memeriksa hasil keluaran program.
6. Memastikan struktur data memenuhi invariant.
7. Memeriksa hasil Graph menggunakan dataset asli.
8. Membandingkan hasil Minimum Spanning Forest dengan rumus V - k.
9. Memeriksa hasil eksperimen performa berdasarkan pengukuran aktual.

Dataset putusan diperiksa berdasarkan dokumen dan sumber aslinya. AI tidak dijadikan sumber utama untuk menentukan kebenaran data putusan.

## 6. Limitations of AI Usage

AI hanya digunakan sebagai alat bantu pembelajaran dan pengembangan.

AI tidak menggantikan:

- Pemahaman konsep oleh anggota kelompok.
- Analisis kebutuhan aplikasi.
- Pemeriksaan kebenaran dataset.
- Pengujian kode program.
- Pengambilan keputusan teknis.
- Tanggung jawab terhadap hasil akhir proyek.

Setiap implementasi perlu disesuaikan dengan kebutuhan dan kondisi aktual repository.

## 7. Responsibility Statement

Seluruh anggota kelompok bertanggung jawab atas kode program, struktur data, dataset, dokumentasi, pengujian, dan hasil akhir proyek.

Penggunaan AI dilakukan secara transparan sebagai bentuk dukungan dalam proses pembelajaran dan pengembangan Aplikasi Putusan PN Banjarbaru.

Keputusan akhir mengenai implementasi, validasi, dan hasil proyek tetap menjadi tanggung jawab anggota kelompok.