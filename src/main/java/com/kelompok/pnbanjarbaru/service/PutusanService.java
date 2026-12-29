
package com.kelompok.pnbanjarbaru.service;

import com.kelompok.pnbanjarbaru.model.Putusan;

import com.kelompok.pnbanjarbaru.structure.SinglyLinkedList;

import com.kelompok.pnbanjarbaru.tree.BinaryTree;
import com.kelompok.pnbanjarbaru.tree.BinarySearchTree;
import com.kelompok.pnbanjarbaru.tree.AVLTree;

import com.kelompok.pnbanjarbaru.graph.Graph;
import com.kelompok.pnbanjarbaru.graph.GraphBuilder;
import com.kelompok.pnbanjarbaru.graph.BFS;
import com.kelompok.pnbanjarbaru.graph.DFS;
import com.kelompok.pnbanjarbaru.graph.Kruskal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Service utama untuk mengelola data putusan.
 *
 * Struktur data:
 * 1. Singly Linked List.
 * 2. Binary Tree.
 * 3. Binary Search Tree.
 * 4. AVL Tree.
 * 5. Graph.
 *
 * Algoritma:
 * 1. Breadth-First Search (BFS).
 * 2. Depth-First Search (DFS).
 * 3. Kruskal (Minimum Spanning Tree / Forest).
 */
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

    /**
     * Menambahkan putusan ke seluruh struktur data.
     *
     * Jika pembangunan Tree gagal, data yang baru
     * ditambahkan akan dibatalkan.
     *
     * @param putusan data putusan
     */
    public void tambahPutusan(Putusan putusan) {

        Objects.requireNonNull(
                putusan,
                "Data putusan tidak boleh null!"
        );

        validasiCaseId(putusan.getCaseId());

        String caseId = putusan.getCaseId().trim();

        // Memeriksa duplikasi Case ID.
        if (cariBerdasarkanCaseId(caseId) != null) {

            throw new IllegalArgumentException(
                    "Case ID sudah terdaftar: " + caseId
            );
        }

        // Simpan data ke LinkedList.
        daftarPutusan.add(putusan);

        try {

            // Bangun ulang Tree berdasarkan LinkedList.
            bangunUlangTree();

        } catch (RuntimeException exception) {

            // Batalkan penambahan data.
            daftarPutusan.remove(
                    daftarPutusan.size() - 1
            );

            try {

                bangunUlangTree();

            } catch (RuntimeException rollbackException) {

                exception.addSuppressed(rollbackException);
            }

            throw exception;
        }
    }

    // ==========================================
    // VALIDASI CASE ID
    // ==========================================

    private void validasiCaseId(String caseId) {

        if (caseId == null || caseId.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Case ID tidak boleh kosong."
            );
        }
    }

    // ==========================================
    // AMBIL PUTUSAN
    // ==========================================

    /**
     * Mengambil putusan berdasarkan posisi.
     *
     * @param posisi indeks putusan
     * @return data putusan
     */
    public Putusan ambilPutusan(int posisi) {

        return daftarPutusan.get(posisi);
    }

    // ==========================================
    // HAPUS PUTUSAN
    // ==========================================

    /**
     * Menghapus putusan berdasarkan posisi.
     *
     * Jika pembangunan ulang Tree gagal,
     * data yang dihapus akan dikembalikan.
     *
     * @param posisi indeks putusan
     * @return putusan yang dihapus
     */
    public Putusan hapusPutusan(int posisi) {

        // Hapus data dari LinkedList.
        Putusan terhapus = daftarPutusan.remove(posisi);

        try {

            // Sinkronisasi ulang seluruh Tree.
            bangunUlangTree();

        } catch (RuntimeException exception) {

            // Kembalikan data ke posisi sebelumnya.
            daftarPutusan.insert(posisi, terhapus);

            try {

                bangunUlangTree();

            } catch (RuntimeException rollbackException) {

                exception.addSuppressed(rollbackException);
            }

            throw exception;
        }

        return terhapus;
    }

    // ==========================================
    // PENCARIAN LINEAR
    // ==========================================

    /**
     * Pencarian putusan berdasarkan Case ID.
     *
     * Menggunakan metode Linear Search.
     *
     * @param caseId ID putusan
     * @return putusan jika ditemukan, null jika tidak
     */
    public Putusan cariBerdasarkanCaseId(String caseId) {

        if (caseId == null || caseId.trim().isEmpty()) {
            return null;
        }

        for (int i = 0; i < daftarPutusan.size(); i++) {

            Putusan putusan = daftarPutusan.get(i);

            if (putusan != null
                    && putusan.getCaseId() != null
                    && putusan.getCaseId().equalsIgnoreCase(caseId.trim())) {

                return putusan;
            }
        }

        return null;
    }

    // ==========================================
    // PENCARIAN BINARY SEARCH TREE
    // ==========================================

    /**
     * Pencarian menggunakan Binary Search Tree.
     */
    public Putusan cariMenggunakanBST(String caseId) {

        return binarySearchTree.search(caseId);
    }

    // ==========================================
    // PENCARIAN AVL TREE
    // ==========================================

    /**
     * Pencarian menggunakan AVL Tree.
     */
    public Putusan cariMenggunakanAVL(String caseId) {

        return avlTree.search(caseId);
    }

    // ==========================================
    // MEMBANGUN ULANG TREE
    // ==========================================

    /**
     * Membangun ulang seluruh Tree berdasarkan LinkedList.
     *
     * Data pada LinkedList menjadi sumber utama.
     */
    private void bangunUlangTree() {

        // Bersihkan seluruh Tree.
        binaryTree.clear();

        binarySearchTree.clear();

        avlTree.clear();

        // Masukkan kembali seluruh data.
        for (int i = 0; i < daftarPutusan.size(); i++) {

            Putusan putusan = daftarPutusan.get(i);

            binaryTree.insert(putusan);

            boolean berhasilBST = binarySearchTree.insert(putusan);

            boolean berhasilAVL = avlTree.insert(putusan);

            if (!berhasilBST || !berhasilAVL) {

                throw new IllegalStateException(
                        "Gagal memasukkan data ke Tree: "
                                + putusan.getCaseId()
                );
            }
        }

        // Pastikan seluruh Tree valid setelah dibangun.
        if (!binaryTree.validateInvariant()
                || !binarySearchTree.validateInvariant()
                || !avlTree.validateInvariant()) {

            throw new IllegalStateException(
                    "Invariant Tree tidak valid setelah pembangunan ulang."
            );
        }
    }

    // ==========================================
    // AKSES STRUKTUR DATA TREE
    // ==========================================

    /**
     * Mendapatkan Binary Tree.
     */
    public BinaryTree getBinaryTree() {

        return binaryTree;
    }

    /**
     * Mendapatkan Binary Search Tree.
     */
    public BinarySearchTree getBinarySearchTree() {

        return binarySearchTree;
    }

    /**
     * Mendapatkan AVL Tree.
     */
    public AVLTree getAVLTree() {

        return avlTree;
    }

    /**
     * Mendapatkan Singly LinkedList.
     *
     * Catatan:
     * Hindari mengubah LinkedList secara langsung.
     * Gunakan method pada PutusanService agar
     * seluruh struktur tetap konsisten.
     */
    public SinglyLinkedList<Putusan> getDaftarPutusan() {

        return daftarPutusan;
    }

    // ==========================================
    // JUMLAH DAN STATUS DATA
    // ==========================================

    /**
     * Mendapatkan jumlah putusan.
     */
    public int jumlahPutusan() {

        return daftarPutusan.size();
    }

    /**
     * Memeriksa apakah data kosong.
     */
    public boolean isEmpty() {

        return daftarPutusan.isEmpty();
    }

    // ==========================================
    // HAPUS SELURUH DATA
    // ==========================================

    /**
     * Menghapus seluruh data dari semua struktur.
     */
    public void hapusSemuaPutusan() {

        daftarPutusan.clear();

        binaryTree.clear();

        binarySearchTree.clear();

        avlTree.clear();
    }

    // ==========================================
    // INTEGRASI GRAPH
    // ==========================================

    /**
     * Membangun Graph berdasarkan seluruh data putusan.
     *
     * Setiap putusan menjadi satu vertex.
     * Hubungan antarvertex ditentukan oleh GraphBuilder.
     *
     * Graph dibangun ulang setiap kali dipanggil.
     */
    public Graph bangunGraph() {

        GraphBuilder graphBuilder = new GraphBuilder();

        return graphBuilder.bangunGraph(this);
    }

    /**
     * Menampilkan adjacency list Graph.
     */
    public void tampilkanGraph() {

        Graph graph = bangunGraph();

        graph.tampilkanGraph();
    }

    /**
     * Mendapatkan jumlah vertex Graph.
     */
    public int jumlahVertexGraph() {

        return bangunGraph().jumlahVertex();
    }

    /**
     * Mendapatkan jumlah edge Graph.
     */
    public int jumlahEdgeGraph() {

        return bangunGraph().jumlahEdge();
    }

    /**
     * Memeriksa invariant Graph hasil pembangunan.
     */
    public boolean validateGraphInvariant() {

        Graph graph = bangunGraph();

        return graph.validateInvariant()
                && graph.jumlahVertex() == jumlahPutusan();
    }

    // ==========================================
    // INTEGRASI BREADTH-FIRST SEARCH
    // ==========================================

    /**
     * Menjalankan Breadth-First Search.
     *
     * @param startId Case ID vertex awal
     */
    public void tampilkanBFS(String startId) {

        Graph graph = bangunGraph();

        BFS bfs = new BFS();

        bfs.tampilkanBFS(graph, startId);
    }

    // ==========================================
    // INTEGRASI DEPTH-FIRST SEARCH
    // ==========================================

    /**
     * Menjalankan Depth-First Search.
     *
     * @param startId Case ID vertex awal
     */
    public void tampilkanDFS(String startId) {

        Graph graph = bangunGraph();

        DFS dfs = new DFS();

        dfs.tampilkanDFS(graph, startId);
    }

    // ==========================================
    // INTEGRASI KRUSKAL
    // ==========================================

    /**
     * Menjalankan algoritma Kruskal.
     *
     * Menghasilkan Minimum Spanning Tree
     * atau Minimum Spanning Forest.
     */
    public void tampilkanKruskal() {

        Graph graph = bangunGraph();

        Kruskal kruskal = new Kruskal();

        kruskal.tampilkanHasil(graph);
    }

    // ==========================================
    // VALIDASI STRUKTUR DATA
    // ==========================================

    /**
     * Memeriksa konsistensi seluruh struktur data.
     *
     * Pemeriksaan meliputi:
     * 1. Invariant LinkedList.
     * 2. Kesamaan jumlah seluruh struktur.
     * 3. Invariant setiap Tree.
     * 4. Tidak ada Case ID duplikat.
     * 5. Seluruh data LinkedList tersedia di BST dan AVL.
     * 6. Urutan isi BST dan AVL sesuai LinkedList.
     */
    public boolean validateInvariant() {

        int jumlah = daftarPutusan.size();

        if (jumlah < 0) {
            return false;
        }

        // Periksa invariant LinkedList.
        if (!daftarPutusan.validateInvariant()) {
            return false;
        }

        // Periksa kesamaan jumlah data.
        if (binaryTree.size() != jumlah
                || binarySearchTree.size() != jumlah
                || avlTree.size() != jumlah) {

            return false;
        }

        // Periksa invariant setiap Tree.
        if (!binaryTree.validateInvariant()) {
            return false;
        }

        if (!binarySearchTree.validateInvariant()) {
            return false;
        }

        if (!avlTree.validateInvariant()) {
            return false;
        }

        // Menampung Case ID dari LinkedList.
        List<String> daftarCaseId = new ArrayList<>();

        // Periksa seluruh data LinkedList.
        for (int i = 0; i < jumlah; i++) {

            Putusan putusan = daftarPutusan.get(i);

            if (putusan == null
                    || putusan.getCaseId() == null
                    || putusan.getCaseId().trim().isEmpty()) {

                return false;
            }

            String caseId = putusan.getCaseId().trim();

            // Periksa duplikasi Case ID.
            for (String id : daftarCaseId) {

                if (id.equalsIgnoreCase(caseId)) {
                    return false;
                }
            }

            daftarCaseId.add(caseId);

            // Periksa keberadaan data pada BST.
            Putusan hasilBST = binarySearchTree.search(caseId);

            if (hasilBST != putusan) {
                return false;
            }

            // Periksa keberadaan data pada AVL.
            Putusan hasilAVL = avlTree.search(caseId);

            if (hasilAVL != putusan) {
                return false;
            }
        }

        // Urutkan Case ID berdasarkan comparator BST.
        List<String> daftarCaseIdTerurut =
                new ArrayList<>(daftarCaseId);

        daftarCaseIdTerurut.sort(
                String.CASE_INSENSITIVE_ORDER
        );

        // Bandingkan urutan inorder BST.
        if (!binarySearchTree.getInorderCaseIds()
                .equals(daftarCaseIdTerurut)) {

            return false;
        }

        // Bandingkan urutan inorder AVL.
        if (!avlTree.getInorderCaseIds()
                .equals(daftarCaseIdTerurut)) {

            return false;
        }

        return true;
    }
}
