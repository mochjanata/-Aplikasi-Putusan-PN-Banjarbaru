# AI USAGE DOCUMENTATION

## 1. Informasi Proyek

**Nama Proyek:** Aplikasi Putusan PN Banjarbaru

**Mata Kuliah:** Struktur Data

**Semester:** Ganjil 2026/2027

**Repository GitHub:**

https://github.com/mochjanata/-Aplikasi-Putusan-PN-Banjarbaru

Dokumen ini menjelaskan penggunaan Artificial Intelligence (AI) sebagai alat bantu selama proses pengembangan proyek Aplikasi Putusan PN Banjarbaru, mulai dari pengembangan UTS hingga UAS.

Penggunaan AI dilakukan secara transparan untuk mendukung pembelajaran, pemrograman, debugging, pengujian, analisis algoritma, dan penyusunan dokumentasi.

## 2. AI Tools Used

Kelompok menggunakan:

| No. | AI Tool | Pengembang | Tujuan Penggunaan |
|---|---|---|---|
| 1 | ChatGPT | OpenAI | Konsultasi konsep, referensi implementasi Java, debugging, analisis algoritma, dan dokumentasi |

AI digunakan sebagai alat bantu. Setiap hasil yang diperoleh perlu diperiksa dan disesuaikan dengan implementasi aktual proyek.

## 3. Purpose of AI Usage

AI digunakan untuk mendukung kegiatan berikut:

- Memahami konsep struktur data dan algoritma.
- Mendapatkan referensi implementasi program menggunakan Java.
- Menganalisis kesalahan sintaks dan kompilasi.
- Membantu memahami permasalahan integrasi struktur data.
- Menyusun ide dan skenario pengujian.
- Memahami kompleksitas waktu dan ruang algoritma.
- Membantu menganalisis hasil pengujian dan eksperimen performa.
- Menyusun dan memperbaiki dokumentasi teknis.
- Membantu memahami penggunaan Git dan GitHub.

## 4. Scope of AI Usage

### 4.1 Programming Assistance

AI digunakan sebagai referensi selama pengembangan program.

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

AI juga digunakan untuk membantu memahami kompleksitas waktu dan ruang dari algoritma yang digunakan.

### 4.2 Debugging and Problem Solving

AI membantu menganalisis permasalahan teknis selama pengembangan, antara lain:

- Kesalahan sintaks dan kompilasi Java.
- Masalah pembacaan file CSV.
- Kesalahan integrasi antarstruktur data.
- Validasi invariant pada struktur data.
- Pemeriksaan hubungan vertex dan edge.
- Pengujian traversal BFS dan DFS.
- Pemeriksaan hasil algoritma Kruskal.
- Analisis permasalahan eksperimen performa.

Saran perbaikan dari AI diperiksa dan disesuaikan dengan kebutuhan aplikasi sebelum diterapkan.

### 4.3 Testing Assistance

AI membantu memberikan referensi penyusunan skenario pengujian untuk memastikan implementasi berjalan sesuai kebutuhan.

Pengujian mencakup:

- Unit test Binary Tree, BST, dan AVL Tree.
- Pengujian Graph.
- Pengujian BFS dan DFS.
- Pengujian Disjoint Set.
- Pengujian Kruskal.
- Pengujian integrasi Graph dengan dataset.
- Pengujian perubahan data melalui operasi tambah dan hapus.
- Eksperimen performa menggunakan 10, 25, dan 50 data putusan.

Pengujian dilakukan menggunakan JUnit melalui IntelliJ IDEA.

### 4.4 Documentation Assistance

AI membantu menyusun dan memperbaiki dokumentasi proyek, meliputi:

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

## 5. Detailed AI Usage Records

Bagian ini mencatat aktivitas penggunaan AI secara lebih terperinci sesuai ketentuan Panduan UAS.

Setiap aktivitas dicatat berdasarkan tanggal penggunaan, anggota yang menggunakan AI, tujuan, ringkasan prompt, hasil yang diadopsi, perubahan yang dilakukan, dan cara verifikasi.

### 5.1 Programming Assistance

| Komponen | Keterangan |
|---|---|
| Tanggal | [Isi tanggal penggunaan sebenarnya] |
| Anggota | [Isi anggota yang menggunakan AI] |
| Alat | ChatGPT (OpenAI) |
| Tujuan | Mendapatkan referensi implementasi dan memahami struktur data Java |
| Ringkasan prompt | Meminta penjelasan dan referensi implementasi struktur data seperti Binary Tree, BST, AVL Tree, dan Graph. |
| Bagian yang diadopsi | Penjelasan algoritma, pseudocode, dan referensi implementasi yang relevan. |
| Perubahan oleh anggota | Menyesuaikan implementasi dengan class, package, interface, dan kebutuhan proyek. |
| Verifikasi | Menjalankan program dan unit test menggunakan JUnit di IntelliJ IDEA. |

### 5.2 Debugging and Problem Solving

| Komponen | Keterangan |
|---|---|
| Tanggal | [Isi tanggal penggunaan sebenarnya] |
| Anggota | [Isi anggota yang menggunakan AI] |
| Alat | ChatGPT (OpenAI) |
| Tujuan | Menganalisis kesalahan program dan memperbaiki implementasi. |
| Ringkasan prompt | Meminta analisis terhadap pesan error, kesalahan logika, masalah CSV, serta integrasi struktur data. |
| Bagian yang diadopsi | Penjelasan penyebab kesalahan dan alternatif perbaikan kode. |
| Perubahan oleh anggota | Memeriksa, menyesuaikan, dan menerapkan perbaikan berdasarkan kondisi kode proyek. |
| Verifikasi | Melakukan kompilasi, menjalankan aplikasi, dan memeriksa hasil pengujian. |

### 5.3 Testing Assistance

| Komponen | Keterangan |
|---|---|
| Tanggal | [Isi tanggal penggunaan sebenarnya] |
| Anggota | [Isi anggota yang menggunakan AI] |
| Alat | ChatGPT (OpenAI) |
| Tujuan | Membantu menyusun skenario pengujian struktur data dan algoritma. |
| Ringkasan prompt | Meminta ide test untuk operasi insert, delete, search, traversal, invariant, BFS, DFS, Disjoint Set, dan Kruskal. |
| Bagian yang diadopsi | Ide skenario pengujian, kasus khusus, dan pemeriksaan hasil algoritma. |
| Perubahan oleh anggota | Menyesuaikan skenario dengan method dan struktur data yang benar-benar tersedia. |
| Verifikasi | Menjalankan unit test dan integration test menggunakan JUnit. |

### 5.4 Graph and Algorithm Analysis

| Komponen | Keterangan |
|---|---|
| Tanggal | [Isi tanggal penggunaan sebenarnya] |
| Anggota | [Isi anggota yang menggunakan AI] |
| Alat | ChatGPT (OpenAI) |
| Tujuan | Memahami dan menganalisis algoritma Graph, BFS, DFS, Disjoint Set, dan Kruskal. |
| Ringkasan prompt | Meminta penjelasan langkah algoritma, pseudocode, kompleksitas, serta validasi hasil Minimum Spanning Forest. |
| Bagian yang diadopsi | Penjelasan konsep, referensi pseudocode, dan metode analisis kompleksitas. |
| Perubahan oleh anggota | Menyesuaikan penjelasan dengan implementasi aktual, termasuk aturan pembentukan edge dan bobot Graph. |
| Verifikasi | Membandingkan hasil program dengan trace manual, hasil pengujian, invariant Graph, dan rumus V - k. |

### 5.5 Documentation Assistance

| Komponen | Keterangan |
|---|---|
| Tanggal | [Isi tanggal penggunaan sebenarnya] |
| Anggota | [Isi anggota yang menggunakan AI] |
| Alat | ChatGPT (OpenAI) |
| Tujuan | Membantu menyusun dan memperbaiki dokumentasi repository. |
| Ringkasan prompt | Meminta pemeriksaan struktur, kelengkapan, konsistensi, dan perbaikan dokumentasi proyek. |
| Bagian yang diadopsi | Saran struktur dokumen, penjelasan teknis, dan penyusunan ulang kalimat. |
| Perubahan oleh anggota | Menyesuaikan isi dokumen dengan struktur folder, implementasi, hasil pengujian, dan riwayat repository. |
| Verifikasi | Memeriksa file dokumentasi di IntelliJ IDEA dan membandingkannya dengan implementasi proyek. |

## 6. Summary of AI-Assisted Activities

| No. | Aktivitas | Bentuk Bantuan AI | Verifikasi |
|---|---|---|---|
| 1 | Struktur data linear | Referensi implementasi Linked List dan Stack | Pemeriksaan kode dan pengujian |
| 2 | Struktur data Tree | Referensi Binary Tree, BST, dan AVL | JUnit |
| 3 | Pengembangan Graph | Referensi Graph dan Adjacency List | GraphTest |
| 4 | BFS dan DFS | Penjelasan algoritma dan pseudocode | BFSTest dan DFSTest |
| 5 | Kruskal | Referensi Disjoint Set dan MST/MSF | KruskalTest |
| 6 | Integrasi dataset | Bantuan analisis integrasi data | GraphIntegrationTest |
| 7 | Pengujian perubahan Graph | Referensi penyusunan skenario pengujian | GraphMutationIntegrationTest |
| 8 | Eksperimen performa | Referensi analisis kompleksitas dan pengukuran | GraphPerformanceExperiment |
| 9 | Dokumentasi | Penyusunan dan perbaikan dokumen | Pemeriksaan repository |

## 7. AI Output Verification

Hasil yang diberikan AI tidak langsung digunakan tanpa pemeriksaan dan penyesuaian.

Anggota kelompok melakukan langkah verifikasi berikut:

1. Memeriksa kode yang diperoleh dari AI sebelum diterapkan.
2. Menyesuaikan kode dengan struktur package, class, dan kebutuhan aplikasi.
3. Menjalankan program melalui IntelliJ IDEA.
4. Melakukan unit testing dan integration testing menggunakan JUnit.
5. Memeriksa hasil keluaran program.
6. Memastikan struktur data memenuhi invariant yang telah ditentukan.
7. Memeriksa hasil pembentukan Graph menggunakan dataset proyek.
8. Membandingkan jumlah edge Minimum Spanning Forest dengan rumus `V - k`.
9. Memeriksa hasil eksperimen performa berdasarkan pengukuran aktual.
10. Memeriksa kesesuaian dokumentasi dengan kode dan hasil pengujian.

Dataset putusan diperiksa berdasarkan dokumen dan sumber aslinya. AI tidak dijadikan sumber utama untuk menentukan kebenaran informasi putusan pengadilan.

## 8. Limitations of AI Usage

AI digunakan sebagai alat bantu pembelajaran dan pengembangan, sehingga memiliki keterbatasan.

AI tidak menggantikan:

- Pemahaman konsep oleh anggota kelompok.
- Analisis kebutuhan aplikasi.
- Pemeriksaan kebenaran dataset.
- Pengujian kode program secara langsung.
- Pengambilan keputusan teknis.
- Pemeriksaan kesesuaian hasil implementasi.
- Tanggung jawab terhadap hasil akhir proyek.

Setiap saran, kode, dan informasi yang diberikan AI harus diperiksa serta disesuaikan dengan kebutuhan proyek sebelum digunakan.

## 9. Responsibility Statement

Seluruh anggota kelompok bertanggung jawab terhadap pengembangan dan hasil akhir proyek Aplikasi Putusan PN Banjarbaru.

Penggunaan AI dilakukan secara transparan sebagai bentuk dukungan dalam proses pembelajaran, pemrograman, debugging, pengujian, analisis algoritma, dan penyusunan dokumentasi.

Keputusan akhir mengenai implementasi program, validasi dataset, pengujian, serta dokumentasi tetap menjadi tanggung jawab anggota kelompok.

AI berperan sebagai alat bantu, sedangkan pemahaman, pemeriksaan, dan pertanggungjawaban hasil proyek dilakukan oleh anggota kelompok.