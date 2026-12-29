package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

public class TreeNode {

    private Putusan data;
    private TreeNode left;
    private TreeNode right;
    private int height;

    public TreeNode(Putusan data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

    public Putusan getData() {
        return data;
    }

    public void setData(Putusan data) {
        this.data = data;
    }

    public TreeNode getLeft() {
        return left;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public TreeNode getRight() {
        return right;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}