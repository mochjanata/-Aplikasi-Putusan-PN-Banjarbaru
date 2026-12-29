
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi Breadth-First Search (BFS).
 *
 * BFS menelusuri graph berdasarkan tingkat kedekatan
 * menggunakan prinsip FIFO (First In First Out).
 *
 * Queue dibuat sendiri menggunakan array.
 * Pemetaan caseId ke indeks menggunakan custom hash table.
 */
public class BFS {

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
     * Custom hash table untuk mencari indeks vertex.
     */
    private static class IndexTable {

        private final HashNode[] buckets;

        public IndexTable(int capacity) {
            buckets = new HashNode[Math.max(1, capacity)];
        }

        private int hash(String key) {
            return Math.floorMod(
                    key.toUpperCase(java.util.Locale.ROOT).hashCode(),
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
     * Melakukan BFS mulai dari caseId tertentu.
     *
     * @param graph graph yang akan ditelusuri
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

        // Ambil snapshot seluruh vertex.
        List<Vertex> vertices = graph.getVertices();

        int jumlahVertex = vertices.size();

        if (jumlahVertex == 0) {
            return hasil;
        }

        // Buat indeks caseId menggunakan custom hash table.
        IndexTable indexTable = new IndexTable(
                jumlahVertex * 2
        );

        for (int i = 0; i < jumlahVertex; i++) {
            indexTable.put(
                    vertices.get(i).getId(),
                    i
            );
        }

        // Cari vertex awal.
        int indeksAwal = indexTable.get(startId);

        if (indeksAwal == -1) {
            return hasil;
        }

        // Menandai vertex yang sudah dikunjungi.
        boolean[] visited = new boolean[jumlahVertex];

        // Queue FIFO menggunakan array.
        int[] queue = new int[jumlahVertex];

        int front = 0;
        int rear = 0;

        // Masukkan vertex awal.
        queue[rear++] = indeksAwal;
        visited[indeksAwal] = true;

        // Proses Queue.
        while (front < rear) {

            // Ambil elemen paling depan.
            int currentIndex = queue[front++];

            Vertex currentVertex = vertices.get(currentIndex);

            // Simpan hasil traversal.
            hasil.add(currentVertex);

            // Ambil tetangga vertex.
            List<Vertex> neighbors = graph.getNeighbors(
                    currentVertex.getId()
            );

            for (Vertex neighbor : neighbors) {

                int neighborIndex = indexTable.get(
                        neighbor.getId()
                );

                // Abaikan vertex yang tidak terdaftar.
                if (neighborIndex == -1) {
                    continue;
                }

                // Masukkan hanya vertex yang belum dikunjungi.
                if (!visited[neighborIndex]) {

                    visited[neighborIndex] = true;

                    queue[rear++] = neighborIndex;
                }
            }
        }

        return hasil;
    }

    /**
     * Menampilkan hasil traversal BFS.
     */
    public void tampilkanBFS(Graph graph, String startId) {

        List<Vertex> hasil = traversal(graph, startId);

        System.out.println(
                "\n===== HASIL BREADTH-FIRST SEARCH ====="
        );

        if (hasil.isEmpty()) {

            System.out.println(
                    "Vertex awal tidak ditemukan atau graph kosong."
            );

            return;
        }

        System.out.println("Vertex awal : " + startId);
        System.out.println("Urutan BFS  :");

        for (int i = 0; i < hasil.size(); i++) {

            Vertex vertex = hasil.get(i);

            System.out.println(
                    (i + 1) + ". " + vertex.getId()
                            + " | "
                            + vertex.getData().getNomorPerkara()
            );
        }

        System.out.println("-------------------------------------");

        System.out.println(
                "Total vertex dikunjungi : " + hasil.size()
        );
    }
}
