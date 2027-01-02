package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.LinkedList;
import java.util.Queue;

public class AVLTree {

    private TreeNode<Putusan> root;
    private int size;

    public AVLTree() {
        root = null;
        size = 0;
    }

    // ==========================================
    // INSERT
    // ==========================================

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

        updateHeight(node);

        return balance(node);
    }

    // ==========================================
    // SEARCH
    // ==========================================

    public Putusan search(String caseId) {

        TreeNode<Putusan> node = searchNode(caseId);

        return node == null ? null : node.getData();
    }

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

            if (node.getLeft() == null) {
                return node.getRight();
            }

            if (node.getRight() == null) {
                return node.getLeft();
            }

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

        updateHeight(node);

        return balance(node);
    }

    private TreeNode<Putusan> findMin(
            TreeNode<Putusan> node) {

        while (node.getLeft() != null) {
            node = node.getLeft();
        }

        return node;
    }

    // ==========================================
    // HEIGHT
    // ==========================================

    private int height(TreeNode<Putusan> node) {
        return node == null ? 0 : node.getHeight();
    }

    public int getHeight() {
        return height(root);
    }

    private void updateHeight(TreeNode<Putusan> node) {

        if (node != null) {
            node.setHeight(
                    1 + Math.max(
                            height(node.getLeft()),
                            height(node.getRight())
                    )
            );
        }
    }

    // ==========================================
    // BALANCE FACTOR
    // ==========================================

    public int getBalanceFactor(TreeNode<Putusan> node) {

        if (node == null) {
            return 0;
        }

        return height(node.getLeft())
                - height(node.getRight());
    }

    // ==========================================
    // BALANCING
    // ==========================================

    private TreeNode<Putusan> balance(
            TreeNode<Putusan> node) {

        if (node == null) {
            return null;
        }

        int balanceFactor = getBalanceFactor(node);

        // LEFT LEFT
        if (balanceFactor > 1
                && getBalanceFactor(node.getLeft()) >= 0) {

            return rotateRight(node);
        }

        // RIGHT RIGHT
        if (balanceFactor < -1
                && getBalanceFactor(node.getRight()) <= 0) {

            return rotateLeft(node);
        }

        // LEFT RIGHT
        if (balanceFactor > 1
                && getBalanceFactor(node.getLeft()) < 0) {

            node.setLeft(
                    rotateLeft(node.getLeft())
            );

            return rotateRight(node);
        }

        // RIGHT LEFT
        if (balanceFactor < -1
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

    private TreeNode<Putusan> rotateRight(
            TreeNode<Putusan> y) {

        TreeNode<Putusan> x = y.getLeft();
        TreeNode<Putusan> temp = x.getRight();

        x.setRight(y);
        y.setLeft(temp);

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // ==========================================
    // ROTASI KIRI
    // ==========================================

    private TreeNode<Putusan> rotateLeft(
            TreeNode<Putusan> x) {

        TreeNode<Putusan> y = x.getRight();
        TreeNode<Putusan> temp = y.getLeft();

        y.setLeft(x);
        x.setRight(temp);

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // ==========================================
    // PREORDER
    // ==========================================

    public void preorder() {

        System.out.println("\n=== PREORDER TRAVERSAL ===");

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

    // ==========================================
    // INORDER
    // ==========================================

    public void inorder() {

        System.out.println("\n=== INORDER TRAVERSAL ===");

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

    // ==========================================
    // POSTORDER
    // ==========================================

    public void postorder() {

        System.out.println("\n=== POSTORDER TRAVERSAL ===");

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

    // ==========================================
    // LEVEL ORDER
    // ==========================================

    public void levelOrder() {

        System.out.println("\n=== LEVEL ORDER TRAVERSAL ===");

        if (root == null) {
            return;
        }

        Queue<TreeNode<Putusan>> queue =
                new LinkedList<>();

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

    // ==========================================
    // MENAMPILKAN PUTUSAN
    // ==========================================

    private void tampilkan(Putusan putusan) {

        System.out.println(
                putusan.getCaseId()
                        + " | "
                        + putusan.getNomorPerkara()
                        + " | "
                        + putusan.getPengadilan()
        );
    }

    // ==========================================
    // CLEAR
    // ==========================================

    public void clear() {

        root = null;
        size = 0;
    }

    // ==========================================
    // GETTER
    // ==========================================

    public TreeNode<Putusan> getRoot() {
        return root;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // ==========================================
    // VALIDATE INVARIANT
    // ==========================================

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

        boolean leftValid = validateRecursive(
                node.getLeft(),
                min,
                caseId,
                count
        );

        boolean rightValid = validateRecursive(
                node.getRight(),
                caseId,
                max,
                count
        );

        int expectedHeight =
                1 + Math.max(
                        height(node.getLeft()),
                        height(node.getRight())
                );

        boolean heightValid =
                node.getHeight() == expectedHeight;

        boolean balanceValid =
                Math.abs(getBalanceFactor(node)) <= 1;

        return leftValid
                && rightValid
                && heightValid
                && balanceValid;
    }

    // ==========================================
    // TOSTRING
    // ==========================================

    @Override
    public String toString() {

        return "AVLTree{" +
                "size=" + size +
                ", height=" + getHeight() +
                '}';
    }
}