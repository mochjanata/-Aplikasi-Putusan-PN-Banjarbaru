# ADR-002: Strategi Pencarian dan Pengurutan Data

- **Status:** Accepted
- **Tanggal:** 15 November 2026
- **Proyek:** Aplikasi Putusan PN Banjarbaru

## 1. Konteks

Aplikasi Putusan PN Banjarbaru mengelola data putusan pengadilan yang membutuhkan fitur pencarian dan pengurutan agar pengguna dapat menemukan serta membandingkan informasi perkara dengan lebih mudah.

Pencarian diperlukan untuk menemukan data berdasarkan informasi tertentu, sedangkan pengurutan digunakan untuk menyusun data berdasarkan atribut yang dipilih.

Strategi yang digunakan harus sesuai dengan struktur data utama aplikasi, yaitu Generic Singly Linked List.

## 2. Keputusan

Kelompok menggunakan dua strategi utama:

### 2.1 Linear Search

Linear Search digunakan untuk menelusuri data putusan berdasarkan kriteria pencarian.

Karakteristik:

- Pemeriksaan dilakukan satu per satu mulai dari elemen pertama.
- Setiap elemen dibandingkan dengan kriteria pencarian.
- Pencarian berhenti ketika data yang sesuai ditemukan atau seluruh data telah diperiksa.
- Tidak membutuhkan data yang sudah terurut.

Alasan pemilihan:

Linear Search dipilih karena dapat diterapkan secara langsung pada struktur Generic Singly Linked List tanpa membutuhkan akses indeks secara langsung.

Kompleksitas waktu:

- Best case: O(1).
- Average case: O(n).
- Worst case: O(n).

### 2.2 Selection Sort

Selection Sort digunakan untuk mengurutkan data putusan berdasarkan lama vonis.

Karakteristik:

- Membagi data menjadi bagian yang sudah terurut dan belum terurut.
- Mencari elemen dengan nilai terkecil atau terbesar pada bagian yang belum terurut.
- Menempatkan elemen terpilih pada posisi yang sesuai.
- Mengulangi proses sampai seluruh data tersusun.

Pengurutan dapat dilakukan secara ascending maupun descending sesuai kondisi perbandingan yang digunakan.

Alasan pemilihan:

Selection Sort dipilih karena implementasinya sederhana dan sesuai untuk memahami proses pengurutan data dalam mata kuliah Struktur Data.

Kompleksitas waktu:

- Best case: O(n²).
- Average case: O(n²).
- Worst case: O(n²).

## 3. Alasan Pemilihan

### 3.1 Linear Search

Linear Search dipilih karena struktur Generic Singly Linked List tidak menyediakan akses langsung ke elemen berdasarkan indeks.

Untuk menemukan suatu data, proses harus dilakukan dengan menelusuri node satu per satu.

Strategi ini sesuai untuk kebutuhan pencarian pada kumpulan data putusan yang dikelola aplikasi.

### 3.2 Selection Sort

Selection Sort dipilih karena memiliki mekanisme pengurutan yang mudah dipahami dan diterapkan.

Algoritma ini dapat digunakan untuk membandingkan nilai lama vonis dan menyusun data berdasarkan urutan yang ditentukan.

Selain itu, Selection Sort sesuai untuk penerapan konsep algoritma pengurutan pada dataset proyek.

## 4. Konsekuensi

### 4.1 Keuntungan

- Linear Search dapat digunakan tanpa mengharuskan data dalam keadaan terurut.
- Pencarian dapat diterapkan pada Generic Singly Linked List.
- Selection Sort memiliki proses pengurutan yang sederhana.
- Pengurutan dapat dilakukan berdasarkan lama vonis.
- Kedua algoritma dapat diimplementasikan tanpa bergantung pada metode pencarian dan pengurutan bawaan Java.

### 4.2 Keterbatasan

- Linear Search harus memeriksa elemen satu per satu pada kasus terburuk.
- Selection Sort membutuhkan perbandingan sebanyak O(n²).
- Selection Sort kurang efisien untuk dataset berukuran besar.
- Pengaksesan node pada Linked List membutuhkan penelusuran secara berurutan.
- Kinerja pencarian dan pengurutan bergantung pada jumlah data yang dikelola.

## 5. Alternatif yang Dipertimbangkan

### 5.1 Binary Search

Binary Search tidak dipilih sebagai strategi utama karena membutuhkan data yang sudah terurut dan lebih sesuai diterapkan pada struktur data yang mendukung akses elemen secara efisien berdasarkan indeks.

Generic Singly Linked List tidak menyediakan akses indeks langsung seperti array.

### 5.2 Merge Sort

Merge Sort dapat digunakan untuk mengurutkan data dengan kompleksitas waktu O(n log n).

Namun, kelompok memilih Selection Sort karena implementasinya lebih sederhana dan sesuai dengan kebutuhan pembelajaran serta penerapan algoritma pengurutan dalam proyek.

### 5.3 Insertion Sort

Insertion Sort juga dapat digunakan untuk mengurutkan data dengan cara menyisipkan elemen ke posisi yang sesuai pada bagian data yang sudah terurut.

Namun, Selection Sort dipilih sebagai algoritma pengurutan yang digunakan dalam keputusan ini.

## 6. Implementasi dalam Aplikasi

Strategi pencarian dan pengurutan diterapkan pada pengelolaan data putusan.

Linear Search digunakan untuk membantu pengguna menemukan data berdasarkan kriteria tertentu.

Selection Sort digunakan untuk mengurutkan data putusan berdasarkan lama vonis sehingga informasi dapat ditampilkan sesuai urutan yang diinginkan.

Kedua algoritma menjadi bagian dari fitur pengelolaan data pada aplikasi Putusan PN Banjarbaru.

## 7. Kesimpulan

Kelompok menetapkan Linear Search sebagai algoritma pencarian dan Selection Sort sebagai algoritma pengurutan data.

Linear Search dipilih karena dapat diterapkan secara langsung pada Generic Singly Linked List tanpa membutuhkan data terurut.

Selection Sort dipilih karena sederhana, mudah diterapkan, dan sesuai untuk mengurutkan data putusan berdasarkan lama vonis.

Keputusan ini mendukung kebutuhan pencarian dan pengurutan pada aplikasi sekaligus menerapkan konsep algoritma yang dipelajari dalam mata kuliah Struktur Data.