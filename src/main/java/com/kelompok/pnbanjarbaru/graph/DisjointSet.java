
package com.kelompok.pnbanjarbaru.graph;

/**
 * Implementasi Disjoint Set Union (DSU)
 * atau Union-Find.
 *
 * Menggunakan:
 * 1. Array parent.
 * 2. Array size.
 * 3. Path Compression.
 * 4. Union by Size.
 *
 * Digunakan untuk mendeteksi siklus
 * dalam algoritma Kruskal.
 */
public class DisjointSet {

    private final int[] parent;
    private final int[] size;

    private int jumlahKomponen;

    /**
     * Membuat sejumlah elemen yang awalnya
     * berada dalam kelompok masing-masing.
     */
    public DisjointSet(int jumlahElemen) {

        if (jumlahElemen < 0) {
            throw new IllegalArgumentException(
                    "Jumlah elemen tidak boleh negatif."
            );
        }

        parent = new int[jumlahElemen];
        size = new int[jumlahElemen];

        jumlahKomponen = jumlahElemen;

        for (int i = 0; i < jumlahElemen; i++) {

            parent[i] = i;
            size[i] = 1;
        }
    }

    /**
     * Memeriksa apakah indeks valid.
     */
    private void validasiIndeks(int elemen) {

        if (elemen < 0 || elemen >= parent.length) {

            throw new IndexOutOfBoundsException(
                    "Indeks elemen tidak valid: " + elemen
            );
        }
    }

    /**
     * Mencari perwakilan kelompok.
     *
     * Menggunakan Path Compression.
     */
    public int find(int elemen) {

        validasiIndeks(elemen);

        if (parent[elemen] != elemen) {

            parent[elemen] = find(parent[elemen]);
        }

        return parent[elemen];
    }

    /**
     * Menggabungkan kelompok dua elemen.
     *
     * Menggunakan Union by Size.
     *
     * @return true jika berhasil digabung.
     *         false jika sudah satu kelompok.
     */
    public boolean union(int elemenA, int elemenB) {

        int rootA = find(elemenA);
        int rootB = find(elemenB);

        // Sudah berada dalam kelompok yang sama.
        if (rootA == rootB) {
            return false;
        }

        // Kelompok kecil digabung ke kelompok besar.
        if (size[rootA] < size[rootB]) {

            int sementara = rootA;
            rootA = rootB;
            rootB = sementara;
        }

        parent[rootB] = rootA;

        size[rootA] += size[rootB];

        jumlahKomponen--;

        return true;
    }

    /**
     * Memeriksa apakah dua elemen
     * berada dalam kelompok yang sama.
     */
    public boolean connected(int elemenA, int elemenB) {

        return find(elemenA) == find(elemenB);
    }

    /**
     * Mendapatkan jumlah komponen yang tersisa.
     */
    public int getJumlahKomponen() {
        return jumlahKomponen;
    }

    /**
     * Mendapatkan jumlah elemen.
     */
    public int getJumlahElemen() {
        return parent.length;
    }

    /**
     * Mendapatkan ukuran kelompok elemen.
     */
    public int getSize(int elemen) {

        int root = find(elemen);

        return size[root];
    }

    /**
     * Memeriksa konsistensi struktur Disjoint Set.
     */
    public boolean validateInvariant() {

        if (jumlahKomponen < 0
                || jumlahKomponen > parent.length) {
            return false;
        }

        int jumlahRoot = 0;

        for (int i = 0; i < parent.length; i++) {

            if (parent[i] < 0 || parent[i] >= parent.length) {
                return false;
            }

            if (size[i] < 1) {
                return false;
            }

            if (parent[i] == i) {

                jumlahRoot++;

                if (size[i] > parent.length) {
                    return false;
                }
            }
        }

        return jumlahRoot == jumlahKomponen;
    }
}
