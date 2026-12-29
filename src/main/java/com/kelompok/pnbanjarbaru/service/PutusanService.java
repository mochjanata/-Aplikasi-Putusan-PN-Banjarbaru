
package com.kelompok.pnbanjarbaru.service;

import com.kelompok.pnbanjarbaru.model.Putusan;
import com.kelompok.pnbanjarbaru.structure.SinglyLinkedList;
import com.kelompok.pnbanjarbaru.tree.BinaryTree;
import com.kelompok.pnbanjarbaru.tree.BinarySearchTree;
import com.kelompok.pnbanjarbaru.tree.AVLTree;

import java.util.Objects;

public class PutusanService {

    // ==========================================
    // STRUKTUR DATA
    // ==========================================

    private final SinglyLinkedList<Putusan> daftarPutusan;

    private final BinaryTree binaryTree;

    private final BinarySearchTree binarySearchTree;

    private final AVLTree avlTree;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public PutusanService() {

        daftarPutusan = new SinglyLinkedList<>();

        binaryTree = new BinaryTree();

        binarySearchTree = new BinarySearchTree();

        avlTree = new AVLTree();
    }

    // ==========================================
    // TAMBAH PUTUSAN
    // ==========================================

    public void tambahPutusan(Putusan putusan) {

        Objects.requireNonNull(
                putusan,
                "Data putusan tidak boleh null!"
        );

        if (putusan.getCaseId() == null
                || putusan.getCaseId().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Case ID tidak boleh kosong."
            );
        }

        if (cariBerdasarkanCaseId(putusan.getCaseId()) != null) {
            throw new IllegalArgumentException(
                    "Case ID sudah terdaftar: "
                            + putusan.getCaseId()
            );
        }

        // Masukkan ke Singly Linked List
        daftarPutusan.add(putusan);

        // Masukkan ke Binary Tree
        binaryTree.insert(putusan);

        // Masukkan ke Binary Search Tree
        binarySearchTree.insert(putusan);

        // Masukkan ke AVL Tree
        avlTree.insert(putusan);
    }

    // ==========================================
    // AMBIL PUTUSAN
    // ==========================================

    public Putusan ambilPutusan(int posisi) {

        return daftarPutusan.get(posisi);
    }

    // ==========================================
    // HAPUS PUTUSAN
    // ==========================================

    public Putusan hapusPutusan(int posisi) {

        // Hapus dari Linked List
        Putusan terhapus = daftarPutusan.remove(posisi);

        // Bangun ulang seluruh Tree
        bangunUlangTree();

        return terhapus;
    }

    // ==========================================
    // PENCARIAN PUTUSAN
    // ==========================================

    public Putusan cariBerdasarkanCaseId(String caseId) {

        if (caseId == null) {
            return null;
        }

        for (int i = 0; i < daftarPutusan.size(); i++) {

            Putusan putusan = daftarPutusan.get(i);

            if (putusan.getCaseId() != null
                    && putusan.getCaseId()
                    .equalsIgnoreCase(caseId)) {

                return putusan;
            }
        }

        return null;
    }

    // Pencarian menggunakan BST
    public Putusan cariMenggunakanBST(String caseId) {

        return binarySearchTree.search(caseId);
    }

    // Pencarian menggunakan AVL
    public Putusan cariMenggunakanAVL(String caseId) {

        return avlTree.search(caseId);
    }

    // ==========================================
    // MEMBANGUN ULANG TREE
    // ==========================================

    private void bangunUlangTree() {

        binaryTree.clear();

        binarySearchTree.clear();

        avlTree.clear();

        for (int i = 0; i < daftarPutusan.size(); i++) {

            Putusan putusan = daftarPutusan.get(i);

            binaryTree.insert(putusan);

            binarySearchTree.insert(putusan);

            avlTree.insert(putusan);
        }
    }

    // ==========================================
    // AKSES STRUKTUR DATA TREE
    // ==========================================

    public BinaryTree getBinaryTree() {

        return binaryTree;
    }

    public BinarySearchTree getBinarySearchTree() {

        return binarySearchTree;
    }

    public AVLTree getAVLTree() {

        return avlTree;
    }

    public SinglyLinkedList<Putusan> getDaftarPutusan() {

        return daftarPutusan;
    }

    // ==========================================
    // JUMLAH DAN STATUS DATA
    // ==========================================

    public int jumlahPutusan() {

        return daftarPutusan.size();
    }

    public boolean isEmpty() {

        return daftarPutusan.isEmpty();
    }

    // ==========================================
    // HAPUS SELURUH DATA
    // ==========================================

    public void hapusSemuaPutusan() {

        daftarPutusan.clear();

        binaryTree.clear();

        binarySearchTree.clear();

        avlTree.clear();
    }

    // ==========================================
    // VALIDASI STRUKTUR DATA
    // ==========================================

    public boolean validateInvariant() {

        int jumlah = daftarPutusan.size();

        // Periksa invariant Linked List
        if (!daftarPutusan.validateInvariant()) {
            return false;
        }

        // Periksa kesamaan jumlah data
        if (binaryTree.size() != jumlah
                || binarySearchTree.size() != jumlah
                || avlTree.size() != jumlah) {
            return false;
        }

        // Periksa invariant masing-masing Tree
        if (!binaryTree.validateInvariant()) {
            return false;
        }

        if (!binarySearchTree.validateInvariant()) {
            return false;
        }

        if (!avlTree.validateInvariant()) {
            return false;
        }

        // Pastikan semua data Linked List
        // tersedia dalam BST dan AVL
        for (int i = 0; i < jumlah; i++) {

            Putusan putusan = daftarPutusan.get(i);

            String caseId = putusan.getCaseId();

            if (binarySearchTree.search(caseId) == null) {
                return false;
            }

            if (avlTree.search(caseId) == null) {
                return false;
            }
        }

        return true;
    }
}
