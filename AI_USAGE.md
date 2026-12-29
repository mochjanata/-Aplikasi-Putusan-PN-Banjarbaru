# AI Usage Documentation

## 1. AI Tools Used

Kelompok menggunakan **ChatGPT (OpenAI)** sebagai alat bantu selama proses pengembangan proyek Aplikasi Putusan PN Banjarbaru.

AI digunakan untuk mendukung proses pembelajaran konsep struktur data dan algoritma, memberikan referensi implementasi program, membantu menganalisis kesalahan kode, menyusun skenario pengujian, serta membantu penyusunan dokumentasi proyek.

Penggunaan AI dilakukan sebagai pendukung proses pengembangan, bukan sebagai pengganti pemahaman dan tanggung jawab anggota kelompok.

## 2. Purpose of AI Usage

AI digunakan untuk membantu beberapa kegiatan berikut:

- Memahami konsep struktur data dan algoritma.
- Mendapatkan referensi implementasi program menggunakan Java.
- Menganalisis dan memperbaiki kesalahan kode.
- Membantu menyusun skenario pengujian.
- Memahami kompleksitas waktu dan ruang algoritma.
- Membantu menganalisis hasil pengujian.
- Menyusun dan memperbaiki dokumentasi teknis.
- Membantu memahami penggunaan Git dan GitHub dalam pengelolaan proyek.

## 3. Scope of AI Usage

### 3.1 Programming Assistance

AI digunakan sebagai referensi dalam proses pengembangan program, meliputi:

**Pengembangan UTS:**

- Generic Singly Linked List.
- Generic Stack.
- Pengelolaan data putusan.
- Import dan validasi dataset CSV.
- Fitur pencarian dan filter data.
- Statistik dan agregasi data.
- Pengurutan data putusan.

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
- Algoritma Kruskal untuk Minimum Spanning Tree (MST) dan Minimum Spanning Forest (MSF).

AI juga membantu memberikan referensi mengenai analisis kompleksitas waktu dan ruang dari algoritma yang digunakan.

### 3.2 Debugging and Problem Solving

AI digunakan untuk membantu menganalisis permasalahan teknis selama pengembangan aplikasi, seperti:

- Kesalahan sintaks dan kompilasi Java.
- Masalah pembacaan file CSV.
- Kesalahan integrasi antarstruktur data.
- Validasi invariant pada struktur data.
- Pemeriksaan hubungan vertex dan edge.
- Pengujian traversal BFS dan DFS.
- Pemeriksaan hasil algoritma Kruskal.
- Analisis permasalahan dalam eksperimen performa.

Saran perbaikan dari AI diperiksa dan disesuaikan dengan implementasi proyek. Program kemudian dijalankan melalui IntelliJ IDEA untuk memastikan perbaikan berjalan sesuai kebutuhan.

### 3.3 Testing Assistance

AI membantu memberikan ide dan referensi penyusunan skenario pengujian untuk memastikan implementasi program berjalan sesuai kebutuhan.

Pengujian mencakup:

- Unit test Binary Tree, BST, dan AVL Tree.
- Pengujian Graph.
- Pengujian BFS dan DFS.
- Pengujian Disjoint Set.
- Pengujian Kruskal.
- Pengujian integrasi Graph dengan dataset.
- Pengujian perubahan struktur Graph melalui operasi penambahan dan penghapusan data atau hubungan.
- Eksperimen performa menggunakan 10, 25, dan 50 data putusan.

Pengujian dilakukan menggunakan JUnit melalui lingkungan pengembangan IntelliJ IDEA.

### 3.4 Documentation Assistance

AI digunakan sebagai alat bantu dalam penyusunan dan perbaikan dokumentasi proyek, meliputi:

- `README.md`
- `CONTRIBUTIONS.md`
- `AI_USAGE.md`
- Dokumentasi algoritma Graph.
- Dokumentasi arsitektur Graph.
- Architecture Decision Records (ADR).
- Dokumentasi eksperimen performa.
- Dokumentasi simulasi algoritma.
- Penjelasan kompleksitas algoritma.
- Panduan penggunaan Git dan GitHub.

Dokumentasi akhir disesuaikan dengan struktur dan implementasi aktual pada repository proyek.

## 4. Summary of AI-Assisted Activities

| No. | Aktivitas | Bentuk Bantuan AI | Verifikasi |
|---|---|---|---|
| 1 | Pengembangan struktur data | Referensi implementasi Java | Unit testing |
| 2 | Pengembangan Tree | Referensi Binary Tree, BST, dan AVL | JUnit |
| 3 | Pengembangan Graph | Referensi Graph dan Adjacency List | GraphTest |
| 4 | Implementasi BFS dan DFS | Penjelasan algoritma dan referensi implementasi | BFSTest dan DFSTest |
| 5 | Implementasi Kruskal | Referensi Disjoint Set dan MST/MSF | KruskalTest |
| 6 | Integrasi dataset | Bantuan analisis integrasi data | GraphIntegrationTest |
| 7 | Pengujian perubahan Graph | Bantuan penyusunan skenario pengujian | GraphMutationIntegrationTest |
| 8 | Eksperimen performa | Referensi metode pengukuran dan analisis kompleksitas | GraphPerformanceExperiment |
| 9 | Dokumentasi proyek | Penyusunan dan perbaikan dokumentasi | Pemeriksaan repository |

## 5. AI Output Verification

Hasil yang diberikan AI tidak langsung digunakan tanpa pemeriksaan dan penyesuaian.

Anggota kelompok melakukan beberapa langkah verifikasi berikut:

1. Memeriksa kode yang diperoleh dari AI sebelum diterapkan ke dalam proyek.
2. Menyesuaikan kode dengan struktur package, class, dan kebutuhan aplikasi.
3. Menjalankan program melalui IntelliJ IDEA.
4. Melakukan unit testing dan integration testing menggunakan JUnit.
5. Memeriksa hasil keluaran program.
6. Memastikan struktur data memenuhi invariant yang telah ditentukan.
7. Memeriksa hasil pembentukan Graph menggunakan dataset proyek.
8. Membandingkan jumlah edge Minimum Spanning Forest dengan rumus `V - k`.
9. Memeriksa hasil eksperimen performa berdasarkan pengukuran yang dilakukan.

Dataset putusan diperiksa berdasarkan dokumen dan sumber aslinya. AI tidak dijadikan sumber utama untuk menentukan kebenaran informasi putusan pengadilan.

Hasil akhir implementasi dan dokumentasi disesuaikan dengan kondisi aktual proyek.

## 6. Limitations of AI Usage

AI digunakan sebagai alat bantu pembelajaran dan pengembangan, sehingga memiliki beberapa keterbatasan.

AI tidak menggantikan:

- Pemahaman konsep oleh anggota kelompok.
- Analisis kebutuhan aplikasi.
- Pemeriksaan kebenaran dataset.
- Pengujian kode program secara langsung.
- Pengambilan keputusan teknis.
- Pemeriksaan kesesuaian hasil implementasi.
- Tanggung jawab terhadap hasil akhir proyek.

Setiap saran, kode, dan informasi yang diberikan AI harus diperiksa serta disesuaikan dengan kebutuhan proyek sebelum digunakan.

## 7. Responsibility Statement

Seluruh anggota kelompok bertanggung jawab terhadap pengembangan dan hasil akhir proyek Aplikasi Putusan PN Banjarbaru.

Penggunaan AI dilakukan secara transparan sebagai bentuk dukungan dalam proses pembelajaran, pemrograman, debugging, pengujian, dan penyusunan dokumentasi.

Keputusan akhir mengenai implementasi program, validasi dataset, pengujian, serta dokumentasi tetap menjadi tanggung jawab anggota kelompok.

AI berperan sebagai alat bantu, sedangkan pemahaman, pemeriksaan, dan pertanggungjawaban hasil proyek dilakukan oleh anggota kelompok.