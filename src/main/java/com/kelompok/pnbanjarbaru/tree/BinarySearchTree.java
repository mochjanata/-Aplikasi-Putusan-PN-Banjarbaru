
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

public class BinarySearchTree {

    private TreeNode root;
    private int size;

    public BinarySearchTree() {
        root = null;
        size = 0;
    }

    // ==============================
    // INSERT
    // ==============================

    public boolean insert(Putusan data) {

        if (data == null || data.getCaseId() == null
                || data.getCaseId().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Data atau Case ID tidak valid."
            );
        }

        if (search(data.getCaseId()) != null) {
            return false;
        }

        root = insertRecursive(root, data);
        size++;

        return true;
    }

    private TreeNode insertRecursive(
            TreeNode node, Putusan data) {

        if (node == null) {
            return new TreeNode(data);
        }

        int hasil = data.getCaseId()
                .compareToIgnoreCase(
                        node.getData().getCaseId()
                );

        if (hasil < 0) {
            node.setLeft(
                    insertRecursive(node.getLeft(), data)
            );
        } else if (hasil > 0) {
            node.setRight(
                    insertRecursive(node.getRight(), data)
            );
        }

        return node;
    }

    // ==============================
    // SEARCH
    // ==============================

    public Putusan search(String caseId) {

        if (caseId == null) {
            return null;
        }

        TreeNode current = root;

        while (current != null) {

            int hasil = caseId.compareToIgnoreCase(
                    current.getData().getCaseId()
            );

            if (hasil == 0) {
                return current.getData();
            } else if (hasil < 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }

        return null;
    }

    // ==============================
    // DELETE
    // ==============================

    public boolean delete(String caseId) {

        if (caseId == null || search(caseId) == null) {
            return false;
        }

        root = deleteRecursive(root, caseId);
        size--;

        return true;
    }

    private TreeNode deleteRecursive(
            TreeNode node, String caseId) {

        if (node == null) {
            return null;
        }

        int hasil = caseId.compareToIgnoreCase(
                node.getData().getCaseId()
        );

        if (hasil < 0) {

            node.setLeft(
                    deleteRecursive(node.getLeft(), caseId)
            );

        } else if (hasil > 0) {

            node.setRight(
                    deleteRecursive(node.getRight(), caseId)
            );

        } else {

            // Tidak memiliki anak
            if (node.getLeft() == null
                    && node.getRight() == null) {
                return null;
            }

            // Hanya memiliki anak kanan
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Hanya memiliki anak kiri
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Memiliki dua anak:
            // ambil successor terkecil dari subtree kanan
            TreeNode successor = minimum(node.getRight());

            node.setData(successor.getData());

            node.setRight(
                    deleteRecursive(
                            node.getRight(),
                            successor.getData().getCaseId()
                    )
            );
        }

        return node;
    }

    private TreeNode minimum(TreeNode node) {

        while (node.getLeft() != null) {
            node = node.getLeft();
        }

        return node;
    }

    // ==============================
    // TRAVERSAL
    // ==============================

    public void preorder() {
        preorderRecursive(root);
    }

    private void preorderRecursive(TreeNode node) {

        if (node == null) {
            return;
        }

        tampilkan(node);
        preorderRecursive(node.getLeft());
        preorderRecursive(node.getRight());
    }

    public void inorder() {
        inorderRecursive(root);
    }

    private void inorderRecursive(TreeNode node) {

        if (node == null) {
            return;
        }

        inorderRecursive(node.getLeft());
        tampilkan(node);
        inorderRecursive(node.getRight());
    }

    public void postorder() {
        postorderRecursive(root);
    }

    private void postorderRecursive(TreeNode node) {

        if (node == null) {
            return;
        }

        postorderRecursive(node.getLeft());
        postorderRecursive(node.getRight());
        tampilkan(node);
    }

    public void levelOrder() {

        if (root == null) {
            System.out.println("BST masih kosong.");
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

    // ==============================
    // SIZE DAN VALIDASI
    // ==============================

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public TreeNode getRoot() {
        return root;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    public boolean validateInvariant() {

        int jumlahNode = hitungNode(root);

        return jumlahNode == size
                && validasiUrutan(
                root,
                null,
                null
        );
    }

    private int hitungNode(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return 1
                + hitungNode(node.getLeft())
                + hitungNode(node.getRight());
    }

    private boolean validasiUrutan(
            TreeNode node,
            String minimum,
            String maksimum) {

        if (node == null) {
            return true;
        }

        String key = node.getData().getCaseId();

        if (minimum != null
                && key.compareToIgnoreCase(minimum) <= 0) {
            return false;
        }

        if (maksimum != null
                && key.compareToIgnoreCase(maksimum) >= 0) {
            return false;
        }

        return validasiUrutan(
                node.getLeft(),
                minimum,
                key
        ) && validasiUrutan(
                node.getRight(),
                key,
                maksimum
        );
    }

    private void tampilkan(TreeNode node) {

        System.out.println(
                node.getData().getCaseId()
                        + " | "
                        + node.getData().getNomorPerkara()
        );
    }
}
