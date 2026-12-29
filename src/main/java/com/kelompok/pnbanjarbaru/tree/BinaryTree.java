
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.IdentityHashMap;

public class BinaryTree {

    protected TreeNode root;
    protected int size;

    public BinaryTree() {
        root = null;
        size = 0;
    }

    // Memeriksa apakah tree kosong.
    public boolean isEmpty() {
        return root == null;
    }

    // Mengambil jumlah node.
    public int size() {
        return size;
    }

    // Mengambil root.
    public TreeNode getRoot() {
        return root;
    }

    // Menambahkan data berdasarkan posisi kosong pertama
    // menggunakan urutan level-order.
    public void insert(Putusan data) {

        if (data == null) {
            throw new IllegalArgumentException(
                    "Data putusan tidak boleh null."
            );
        }

        if (size == Integer.MAX_VALUE) {
            throw new IllegalStateException(
                    "Tree sudah mencapai kapasitas maksimum."
            );
        }

        TreeNode baru = new TreeNode(data);

        if (root == null) {
            root = baru;
            size++;
            return;
        }

        // Antrean untuk traversal level-order.
        TreeNode[] queue = new TreeNode[size + 1];

        int depan = 0;
        int belakang = 0;

        queue[belakang++] = root;

        while (depan < belakang) {

            TreeNode current = queue[depan++];

            // Periksa anak kiri.
            if (current.getLeft() == null) {

                current.setLeft(baru);
                size++;

                return;

            } else {

                queue[belakang++] = current.getLeft();
            }

            // Periksa anak kanan.
            if (current.getRight() == null) {

                current.setRight(baru);
                size++;

                return;

            } else {

                queue[belakang++] = current.getRight();
            }
        }

        throw new IllegalStateException(
                "Gagal menambahkan node ke Binary Tree."
        );
    }

    // ==========================================
    // PREORDER: ROOT - LEFT - RIGHT
    // ==========================================

    public void preorder() {

        if (root == null) {
            System.out.println("Tree masih kosong.");
            return;
        }

        preorder(root);
    }

    private void preorder(TreeNode node) {

        if (node == null) {
            return;
        }

        tampilkan(node);

        preorder(node.getLeft());
        preorder(node.getRight());
    }

    // ==========================================
    // INORDER: LEFT - ROOT - RIGHT
    // ==========================================

    public void inorder() {

        if (root == null) {
            System.out.println("Tree masih kosong.");
            return;
        }

        inorder(root);
    }

    private void inorder(TreeNode node) {

        if (node == null) {
            return;
        }

        inorder(node.getLeft());

        tampilkan(node);

        inorder(node.getRight());
    }

    // ==========================================
    // POSTORDER: LEFT - RIGHT - ROOT
    // ==========================================

    public void postorder() {

        if (root == null) {
            System.out.println("Tree masih kosong.");
            return;
        }

        postorder(root);
    }

    private void postorder(TreeNode node) {

        if (node == null) {
            return;
        }

        postorder(node.getLeft());
        postorder(node.getRight());

        tampilkan(node);
    }

    // ==========================================
    // LEVEL ORDER
    // ==========================================

    public void levelOrder() {

        if (root == null) {
            System.out.println("Tree masih kosong.");
            return;
        }

        TreeNode[] queue = new TreeNode[size];

        int depan = 0;
        int belakang = 0;

        queue[belakang++] = root;

        while (depan < belakang) {

            TreeNode current = queue[depan++];

            tampilkan(current);

            if (current.getLeft() != null) {
                queue[belakang++] = current.getLeft();
            }

            if (current.getRight() != null) {
                queue[belakang++] = current.getRight();
            }
        }
    }

    // ==========================================
    // MENAMPILKAN DATA NODE
    // ==========================================

    private void tampilkan(TreeNode node) {

        System.out.println(
                node.getData().getCaseId()
                        + " | "
                        + node.getData().getNomorPerkara()
        );
    }

    // ==========================================
    // VALIDASI INVARIANT
    // ==========================================

    public boolean validateInvariant() {

        if (size < 0) {
            return false;
        }

        if (size == 0) {
            return root == null;
        }

        if (root == null) {
            return false;
        }

        IdentityHashMap<TreeNode, Boolean> visited =
                new IdentityHashMap<>();

        TreeNode[] queue = new TreeNode[size];

        int depan = 0;
        int belakang = 0;

        queue[belakang++] = root;

        while (depan < belakang) {

            TreeNode current = queue[depan++];

            if (current == null) {
                return false;
            }

            // Node yang sama tidak boleh dikunjungi dua kali.
            if (visited.put(current, Boolean.TRUE) != null) {
                return false;
            }

            if (current.getData() == null) {
                return false;
            }

            if (current.getData().getCaseId() == null
                    || current.getData().getCaseId().trim().isEmpty()) {
                return false;
            }

            if (current.getLeft() != null) {

                if (belakang >= queue.length) {
                    return false;
                }

                queue[belakang++] = current.getLeft();
            }

            if (current.getRight() != null) {

                if (belakang >= queue.length) {
                    return false;
                }

                queue[belakang++] = current.getRight();
            }
        }

        return visited.size() == size;
    }

    // ==========================================
    // MENGHAPUS SELURUH DATA
    // ==========================================

    public void clear() {

        root = null;
        size = 0;
    }
}
