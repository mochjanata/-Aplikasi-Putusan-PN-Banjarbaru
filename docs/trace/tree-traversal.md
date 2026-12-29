# Trace Traversal Tree

## 1. Tujuan

Dokumentasi ini menjelaskan proses traversal pada Binary Tree, Binary Search Tree (BST), dan AVL Tree menggunakan fixture pengujian.

## 2. Data Pengujian

Gunakan enam key berikut:

`F-040`, `F-020`, `F-060`, `F-010`, `F-030`, `F-050`, `F-070`.

Data fixture ini hanya digunakan untuk menjelaskan mekanisme traversal.

## 3. Binary Tree

Bentuk pohon berdasarkan urutan penyisipan level-order:

```text
             F-040
            /     \
         F-020    F-060
         /  \     /  \
      F-010 F-030 F-050 F-070
```

Hasil traversal:

| Metode | Urutan |
|---|---|
| Preorder | F-040, F-020, F-010, F-030, F-060, F-050, F-070 |
| Inorder | F-010, F-020, F-030, F-040, F-050, F-060, F-070 |
| Postorder | F-010, F-030, F-020, F-050, F-070, F-060, F-040 |
| Level-order | F-040, F-020, F-060, F-010, F-030, F-050, F-070 |

## 4. BST dan AVL Tree

Key menggunakan `caseId` dengan pembandingan `compareToIgnoreCase`.

Untuk BST, hasil inorder harus mengikuti urutan comparator dari terkecil ke terbesar.

AVL Tree menerapkan rotasi ketika balance factor berada di luar rentang -1 sampai 1.

## 5. Kesimpulan

Traversal membantu melihat urutan pengaksesan node. Inorder pada BST menghasilkan urutan key yang terurut, sedangkan preorder, postorder, dan level-order memberikan pola kunjungan yang berbeda.