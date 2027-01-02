package com.kelompok.pnbanjarbaru.structure.tree;

public class TreeNode<T extends Comparable<T>> {

    private T data;
    private TreeNode<T> left;
    private TreeNode<T> right;
    private int height;

    public TreeNode(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null.");
        }

        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null.");
        }
        this.data = data;
    }

    public TreeNode<T> getLeft() {
        return left;
    }

    public void setLeft(TreeNode<T> left) {
        this.left = left;
    }

    public TreeNode<T> getRight() {
        return right;
    }

    public void setRight(TreeNode<T> right) {
        this.right = right;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height < 1) {
            throw new IllegalArgumentException("Height minimal 1.");
        }
        this.height = height;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    public boolean hasLeftChild() {
        return left != null;
    }

    public boolean hasRightChild() {
        return right != null;
    }

    public int countChildren() {
        int count = 0;

        if (left != null) {
            count++;
        }

        if (right != null) {
            count++;
        }

        return count;
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}