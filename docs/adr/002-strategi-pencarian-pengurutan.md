# ADR 002: Strategi Pencarian dan Pengurutan Data

- **Status:** Accepted
- **Tanggal:** 15 November 2026
- **Proyek:** Aplikasi Putusan PN Banjarbaru

## 1. Konteks

Aplikasi mengelola data putusan pengadilan yang membutuhkan fitur pencarian dan pengurutan agar pengguna dapat menemukan serta membandingkan informasi perkara dengan lebih mudah.

## 2. Keputusan

Kelompok menggunakan strategi berikut:

1. **Pencarian Linear (Linear Search)**
    - Digunakan untuk menelusuri data putusan.
    - Pemeriksaan dilakukan satu per satu mulai dari elemen pertama.
    - Pencarian berhenti ketika data yang sesuai ditemukan atau seluruh data telah diperiksa.

2. **Selection Sort**
    - Digunakan untuk mengurutkan data berdasarkan lama vonis.
    - Proses pengurutan dilakukan dengan mencari nilai yang sesuai pada bagian data yang belum terurut.
    - Data kemudian ditempatkan pada posisi yang seharusnya.

## 3. Alasan Pemilihan

Linear Search dipilih karena dapat diterapkan secara langsung pada struktur Generic Singly Linked List tanpa membutuhkan akses indeks secara langsung.

Selection Sort dipilih karena implementasinya sederhana dan sesuai untuk memahami proses pengurutan data dalam mata kuliah Struktur Data.

## 4. Konsekuensi

- Pencarian dilakukan dengan menelusuri elemen satu per satu.
- Kompleksitas waktu Linear Search pada kasus terburuk adalah O(n).
- Kompleksitas waktu Selection Sort adalah O(n²).
- Proses pengurutan lebih mudah dipahami dan sesuai untuk dataset berukuran relatif kecil.

## 5. Alternatif yang Dipertimbangkan

Binary Search tidak dipilih sebagai strategi utama karena membutuhkan data yang sudah terurut dan akses elemen yang lebih efisien berdasarkan indeks.

Algoritma pengurutan lain seperti Merge Sort dapat digunakan, tetapi Selection Sort dipilih sesuai kebutuhan implementasi dan pembelajaran proyek.