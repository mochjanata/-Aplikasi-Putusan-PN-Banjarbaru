# ADR 001: Pemilihan Struktur Data

- **Status:** Accepted
- **Tanggal:** 15 November 2026
- **Proyek:** Aplikasi Putusan PN Banjarbaru

## 1. Konteks

Aplikasi Putusan PN Banjarbaru membutuhkan struktur data untuk menyimpan dan mengelola kumpulan data putusan serta mencatat aktivitas pengguna.

Struktur data yang digunakan harus mendukung pengelolaan data secara dinamis dan mempermudah pencatatan riwayat aktivitas.

## 2. Keputusan

Kelompok memilih dua struktur data utama:

1. **Generic Singly Linked List**
    - Digunakan untuk menyimpan kumpulan objek Putusan.
    - Mendukung penambahan, penghapusan, dan penelusuran data.
    - Menggunakan node yang saling terhubung melalui referensi berikutnya.

2. **Generic Stack**
    - Digunakan untuk menyimpan riwayat aktivitas pengguna.
    - Menggunakan prinsip LIFO (Last In, First Out).
    - Aktivitas terbaru dapat diakses terlebih dahulu.

## 3. Alasan Pemilihan

Generic Singly Linked List dipilih karena memungkinkan pengelolaan kumpulan data secara dinamis tanpa harus menentukan kapasitas tetap sejak awal.

Generic Stack dipilih karena sesuai untuk kebutuhan pencatatan aktivitas yang mengutamakan akses terhadap aktivitas terakhir.

## 4. Konsekuensi

- Pengelolaan data putusan dilakukan melalui operasi linked list.
- Penelusuran data dilakukan secara berurutan.
- Riwayat aktivitas mengikuti prinsip LIFO.
- Implementasi struktur data membutuhkan pengelolaan node dan referensi secara tepat.

## 5. Alternatif yang Dipertimbangkan

Array dan ArrayList dapat digunakan untuk menyimpan data, tetapi kelompok memilih Generic Singly Linked List sebagai implementasi struktur data utama sesuai kebutuhan pembelajaran proyek.

Queue tidak dipilih untuk riwayat aktivitas karena kebutuhan aplikasi lebih sesuai dengan prinsip LIFO pada Stack.