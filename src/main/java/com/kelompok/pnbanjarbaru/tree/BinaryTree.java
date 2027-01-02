package com.kelompok.pnbanjarbaru.tree;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Queue;
import java.util.Set;

public class BinaryTree<T> {

    private TreeNode<T> root;
    private int size;

    public BinaryTree() {
        root = null;
        size = 0;
    }

    // INSERT
    public void insert(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null.");
        }

        TreeNode<T> newNode = new TreeNode<>(data);

        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                size++;
                return;
            }

            queue.add(current.getLeft());

            if (current.getRight() == null) {
                current.setRight(newNode);
                size++;
                return;
            }

            queue.add(current.getRight());
        }
    }

    // SEARCH
    public boolean search(T data) {
        return searchNode(data) != null;
    }

    public TreeNode<T> searchNode(T data) {
        if (data == null || root == null) {
            return null;
        }

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();

            if (current.getData().equals(data)) {
                return current;
            }

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }

        return null;
    }

    // DELETE
    public boolean delete(T data) {
        if (data == null || root == null) {
            return false;
        }

        TreeNode<T> target = null;
        TreeNode<T> deepest = null;
        TreeNode<T> deepestParent = null;

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        Queue<TreeNode<T>> parents = new ArrayDeque<>();

        queue.add(root);
        parents.add(null);

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();
            TreeNode<T> parent = parents.poll();

            if (current.getData().equals(data)) {
                target = current;
            }

            deepest = current;
            deepestParent = parent;

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
                parents.add(current);
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
                parents.add(current);
            }
        }

        if (target == null) {
            return false;
        }

        if (target != deepest) {
            target.setData(deepest.getData());
        }

        if (deepestParent == null) {
            root = null;
        } else if (deepestParent.getLeft() == deepest) {
            deepestParent.setLeft(null);
        } else {
            deepestParent.setRight(null);
        }

        size--;
        return true;
    }

    // PREORDER
    public void preorder() {
        System.out.println("\n=== PREORDER TRAVERSAL ===");
        preorderRecursive(root);
    }

    private void preorderRecursive(TreeNode<T> node) {
        if (node == null) {
            return;
        }

        tampilkan(node.getData());
        preorderRecursive(node.getLeft());
        preorderRecursive(node.getRight());
    }

    // INORDER
    public void inorder() {
        System.out.println("\n=== INORDER TRAVERSAL ===");
        inorderRecursive(root);
    }

    private void inorderRecursive(TreeNode<T> node) {
        if (node == null) {
            return;
        }

        inorderRecursive(node.getLeft());
        tampilkan(node.getData());
        inorderRecursive(node.getRight());
    }

    // POSTORDER
    public void postorder() {
        System.out.println("\n=== POSTORDER TRAVERSAL ===");
        postorderRecursive(root);
    }

    private void postorderRecursive(TreeNode<T> node) {
        if (node == null) {
            return;
        }

        postorderRecursive(node.getLeft());
        postorderRecursive(node.getRight());
        tampilkan(node.getData());
    }

    // LEVEL ORDER
    public void levelOrder() {
        System.out.println("\n=== LEVEL ORDER TRAVERSAL ===");

        if (root == null) {
            return;
        }

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();

            tampilkan(current.getData());

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
    }

    // MENAMPILKAN DATA
    private void tampilkan(T data) {
        System.out.println(data);
    }

    // CLEAR
    public void clear() {
        root = null;
        size = 0;
    }

    // GETTER
    public TreeNode<T> getRoot() {
        return root;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // VALIDATE INVARIANT
    public boolean validateInvariant() {
        if (root == null) {
            return size == 0;
        }

        Set<TreeNode<T>> visited =
                Collections.newSetFromMap(new IdentityHashMap<>());

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        queue.add(root);

        boolean foundEmptyPosition = false;
        int count = 0;

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();

            if (!visited.add(current)) {
                return false;
            }

            count++;

            if (current.getLeft() == null) {
                foundEmptyPosition = true;
            } else {
                if (foundEmptyPosition) {
                    return false;
                }

                queue.add(current.getLeft());
            }

            if (current.getRight() == null) {
                foundEmptyPosition = true;
            } else {
                if (foundEmptyPosition) {
                    return false;
                }

                queue.add(current.getRight());
            }
        }

        return count == size;
    }

    @Override
    public String toString() {
        return "BinaryTree{size=" + size + "}";
    }
}