
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Queue;
import java.util.Set;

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

        if (data == null
                || data.getCaseId() == null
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
            TreeNode node,
            Putusan data) {

        if (node == null) {
            return new TreeNode(data);
        }

        int hasil = data.getCaseId().compareToIgnoreCase(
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

        if (caseId == null || caseId.trim().isEmpty()) {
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

        if (caseId == null
                || caseId.trim().isEmpty()
                || search(caseId) == null) {

            return false;
        }

        root = deleteRecursive(root, caseId);
        size--;

        return true;
    }

    private TreeNode deleteRecursive(
            TreeNode node,
            String caseId) {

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

            // Node tidak memiliki anak
            if (node.getLeft() == null
                    && node.getRight() == null) {
                return null;
            }

            // Node hanya memiliki anak kanan
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Node hanya memiliki anak kiri
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Node memiliki dua anak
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

        if (node == null) {
            return;
        }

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

        if (node == null) {
            return null;
        }

        int faktor = getBalanceFactor(node);

        // LL: Left-Left
        if (faktor > 1
                && getBalanceFactor(node.getLeft()) >= 0) {

            return rotateRight(node);
        }

        // LR: Left-Right
        if (faktor > 1
                && getBalanceFactor(node.getLeft()) < 0) {

            node.setLeft(
                    rotateLeft(node.getLeft())
            );

            return rotateRight(node);
        }

        // RR: Right-Right
        if (faktor < -1
                && getBalanceFactor(node.getRight()) <= 0) {

            return rotateLeft(node);
        }

        // RL: Right-Left
        if (faktor < -1
                && getBalanceFactor(node.getRight()) > 0) {

            node.setRight(
                    rotateRight(node.getRight())
            );

            return rotateLeft(node);
        }

        return node;
    }

    // ==========================================
    // ROTASI KANAN
    // ==========================================

    private TreeNode rotateRight(TreeNode y) {

        TreeNode x = y.getLeft();
        TreeNode subtree = x.getRight();

        x.setRight(y);
        y.setLeft(subtree);

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // ==========================================
    // ROTASI KIRI
    // ==========================================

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
    // PREORDER
    // Root - Left - Right
    // ==========================================

    public void preorder() {

        if (root == null) {
            System.out.println("AVL Tree masih kosong.");
            return;
        }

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

    public List<String> getPreorderCaseIds() {

        List<String> hasil = new ArrayList<>();

        kumpulkanPreorder(root, hasil);

        return hasil;
    }

    private void kumpulkanPreorder(
            TreeNode node,
            List<String> hasil) {

        if (node == null) {
            return;
        }

        hasil.add(node.getData().getCaseId());

        kumpulkanPreorder(node.getLeft(), hasil);
        kumpulkanPreorder(node.getRight(), hasil);
    }

    // ==========================================
    // INORDER
    // Left - Root - Right
    // ==========================================

    public void inorder() {

        if (root == null) {
            System.out.println("AVL Tree masih kosong.");
            return;
        }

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

    public List<String> getInorderCaseIds() {

        List<String> hasil = new ArrayList<>();

        kumpulkanInorder(root, hasil);

        return hasil;
    }

    private void kumpulkanInorder(
            TreeNode node,
            List<String> hasil) {

        if (node == null) {
            return;
        }

        kumpulkanInorder(node.getLeft(), hasil);

        hasil.add(node.getData().getCaseId());

        kumpulkanInorder(node.getRight(), hasil);
    }

    // ==========================================
    // POSTORDER
    // Left - Right - Root
    // ==========================================

    public void postorder() {

        if (root == null) {
            System.out.println("AVL Tree masih kosong.");
            return;
        }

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

    public List<String> getPostorderCaseIds() {

        List<String> hasil = new ArrayList<>();

        kumpulkanPostorder(root, hasil);

        return hasil;
    }

    private void kumpulkanPostorder(
            TreeNode node,
            List<String> hasil) {

        if (node == null) {
            return;
        }

        kumpulkanPostorder(node.getLeft(), hasil);
        kumpulkanPostorder(node.getRight(), hasil);

        hasil.add(node.getData().getCaseId());
    }

    // ==========================================
    // LEVEL ORDER
    // ==========================================

    public void levelOrder() {

        if (root == null) {
            System.out.println("AVL Tree masih kosong.");
            return;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            tampilkan(current);

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
    }

    public List<String> getLevelOrderCaseIds() {

        List<String> hasil = new ArrayList<>();

        if (root == null) {
            return hasil;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            hasil.add(current.getData().getCaseId());

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }

        return hasil;
    }

    // ==========================================
    // SIZE DAN STATUS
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

    // ==========================================
    // VALIDASI INVARIANT AVL
    // ==========================================

    public boolean validateInvariant() {

        if (size < 0) {
            return false;
        }

        if (root == null) {
            return size == 0;
        }

        if (size == 0) {
            return false;
        }

        Set<TreeNode> visited = Collections.newSetFromMap(
                new IdentityHashMap<>()
        );

        ValidationResult result = validasiAVL(
                root,
                null,
                null,
                visited
        );

        return result.valid && result.count == size;
    }

    private ValidationResult validasiAVL(
            TreeNode node,
            String minimum,
            String maksimum,
            Set<TreeNode> visited) {

        if (node == null) {
            return new ValidationResult(true, 0, 0);
        }

        // Mendeteksi node berulang atau siklus
        if (!visited.add(node)) {
            return new ValidationResult(false, 0, 0);
        }

        // Memeriksa data node
        if (node.getData() == null
                || node.getData().getCaseId() == null
                || node.getData().getCaseId().trim().isEmpty()) {

            return new ValidationResult(false, 0, 0);
        }

        String key = node.getData().getCaseId();

        // Memeriksa urutan BST
        if (minimum != null
                && key.compareToIgnoreCase(minimum) <= 0) {

            return new ValidationResult(false, 0, 0);
        }

        if (maksimum != null
                && key.compareToIgnoreCase(maksimum) >= 0) {

            return new ValidationResult(false, 0, 0);
        }

        ValidationResult kiri = validasiAVL(
                node.getLeft(),
                minimum,
                key,
                visited
        );

        ValidationResult kanan = validasiAVL(
                node.getRight(),
                key,
                maksimum,
                visited
        );

        int tinggi = 1 + Math.max(
                kiri.height,
                kanan.height
        );

        int jumlahNode = 1 + kiri.count + kanan.count;

        // Memeriksa keseimbangan AVL
        boolean seimbang = Math.abs(
                kiri.height - kanan.height
        ) <= 1;

        // Memeriksa tinggi yang tersimpan
        boolean tinggiSesuai = node.getHeight() == tinggi;

        boolean valid = kiri.valid
                && kanan.valid
                && seimbang
                && tinggiSesuai;

        return new ValidationResult(
                valid,
                tinggi,
                jumlahNode
        );
    }

    private static class ValidationResult {

        private final boolean valid;
        private final int height;
        private final int count;

        private ValidationResult(
                boolean valid,
                int height,
                int count) {

            this.valid = valid;
            this.height = height;
            this.count = count;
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
