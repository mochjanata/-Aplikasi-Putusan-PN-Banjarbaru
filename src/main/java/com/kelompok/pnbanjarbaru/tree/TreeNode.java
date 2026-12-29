
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.Objects;

/**
 * Node untuk struktur Binary Tree, BST, dan AVL Tree.
 *
 * Setiap node menyimpan:
 * 1. Data Putusan.
 * 2. Referensi anak kiri.
 * 3. Referensi anak kanan.
 * 4. Tinggi node untuk AVL Tree.
 */
public class TreeNode {

    private Putusan data;
    private TreeNode left;
    private TreeNode right;
    private int height;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public TreeNode(Putusan data) {

        this.data = Objects.requireNonNull(
                data,
                "Data Putusan tidak boleh null!"
        );

        this.left = null;
        this.right = null;
        this.height = 1;
    }

    // ==========================================
    // GETTER DAN SETTER DATA
    // ==========================================

    public Putusan getData() {
        return data;
    }

    public void setData(Putusan data) {

        this.data = Objects.requireNonNull(
                data,
                "Data Putusan tidak boleh null!"
        );
    }

    // ==========================================
    // GETTER DAN SETTER LEFT
    // ==========================================

    public TreeNode getLeft() {
        return left;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    // ==========================================
    // GETTER DAN SETTER RIGHT
    // ==========================================

    public TreeNode getRight() {
        return right;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }

    // ==========================================
    // GETTER DAN SETTER HEIGHT
    // ==========================================

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {

        if (height < 1) {
            throw new IllegalArgumentException(
                    "Tinggi node minimal 1."
            );
        }

        this.height = height;
    }

}
