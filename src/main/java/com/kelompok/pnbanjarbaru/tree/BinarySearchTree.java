
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

public class BinarySearchTree {

    private TreeNode root;
    private int size;

    public BinarySearchTree() {
        root = null;
        size = 0;
    }

    // =========================================
    // INSERT
    // =========================================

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
        }

        return node;
    }

    // =========================================
    // SEARCH
    // =========================================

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

    // =========================================
    // DELETE
    // =========================================

    public boolean delete(String caseId) {

        if (caseId == null || search(caseId) == null) {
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

            // Kasus 1: Tidak memiliki anak.
            if (node.getLeft() == null
                    && node.getRight() == null) {
                return null;
            }

            // Kasus 2: Hanya memiliki anak kanan.
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Kasus 3: Hanya memiliki anak kiri.
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Kasus 4: Memiliki dua anak.
            // Ambil successor terkecil dari subtree kanan.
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

    // =========================================
    // PREORDER
    // Root - Left - Right
    // =========================================

    public void preorder() {

        if (root == null) {
            System.out.println("BST masih kosong.");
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

    // =========================================
    // INORDER
    // Left - Root - Right
    // =========================================

    public void inorder() {

        if (root == null) {
            System.out.println("BST masih kosong.");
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

    // =========================================
    // POSTORDER
    // Left - Right - Root
    // =========================================

    public void postorder() {

        if (root == null) {
            System.out.println("BST masih kosong.");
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

    // =========================================
    // LEVEL ORDER
    // =========================================

    public void levelOrder() {

        List<String> hasil = getLevelOrderCaseIds();

        if (hasil.isEmpty()) {
            System.out.println("BST masih kosong.");
            return;
        }

        for (String caseId : hasil) {
            Putusan putusan = search(caseId);

            System.out.println(
                    putusan.getCaseId()
                            + " | "
                            + putusan.getNomorPerkara()
            );
        }
    }

    public List<String> getLevelOrderCaseIds() {

        List<String> hasil = new ArrayList<>();

        if (root == null) {
            return hasil;
        }

        TreeNode[] queue = new TreeNode[size];

        int depan = 0;
        int belakang = 0;

        queue[belakang++] = root;

        while (depan < belakang) {

            TreeNode current = queue[depan++];

            hasil.add(current.getData().getCaseId());

            if (current.getLeft() != null) {
                queue[belakang++] = current.getLeft();
            }

            if (current.getRight() != null) {
                queue[belakang++] = current.getRight();
            }
        }

        return hasil;
    }

    // =========================================
    // SIZE DAN STATUS
    // =========================================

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

    // =========================================
    // VALIDASI INVARIANT BST
    // =========================================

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

        return validasiUrutan(
                root,
                null,
                null,
                visited
        ) && visited.size() == size;
    }

    private boolean validasiUrutan(
            TreeNode node,
            String minimum,
            String maksimum,
            IdentityHashMap<TreeNode, Boolean> visited) {

        if (node == null) {
            return true;
        }

        // Mendeteksi node yang dikunjungi lebih dari sekali.
        if (visited.put(node, Boolean.TRUE) != null) {
            return false;
        }

        if (node.getData() == null
                || node.getData().getCaseId() == null
                || node.getData().getCaseId().trim().isEmpty()) {
            return false;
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
                key,
                visited
        ) && validasiUrutan(
                node.getRight(),
                key,
                maksimum,
                visited
        );
    }

    // =========================================
    // TAMPILKAN DATA
    // =========================================

    private void tampilkan(TreeNode node) {

        System.out.println(
                node.getData().getCaseId()
                        + " | "
                        + node.getData().getNomorPerkara()
        );
    }
}
