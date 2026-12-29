# ADR-001: Pemilihan Struktur Data

- **Status:** Accepted
- **Tanggal:** 15 November 2026
- **Proyek:** Aplikasi Putusan PN Banjarbaru

## 1. Konteks

Aplikasi Putusan PN Banjarbaru membutuhkan struktur data untuk menyimpan, mengelola, mencari, mengurutkan, dan menampilkan kumpulan data putusan perkara.

Selain itu, aplikasi membutuhkan struktur data untuk mencatat aktivitas pengguna serta mendukung penerapan berbagai algoritma dan metode pengelolaan data.

Struktur data yang digunakan harus mendukung pengelolaan data secara dinamis, menjaga konsistensi data, dan memungkinkan perbandingan karakteristik beberapa struktur data.

## 2. Keputusan

Kelompok memilih lima struktur data utama untuk pengelolaan data dan aktivitas aplikasi:

### 2.1 Generic Singly Linked List

Digunakan sebagai struktur data utama untuk menyimpan kumpulan objek `Putusan`.

Karakteristik:
- Menggunakan node yang saling terhubung melalui referensi `next`.
- Mendukung penambahan data di bagian awal dan akhir.
- Mendukung pengambilan data berdasarkan indeks melalui penelusuran.
- Mendukung penghapusan dan penelusuran data.
- Menggunakan pengelolaan node secara manual.

Alasan pemilihan:

Generic Singly Linked List dipilih karena memungkinkan pengelolaan kumpulan data secara dinamis tanpa harus menentukan kapasitas tetap sejak awal.

### 2.2 Generic Stack

Digunakan untuk menyimpan riwayat aktivitas pengguna.

Karakteristik:
- Menggunakan prinsip LIFO (Last In, First Out).
- Aktivitas terbaru berada pada posisi teratas.
- Mendukung operasi push, pop, peek, dan pemeriksaan kondisi kosong.

Alasan pemilihan:

Stack dipilih karena sesuai untuk pencatatan aktivitas yang mengutamakan akses terhadap aktivitas terakhir.

### 2.3 Binary Tree

Digunakan sebagai salah satu representasi data putusan dengan struktur pohon biner.

Karakteristik:
- Setiap node memiliki maksimal dua anak.
- Penyisipan dilakukan menggunakan pendekatan level-order.
- Mendukung traversal preorder, inorder, postorder, dan level-order.

Alasan pemilihan:

Binary Tree digunakan untuk mempelajari dan menerapkan struktur pohon biner serta membandingkan metode traversal dengan struktur pohon lainnya.

### 2.4 Binary Search Tree (BST)

Digunakan untuk menyimpan data putusan berdasarkan key berupa `caseId`.

Karakteristik:
- Key pada subtree kiri lebih kecil daripada key node.
- Key pada subtree kanan lebih besar daripada key node.
- Mendukung pencarian, penyisipan, dan penghapusan data.
- Mendukung traversal inorder, preorder, postorder, dan level-order.

Alasan pemilihan:

BST dipilih karena memiliki aturan pengurutan yang memungkinkan pencarian dan pengelolaan data berdasarkan key.

Traversal inorder menghasilkan data berdasarkan urutan key.

### 2.5 AVL Tree

Digunakan sebagai struktur pohon pencarian biner yang menjaga keseimbangan secara otomatis.

Karakteristik:
- Menggunakan aturan Binary Search Tree.
- Memperbarui tinggi node setelah operasi perubahan data.
- Menghitung balance factor setiap node.
- Melakukan rotasi untuk menjaga keseimbangan.
- Mendukung rotasi LL, RR, LR, dan RL.

Alasan pemilihan:

AVL Tree dipilih untuk menjaga tinggi pohon agar tetap seimbang sehingga operasi pencarian, penyisipan, dan penghapusan memiliki kompleksitas waktu O(log n).

## 3. Alasan Pemilihan Keseluruhan

Pemilihan struktur data didasarkan pada kebutuhan dan karakteristik masing-masing operasi.

| Struktur Data | Fungsi Utama | Alasan Pemilihan |
|---|---|---|
| Singly Linked List | Penyimpanan utama data putusan | Pengelolaan data dinamis |
| Stack | Riwayat aktivitas pengguna | Menggunakan prinsip LIFO |
| Binary Tree | Representasi pohon biner | Menerapkan traversal pohon |
| Binary Search Tree | Pengelolaan data berdasarkan key | Mendukung pencarian terurut |
| AVL Tree | Pencarian pohon seimbang | Menjaga tinggi pohon |

Kelima struktur data tersebut digunakan untuk kebutuhan yang berbeda dan saling melengkapi dalam aplikasi.

## 4. Konsekuensi

### 4.1 Keuntungan

- Data putusan dapat dikelola menggunakan Generic Singly Linked List.
- Riwayat aktivitas dapat dicatat menggunakan Generic Stack.
- Binary Tree menyediakan penerapan traversal pohon biner.
- BST mendukung pengelolaan data berdasarkan urutan key.
- AVL Tree menjaga keseimbangan pohon melalui rotasi.
- Implementasi struktur data dibuat sendiri sehingga proses dan mekanismenya dapat dipelajari serta diuji.

### 4.2 Keterbatasan

- Singly Linked List memerlukan penelusuran berurutan untuk mengakses data berdasarkan indeks.
- Stack hanya memberikan akses langsung terhadap elemen teratas.
- Binary Tree biasa tidak menjamin keseimbangan.
- BST dapat mengalami penurunan performa apabila bentuk pohon menjadi tidak seimbang.
- AVL Tree membutuhkan proses rotasi dan pembaruan tinggi node setelah perubahan data.
- Beberapa struktur data menyimpan representasi data yang sama sehingga konsistensinya harus dijaga.

## 5. Alternatif yang Dipertimbangkan

### 5.1 Array dan ArrayList

Array dan ArrayList dapat digunakan untuk menyimpan data putusan.

Namun, kelompok memilih Generic Singly Linked List sebagai struktur data utama karena sesuai dengan kebutuhan implementasi struktur data secara manual.

### 5.2 Queue

Queue menggunakan prinsip FIFO (First In, First Out).

Struktur ini tidak dipilih untuk riwayat aktivitas karena aplikasi mengutamakan akses terhadap aktivitas terbaru menggunakan prinsip LIFO.

### 5.3 HashMap

HashMap dapat digunakan untuk pencarian berdasarkan key.

Namun, kelompok menggunakan BST dan AVL Tree untuk menerapkan serta membandingkan struktur pohon pencarian.

### 5.4 TreeMap

TreeMap menyediakan penyimpanan key secara terurut.

Kelompok memilih mengimplementasikan BST dan AVL Tree sendiri agar proses pencarian, penyisipan, penghapusan, dan penyeimbangan dapat dipelajari secara langsung.

## 6. Konsistensi Data

Karena data putusan direpresentasikan dalam beberapa struktur data, konsistensi jumlah dan isi data harus dijaga.

Ketika data ditambahkan atau dihapus melalui layanan aplikasi, representasi pada Linked List, Binary Tree, BST, dan AVL Tree harus diperbarui.

Implementasi `PutusanService` bertanggung jawab mengelola perubahan data dan membangun ulang struktur Tree berdasarkan data pada Linked List.

Validasi dilakukan menggunakan metode invariant pada setiap struktur data.

## 7. Kesimpulan

Pemilihan Generic Singly Linked List, Generic Stack, Binary Tree, Binary Search Tree, dan AVL Tree didasarkan pada kebutuhan pengelolaan data serta penerapan konsep struktur data dalam aplikasi Putusan PN Banjarbaru.

Setiap struktur data memiliki karakteristik dan fungsi berbeda, mulai dari penyimpanan data utama, pencatatan aktivitas, traversal pohon, pencarian berdasarkan key, hingga pengelolaan pohon seimbang.

Dengan keputusan ini, aplikasi dapat menerapkan beberapa struktur data secara mandiri serta menjaga konsistensi data melalui mekanisme validasi invariant.