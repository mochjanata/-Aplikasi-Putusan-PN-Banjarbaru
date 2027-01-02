package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {

    private TreeNode<Putusan> root;
    private int size;

    public BinarySearchTree() {
        root = null;
        size = 0;
    }

    // ==============================
    // INSERT
    // ==============================

    public boolean insert(Putusan data) {

        if (data == null || data.getCaseId() == null) {
            throw new IllegalArgumentException(
                    "Data putusan dan Case ID tidak boleh null."
            );
        }

        if (search(data.getCaseId()) != null) {
            return false;
        }

        root = insertRecursive(root, data);
        size++;

        return true;
    }

    private TreeNode<Putusan> insertRecursive(
            TreeNode<Putusan> node,
            Putusan data) {

        if (node == null) {
            return new TreeNode<>(data);
        }

        int comparison = data.getCaseId().compareTo(
                node.getData().getCaseId()
        );

        if (comparison < 0) {
            node.setLeft(
                    insertRecursive(node.getLeft(), data)
            );
        } else if (comparison > 0) {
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

        TreeNode<Putusan> current = root;

        while (current != null) {

            int comparison = caseId.compareTo(
                    current.getData().getCaseId()
            );

            if (comparison == 0) {
                return current.getData();
            } else if (comparison < 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }

        return null;
    }

    // ==============================
    // SEARCH NODE
    // ==============================

    public TreeNode<Putusan> searchNode(String caseId) {

        if (caseId == null) {
            return null;
        }

        TreeNode<Putusan> current = root;

        while (current != null) {

            int comparison = caseId.compareTo(
                    current.getData().getCaseId()
            );

            if (comparison == 0) {
                return current;
            } else if (comparison < 0) {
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

    private TreeNode<Putusan> deleteRecursive(
            TreeNode<Putusan> node,
            String caseId) {

        if (node == null) {
            return null;
        }

        int comparison = caseId.compareTo(
                node.getData().getCaseId()
        );

        if (comparison < 0) {

            node.setLeft(
                    deleteRecursive(node.getLeft(), caseId)
            );

        } else if (comparison > 0) {

            node.setRight(
                    deleteRecursive(node.getRight(), caseId)
            );

        } else {

            // Tidak mempunyai anak kiri
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Tidak mempunyai anak kanan
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Mempunyai dua anak
            TreeNode<Putusan> successor =
                    findMin(node.getRight());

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

    // ==============================
    // FIND MIN
    // ==============================

    private TreeNode<Putusan> findMin(
            TreeNode<Putusan> node) {

        while (node.getLeft() != null) {
            node = node.getLeft();
        }

        return node;
    }

    // ==============================
    // PREORDER
    // ==============================

    public void preorder() {
        System.out.println("\n=== PREORDER ===");
        preorderRecursive(root);
    }

    private void preorderRecursive(
            TreeNode<Putusan> node) {

        if (node == null) {
            return;
        }

        tampilkan(node.getData());

        preorderRecursive(node.getLeft());
        preorderRecursive(node.getRight());
    }

    // ==============================
    // INORDER
    // ==============================

    public void inorder() {
        System.out.println("\n=== INORDER ===");
        inorderRecursive(root);
    }

    private void inorderRecursive(
            TreeNode<Putusan> node) {

        if (node == null) {
            return;
        }

        inorderRecursive(node.getLeft());

        tampilkan(node.getData());

        inorderRecursive(node.getRight());
    }

    // ==============================
    // POSTORDER
    // ==============================

    public void postorder() {
        System.out.println("\n=== POSTORDER ===");
        postorderRecursive(root);
    }

    private void postorderRecursive(
            TreeNode<Putusan> node) {

        if (node == null) {
            return;
        }

        postorderRecursive(node.getLeft());
        postorderRecursive(node.getRight());

        tampilkan(node.getData());
    }

    // ==============================
    // LEVEL ORDER
    // ==============================

    public void levelOrder() {

        System.out.println("\n=== LEVEL ORDER ===");

        if (root == null) {
            return;
        }

        java.util.Queue<TreeNode<Putusan>> queue =
                new java.util.LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode<Putusan> current = queue.poll();

            tampilkan(current.getData());

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
    }

    // ==============================
    // TAMPILKAN DATA
    // ==============================

    private void tampilkan(Putusan putusan) {

        System.out.println(
                putusan.getCaseId()
                        + " | "
                        + putusan.getNomorPerkara()
                        + " | "
                        + putusan.getPengadilan()
        );
    }

    // ==============================
    // CLEAR
    // ==============================

    public void clear() {
        root = null;
        size = 0;
    }

    // ==============================
    // GETTER
    // ==============================

    public TreeNode<Putusan> getRoot() {
        return root;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // ==============================
    // VALIDATE INVARIANT
    // ==============================

    public boolean validateInvariant() {

        int[] count = {0};

        boolean valid = validateRecursive(
                root,
                null,
                null,
                count
        );

        return valid && count[0] == size;
    }

    private boolean validateRecursive(
            TreeNode<Putusan> node,
            String min,
            String max,
            int[] count) {

        if (node == null) {
            return true;
        }

        if (node.getData() == null
                || node.getData().getCaseId() == null) {
            return false;
        }

        String caseId = node.getData().getCaseId();

        if (min != null && caseId.compareTo(min) <= 0) {
            return false;
        }

        if (max != null && caseId.compareTo(max) >= 0) {
            return false;
        }

        count[0]++;

        return validateRecursive(
                node.getLeft(),
                min,
                caseId,
                count
        ) && validateRecursive(
                node.getRight(),
                caseId,
                max,
                count
        );
    }

    // ==============================
    // TOSTRING
    // ==============================

    @Override
    public String toString() {
        return "BinarySearchTree{size=" + size + "}";
    }
}