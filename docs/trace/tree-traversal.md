# Trace Traversal Tree

## 1. Tujuan

Dokumentasi ini menjelaskan proses traversal pada Binary Tree, Binary Search Tree (BST), dan AVL Tree menggunakan fixture pengujian.

Dokumentasi mencakup:

- Proses penyisipan node.
- Bentuk struktur pohon.
- Preorder traversal.
- Inorder traversal.
- Postorder traversal.
- Level-order traversal.
- Perbedaan karakteristik Binary Tree, BST, dan AVL Tree.
- Contoh proses rotasi pada AVL Tree.

## 2. Data Pengujian

Pengujian menggunakan tujuh key berikut:

`F-040`, `F-020`, `F-060`, `F-010`, `F-030`, `F-050`, dan `F-070`.

Data fixture ini hanya digunakan untuk menjelaskan mekanisme traversal dan bukan merupakan data perkara sebenarnya.

Urutan penyisipan:

1. F-040
2. F-020
3. F-060
4. F-010
5. F-030
6. F-050
7. F-070

## 3. Binary Tree

Binary Tree menyisipkan node berdasarkan posisi kosong pertama menggunakan pendekatan level-order.

Artinya, penyisipan tidak menggunakan perbandingan nilai key untuk menentukan posisi node.

### 3.1 Bentuk Pohon

```text
                F-040
               /     \
           F-020     F-060
           /  \       /  \
        F-010 F-030 F-050 F-070
```

### 3.2 Proses Penyisipan

| Urutan | Key | Posisi |
|---:|---|---|
| 1 | F-040 | Root |
| 2 | F-020 | Anak kiri F-040 |
| 3 | F-060 | Anak kanan F-040 |
| 4 | F-010 | Anak kiri F-020 |
| 5 | F-030 | Anak kanan F-020 |
| 6 | F-050 | Anak kiri F-060 |
| 7 | F-070 | Anak kanan F-060 |

### 3.3 Hasil Traversal

| Metode | Urutan |
|---|---|
| Preorder | F-040, F-020, F-010, F-030, F-060, F-050, F-070 |
| Inorder | F-010, F-020, F-030, F-040, F-050, F-060, F-070 |
| Postorder | F-010, F-030, F-020, F-050, F-070, F-060, F-040 |
| Level-order | F-040, F-020, F-060, F-010, F-030, F-050, F-070 |

### 3.4 Penjelasan Traversal

**Preorder (Root - Left - Right)**

Node root dikunjungi terlebih dahulu, kemudian subtree kiri dan subtree kanan.

Urutan:

```text
F-040 → F-020 → F-010 → F-030
      → F-060 → F-050 → F-070
```

**Inorder (Left - Root - Right)**

Subtree kiri dikunjungi terlebih dahulu, dilanjutkan root, kemudian subtree kanan.

Urutan:

```text
F-010 → F-020 → F-030 → F-040
      → F-050 → F-060 → F-070
```

**Postorder (Left - Right - Root)**

Subtree kiri dan kanan dikunjungi sebelum root.

Urutan:

```text
F-010 → F-030 → F-020 → F-050
      → F-070 → F-060 → F-040
```

**Level-order**

Node dikunjungi berdasarkan tingkat pohon menggunakan Queue.

Urutan:

```text
F-040 → F-020 → F-060 → F-010
      → F-030 → F-050 → F-070
```

## 4. Binary Search Tree (BST)

Binary Search Tree menyimpan node berdasarkan perbandingan key.

Key menggunakan atribut `caseId` dengan pembandingan `compareToIgnoreCase`.

Aturan penyisipan:

- Key lebih kecil ditempatkan pada subtree kiri.
- Key lebih besar ditempatkan pada subtree kanan.
- Key yang sama ditolak agar tidak terjadi duplikasi.

### 4.1 Proses Penyisipan

Dengan urutan penyisipan yang sama:

`F-040`, `F-020`, `F-060`, `F-010`, `F-030`, `F-050`, `F-070`.

BST menghasilkan struktur berikut:

```text
                F-040
               /     \
           F-020     F-060
           /  \       /  \
        F-010 F-030 F-050 F-070
```

### 4.2 Hasil Traversal BST

| Metode | Urutan |
|---|---|
| Preorder | F-040, F-020, F-010, F-030, F-060, F-050, F-070 |
| Inorder | F-010, F-020, F-030, F-040, F-050, F-060, F-070 |
| Postorder | F-010, F-030, F-020, F-050, F-070, F-060, F-040 |
| Level-order | F-040, F-020, F-060, F-010, F-030, F-050, F-070 |

Inorder pada BST menghasilkan urutan key dari terkecil ke terbesar berdasarkan comparator yang digunakan.

### 4.3 Kompleksitas BST

| Operasi | Rata-rata | Terburuk |
|---|---|---|
| Search | O(log n) | O(n) |
| Insert | O(log n) | O(n) |
| Delete | O(log n) | O(n) |
| Traversal | O(n) | O(n) |

Kompleksitas BST bergantung pada tinggi pohon. Jika pohon tidak seimbang, tinggi pohon dapat mencapai n.

## 5. AVL Tree

AVL Tree merupakan Binary Search Tree yang menjaga keseimbangan tinggi subtree kiri dan kanan.

AVL Tree menggunakan balance factor untuk menentukan apakah rotasi diperlukan.

Rumus:

\[
BF=Height(Left)-Height(Right)
\]

Ketentuan keseimbangan:

\[
-1 \leq BF \leq 1
\]

Jika balance factor berada di luar rentang tersebut, AVL Tree melakukan rotasi untuk mengembalikan keseimbangan.

### 5.1 Hasil Penyisipan Fixture

Dengan urutan penyisipan:

`F-040`, `F-020`, `F-060`, `F-010`, `F-030`, `F-050`, `F-070`.

Struktur AVL Tree yang dihasilkan:

```text
                F-040
               /     \
           F-020     F-060
           /  \       /  \
        F-010 F-030 F-050 F-070
```

Pohon sudah seimbang sehingga tidak memerlukan rotasi pada fixture ini.

### 5.2 Hasil Traversal AVL Tree

| Metode | Urutan |
|---|---|
| Preorder | F-040, F-020, F-010, F-030, F-060, F-050, F-070 |
| Inorder | F-010, F-020, F-030, F-040, F-050, F-060, F-070 |
| Postorder | F-010, F-030, F-020, F-050, F-070, F-060, F-040 |
| Level-order | F-040, F-020, F-060, F-010, F-030, F-050, F-070 |

### 5.3 Contoh Rotasi AVL

Untuk memperlihatkan mekanisme rotasi, digunakan fixture tambahan dengan urutan:

`F-030`, `F-020`, `F-010`.

Sebelum rotasi:

```text
        F-030
        /
     F-020
     /
  F-010
```

Kondisi tersebut merupakan kasus Left-Left (LL).

AVL melakukan rotasi kanan pada node F-030.

Setelah rotasi:

```text
        F-020
       /     \
   F-010    F-030
```

Hasilnya, tinggi subtree menjadi seimbang.

### 5.4 Jenis Rotasi AVL

| Kasus | Kondisi | Rotasi |
|---|---|---|
| LL | Penambahan pada subtree kiri dari anak kiri | Rotasi kanan |
| RR | Penambahan pada subtree kanan dari anak kanan | Rotasi kiri |
| LR | Penambahan pada subtree kanan dari anak kiri | Rotasi kiri pada anak, kemudian kanan pada root |
| RL | Penambahan pada subtree kiri dari anak kanan | Rotasi kanan pada anak, kemudian kiri pada root |

### 5.5 Kompleksitas AVL Tree

| Operasi | Kompleksitas |
|---|---|
| Search | O(log n) |
| Insert | O(log n) |
| Delete | O(log n) |
| Traversal | O(n) |

AVL Tree menjaga tinggi pohon tetap seimbang sehingga operasi pencarian, penyisipan, dan penghapusan memiliki kompleksitas O(log n).

## 6. Perbandingan Struktur Tree

| Karakteristik | Binary Tree | BST | AVL Tree |
|---|---|---|---|
| Aturan penyisipan | Posisi kosong level-order | Berdasarkan perbandingan key | Berdasarkan perbandingan key dan keseimbangan |
| Key terurut | Tidak dijamin | Ya melalui inorder | Ya melalui inorder |
| Rotasi | Tidak | Tidak | Ya |
| Menjaga keseimbangan | Tidak secara otomatis | Tidak | Ya |
| Search | O(n) | O(h) | O(log n) |
| Traversal | O(n) | O(n) | O(n) |

Keterangan:

- n merupakan jumlah node.
- h merupakan tinggi pohon.

## 7. Kesimpulan

Binary Tree, Binary Search Tree, dan AVL Tree memiliki mekanisme penyimpanan dan pengelolaan node yang berbeda.

Binary Tree menggunakan penyisipan berdasarkan posisi kosong pertama dengan pendekatan level-order.

Binary Search Tree menggunakan perbandingan key untuk menentukan posisi node. Inorder traversal pada BST menghasilkan key yang terurut.

AVL Tree merupakan BST yang menjaga keseimbangan tinggi subtree menggunakan balance factor dan rotasi.

Keempat metode traversal, yaitu preorder, inorder, postorder, dan level-order, membantu melihat struktur serta urutan pengaksesan node.

Dengan implementasi ketiga struktur tersebut, aplikasi dapat memperlihatkan perbedaan mekanisme penyimpanan, pencarian, keseimbangan, dan traversal pada struktur data Tree.