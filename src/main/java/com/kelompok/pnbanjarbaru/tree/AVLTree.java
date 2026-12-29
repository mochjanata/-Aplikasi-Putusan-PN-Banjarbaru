
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

public class AVLTree {

    private TreeNode root;
    private int size;

    public AVLTree() {
        root = null;
        size = 0;
    }

    // ==========================================
    // INSERT
    // ==========================================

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
        } else {
            return node;
        }

        updateHeight(node);

        return balance(node);
    }

    // ==========================================
    // SEARCH
    // ==========================================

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

    // ==========================================
    // DELETE
    // ==========================================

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

            if (node.getLeft() == null
                    && node.getRight() == null) {
                return null;
            }

            if (node.getLeft() == null) {
                return node.getRight();
            }

            if (node.getRight() == null) {
                return node.getLeft();
            }

            TreeNode successor = minimum(node.getRight());

            node.setData(successor.getData());

            node.setRight(
                    deleteRecursive(
                            node.getRight(),
                            successor.getData().getCaseId()
                    )
            );
        }

        updateHeight(node);

        return balance(node);
    }

    private TreeNode minimum(TreeNode node) {

        while (node.getLeft() != null) {
            node = node.getLeft();
        }

        return node;
    }

    // ==========================================
    // HEIGHT DAN BALANCE FACTOR
    // ==========================================

    private int height(TreeNode node) {
        return node == null ? 0 : node.getHeight();
    }

    private void updateHeight(TreeNode node) {

        node.setHeight(
                1 + Math.max(
                        height(node.getLeft()),
                        height(node.getRight())
                )
        );
    }

    public int getBalanceFactor(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return height(node.getLeft())
                - height(node.getRight());
    }

    public int getHeight() {
        return height(root);
    }

    // ==========================================
    // BALANCING
    // ==========================================

    private TreeNode balance(TreeNode node) {

        int faktor = getBalanceFactor(node);

        // Kasus LL
        if (faktor > 1
                && getBalanceFactor(node.getLeft()) >= 0) {
            return rotateRight(node);
        }

        // Kasus LR
        if (faktor > 1
                && getBalanceFactor(node.getLeft()) < 0) {

            node.setLeft(rotateLeft(node.getLeft()));

            return rotateRight(node);
        }

        // Kasus RR
        if (faktor < -1
                && getBalanceFactor(node.getRight()) <= 0) {
            return rotateLeft(node);
        }

        // Kasus RL
        if (faktor < -1
                && getBalanceFactor(node.getRight()) > 0) {

            node.setRight(rotateRight(node.getRight()));

            return rotateLeft(node);
        }

        return node;
    }

    // Rotasi kanan
    private TreeNode rotateRight(TreeNode y) {

        TreeNode x = y.getLeft();
        TreeNode subtree = x.getRight();

        x.setRight(y);
        y.setLeft(subtree);

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // Rotasi kiri
    private TreeNode rotateLeft(TreeNode x) {

        TreeNode y = x.getRight();
        TreeNode subtree = y.getLeft();

        y.setLeft(x);
        x.setRight(subtree);

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // ==========================================
    // TRAVERSAL
    // ==========================================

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
            System.out.println("AVL Tree masih kosong.");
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
    // SIZE DAN VALIDASI
    // ==========================================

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

        if (hitungNode(root) != size) {
            return false;
        }

        return validasiAVL(root, null, null).valid;
    }

    private int hitungNode(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return 1
                + hitungNode(node.getLeft())
                + hitungNode(node.getRight());
    }

    private ValidationResult validasiAVL(
            TreeNode node,
            String minimum,
            String maksimum) {

        if (node == null) {
            return new ValidationResult(true, 0);
        }

        String key = node.getData().getCaseId();

        if (minimum != null
                && key.compareToIgnoreCase(minimum) <= 0) {
            return new ValidationResult(false, 0);
        }

        if (maksimum != null
                && key.compareToIgnoreCase(maksimum) >= 0) {
            return new ValidationResult(false, 0);
        }

        ValidationResult kiri = validasiAVL(
                node.getLeft(), minimum, key
        );

        ValidationResult kanan = validasiAVL(
                node.getRight(), key, maksimum
        );

        int tinggi = 1 + Math.max(
                kiri.height, kanan.height
        );

        boolean seimbang = Math.abs(
                kiri.height - kanan.height
        ) <= 1;

        boolean tinggiSesuai = node.getHeight() == tinggi;

        return new ValidationResult(
                kiri.valid && kanan.valid
                        && seimbang && tinggiSesuai,
                tinggi
        );
    }

    private static class ValidationResult {

        private final boolean valid;
        private final int height;

        private ValidationResult(boolean valid, int height) {
            this.valid = valid;
            this.height = height;
        }
    }

    // ==========================================
    // TAMPILKAN DATA
    // ==========================================

    private void tampilkan(TreeNode node) {

        System.out.println(
                node.getData().getCaseId()
                        + " | "
                        + node.getData().getNomorPerkara()
                        + " | Height: "
                        + node.getHeight()
                        + " | BF: "
                        + getBalanceFactor(node)
        );
    }
}
