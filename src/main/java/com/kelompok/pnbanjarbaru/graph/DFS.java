
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Implementasi Depth-First Search (DFS).
 *
 * DFS menggunakan prinsip LIFO (Last In, First Out).
 * Stack dibuat sendiri menggunakan array.
 *
 * Pencarian indeks vertex menggunakan custom hash table.
 */
public class DFS {

    /**
     * Node untuk custom hash table.
     */
    private static class HashNode {

        private final String key;
        private final int value;
        private HashNode next;

        public HashNode(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    /**
     * Custom hash table untuk memetakan caseId
     * ke indeks vertex.
     */
    private static class IndexTable {

        private final HashNode[] buckets;

        public IndexTable(int capacity) {
            buckets = new HashNode[Math.max(1, capacity)];
        }

        private int hash(String key) {
            return Math.floorMod(
                    key.toUpperCase(Locale.ROOT).hashCode(),
                    buckets.length
            );
        }

        public void put(String key, int value) {

            int index = hash(key);

            HashNode current = buckets[index];

            while (current != null) {

                if (current.key.equalsIgnoreCase(key)) {
                    return;
                }

                current = current.next;
            }

            HashNode baru = new HashNode(key, value);
            baru.next = buckets[index];
            buckets[index] = baru;
        }

        public int get(String key) {

            if (key == null || key.trim().isEmpty()) {
                return -1;
            }

            int index = hash(key);

            HashNode current = buckets[index];

            while (current != null) {

                if (current.key.equalsIgnoreCase(key)) {
                    return current.value;
                }

                current = current.next;
            }

            return -1;
        }
    }

    /**
     * Melakukan traversal DFS mulai dari vertex tertentu.
     *
     * @param graph graph yang ditelusuri
     * @param startId ID vertex awal
     * @return urutan vertex yang dikunjungi
     */
    public List<Vertex> traversal(Graph graph, String startId) {

        if (graph == null) {
            throw new IllegalArgumentException(
                    "Graph tidak boleh null."
            );
        }

        List<Vertex> hasil = new ArrayList<>();

        // Ambil seluruh vertex sebagai snapshot.
        List<Vertex> vertices = graph.getVertices();

        int jumlahVertex = vertices.size();

        if (jumlahVertex == 0) {
            return hasil;
        }

        // Membuat pemetaan caseId ke indeks vertex.
        IndexTable indexTable = new IndexTable(
                jumlahVertex * 2
        );

        for (int i = 0; i < jumlahVertex; i++) {

            indexTable.put(
                    vertices.get(i).getId(),
                    i
            );
        }

        // Cari indeks vertex awal.
        int indeksAwal = indexTable.get(startId);

        if (indeksAwal == -1) {
            return hasil;
        }

        // Menandai vertex yang sudah dikunjungi.
        boolean[] visited = new boolean[jumlahVertex];

        // Stack menggunakan array.
        int[] stack = new int[jumlahVertex];

        int top = -1;

        // Masukkan vertex awal.
        stack[++top] = indeksAwal;
        visited[indeksAwal] = true;

        // Proses Stack sampai kosong.
        while (top >= 0) {

            // Ambil vertex paling atas.
            int currentIndex = stack[top--];

            Vertex currentVertex = vertices.get(currentIndex);

            // Tambahkan ke hasil traversal.
            hasil.add(currentVertex);

            // Ambil seluruh tetangga.
            List<Vertex> neighbors = graph.getNeighbors(
                    currentVertex.getId()
            );

            /*
             * Tetangga dimasukkan dari belakang ke depan.
             *
             * Stack menggunakan LIFO sehingga tetangga
             * dengan caseId terkecil diproses terlebih dahulu.
             */
            for (int i = neighbors.size() - 1; i >= 0; i--) {

                Vertex neighbor = neighbors.get(i);

                int neighborIndex = indexTable.get(
                        neighbor.getId()
                );

                // Abaikan jika vertex tidak terdaftar.
                if (neighborIndex == -1) {
                    continue;
                }

                // Kunjungi hanya vertex yang belum dikunjungi.
                if (!visited[neighborIndex]) {

                    visited[neighborIndex] = true;

                    stack[++top] = neighborIndex;
                }
            }
        }

        return hasil;
    }

    /**
     * Menampilkan hasil traversal DFS.
     */
    public void tampilkanDFS(Graph graph, String startId) {

        List<Vertex> hasil = traversal(graph, startId);

        System.out.println(
                "\n===== HASIL DEPTH-FIRST SEARCH ====="
        );

        if (hasil.isEmpty()) {

            System.out.println(
                    "Vertex awal tidak ditemukan atau graph kosong."
            );

            return;
        }

        System.out.println("Vertex awal : " + startId);
        System.out.println("Urutan DFS  :");

        for (int i = 0; i < hasil.size(); i++) {

            Vertex vertex = hasil.get(i);

            System.out.println(
                    (i + 1) + ". " + vertex.getId()
                            + " | "
                            + vertex.getData().getNomorPerkara()
            );
        }

        System.out.println("-----------------------------------");

        System.out.println(
                "Total vertex dikunjungi : " + hasil.size()
        );
    }
}
