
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
     *
     * @param jumlahElemen jumlah elemen DSU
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
     *
     * @param elemen indeks elemen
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
     * Menggunakan Path Compression
     * untuk memperpendek jalur menuju root.
     *
     * @param elemen indeks elemen
     * @return indeks root kelompok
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
     * Kelompok yang lebih kecil digabung
     * ke kelompok yang lebih besar.
     *
     * @param elemenA elemen pertama
     * @param elemenB elemen kedua
     * @return true jika berhasil digabung,
     *         false jika sudah satu kelompok
     */
    public boolean union(int elemenA, int elemenB) {

        int rootA = find(elemenA);
        int rootB = find(elemenB);

        // Kedua elemen sudah berada dalam kelompok sama.
        if (rootA == rootB) {
            return false;
        }

        // Kelompok kecil digabung ke kelompok besar.
        if (size[rootA] < size[rootB]) {

            int sementara = rootA;
            rootA = rootB;
            rootB = sementara;
        }

        // Gabungkan root kelompok kecil.
        parent[rootB] = rootA;

        // Perbarui ukuran kelompok besar.
        size[rootA] += size[rootB];

        // Jumlah komponen berkurang satu.
        jumlahKomponen--;

        return true;
    }

    /**
     * Memeriksa apakah dua elemen
     * berada dalam kelompok yang sama.
     *
     * @param elemenA elemen pertama
     * @param elemenB elemen kedua
     * @return true jika satu kelompok
     */
    public boolean connected(int elemenA, int elemenB) {

        return find(elemenA) == find(elemenB);
    }

    /**
     * Mendapatkan jumlah komponen yang tersisa.
     *
     * @return jumlah komponen
     */
    public int getJumlahKomponen() {

        return jumlahKomponen;
    }

    /**
     * Mendapatkan jumlah seluruh elemen.
     *
     * @return jumlah elemen
     */
    public int getJumlahElemen() {

        return parent.length;
    }

    /**
     * Mendapatkan ukuran kelompok suatu elemen.
     *
     * @param elemen indeks elemen
     * @return ukuran kelompok
     */
    public int getSize(int elemen) {

        int root = find(elemen);

        return size[root];
    }

    /**
     * Memeriksa konsistensi struktur Disjoint Set.
     *
     * Memeriksa:
     * 1. Jumlah komponen valid.
     * 2. Indeks parent valid.
     * 3. Tidak terdapat siklus pada hubungan parent.
     * 4. Ukuran setiap root sesuai jumlah anggotanya.
     * 5. Jumlah root sesuai jumlah komponen.
     *
     * @return true jika struktur valid
     */
    public boolean validateInvariant() {

        if (jumlahKomponen < 0
                || jumlahKomponen > parent.length) {
            return false;
        }

        int[] jumlahAnggota = new int[parent.length];

        int jumlahRoot = 0;

        // Periksa hubungan parent dan hitung anggota root.
        for (int i = 0; i < parent.length; i++) {

            if (parent[i] < 0
                    || parent[i] >= parent.length) {
                return false;
            }

            int current = i;
            int langkah = 0;

            // Cari root tanpa mengubah struktur parent.
            while (parent[current] != current) {

                current = parent[current];
                langkah++;

                // Mencegah siklus pada hubungan parent.
                if (langkah > parent.length) {
                    return false;
                }
            }

            jumlahAnggota[current]++;
        }

        // Periksa ukuran setiap kelompok.
        for (int i = 0; i < parent.length; i++) {

            if (parent[i] == i) {

                jumlahRoot++;

                if (size[i] < 1
                        || size[i] != jumlahAnggota[i]) {
                    return false;
                }
            }
        }

        return jumlahRoot == jumlahKomponen;
    }

    /**
     * Menghapus seluruh hubungan kelompok
     * dan mengembalikan DSU ke kondisi awal.
     */
    public void reset() {

        jumlahKomponen = parent.length;

        for (int i = 0; i < parent.length; i++) {

            parent[i] = i;
            size[i] = 1;
        }
    }

    /**
     * Menampilkan informasi setiap elemen.
     */
    public void tampilkanDisjointSet() {

        System.out.println(
                "\n===== DISJOINT SET UNION ====="
        );

        for (int i = 0; i < parent.length; i++) {

            System.out.println(
                    "Elemen: " + i
                            + " | Parent: " + parent[i]
                            + " | Root: " + find(i)
                            + " | Ukuran kelompok: " + getSize(i)
            );
        }

        System.out.println(
                "Jumlah elemen   : " + getJumlahElemen()
        );

        System.out.println(
                "Jumlah komponen : " + getJumlahKomponen()
        );

        System.out.println(
                "Invariant       : " + validateInvariant()
        );

        System.out.println(
                "================================"
        );
    }
}
