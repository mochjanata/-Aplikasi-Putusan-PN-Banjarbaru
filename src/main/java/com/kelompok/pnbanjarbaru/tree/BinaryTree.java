
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

public class BinaryTree {

    protected TreeNode root;
    protected int size;

    public BinaryTree() {
        root = null;
        size = 0;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return size;
    }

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

        TreeNode baru = new TreeNode(data);

        if (root == null) {
            root = baru;
            size++;
            return;
        }

        TreeNode[] queue = new TreeNode[size + 1];
        int depan = 0;
        int belakang = 0;

        queue[belakang++] = root;

        while (depan < belakang) {
            TreeNode current = queue[depan++];

            if (current.getLeft() == null) {
                current.setLeft(baru);
                size++;
                return;
            } else {
                queue[belakang++] = current.getLeft();
            }

            if (current.getRight() == null) {
                current.setRight(baru);
                size++;
                return;
            } else {
                queue[belakang++] = current.getRight();
            }
        }
    }

    // Preorder: Root - Left - Right
    public void preorder() {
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

    // Inorder: Left - Root - Right
    public void inorder() {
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

    // Postorder: Left - Right - Root
    public void postorder() {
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

    // Menampilkan seluruh node secara level-order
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

    private void tampilkan(TreeNode node) {
        System.out.println(
                node.getData().getCaseId()
                        + " | "
                        + node.getData().getNomorPerkara()
        );
    }

    public boolean validateInvariant() {
        return validateNode(root) == size;
    }

    private int validateNode(TreeNode node) {
        if (node == null) {
            return 0;
        }

        return 1
                + validateNode(node.getLeft())
                + validateNode(node.getRight());
    }

    public void clear() {
        root = null;
        size = 0;
    }
}
