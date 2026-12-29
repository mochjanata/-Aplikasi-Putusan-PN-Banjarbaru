
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi Depth-First Search (DFS).
 *
 * DFS menggunakan prinsip LIFO (Last In, First Out).
 * Stack dibuat sendiri menggunakan array.
 */
public class DFS {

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
        List<Vertex> vertices = graph.getVertices();

        int jumlahVertex = vertices.size();

        if (jumlahVertex == 0) {
            return hasil;
        }

        int indeksAwal = cariIndeks(vertices, startId);

        if (indeksAwal == -1) {
            return hasil;
        }

        boolean[] visited = new boolean[jumlahVertex];

        // Stack buatan sendiri menggunakan array.
        int[] stack = new int[jumlahVertex];
        int top = -1;

        // Masukkan vertex awal.
        stack[++top] = indeksAwal;
        visited[indeksAwal] = true;

        while (top >= 0) {

            // Ambil vertex paling atas.
            int currentIndex = stack[top--];

            Vertex currentVertex = vertices.get(currentIndex);

            hasil.add(currentVertex);

            List<Vertex> neighbors = graph.getNeighbors(
                    currentVertex.getId()
            );

            /*
             * Tetangga dimasukkan dari belakang ke depan.
             * Karena Stack bersifat LIFO, tetangga dengan
             * caseId terkecil akan diproses terlebih dahulu.
             */
            for (int i = neighbors.size() - 1; i >= 0; i--) {

                Vertex neighbor = neighbors.get(i);

                int neighborIndex = cariIndeks(
                        vertices,
                        neighbor.getId()
                );

                if (neighborIndex == -1) {
                    continue;
                }

                if (!visited[neighborIndex]) {

                    visited[neighborIndex] = true;

                    stack[++top] = neighborIndex;
                }
            }
        }

        return hasil;
    }

    /**
     * Mencari indeks vertex berdasarkan caseId.
     */
    private int cariIndeks(
            List<Vertex> vertices,
            String caseId
    ) {

        if (caseId == null || caseId.trim().isEmpty()) {
            return -1;
        }

        for (int i = 0; i < vertices.size(); i++) {

            if (vertices.get(i).getId().equalsIgnoreCase(caseId)) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Menampilkan hasil traversal DFS.
     */
    public void tampilkanDFS(Graph graph, String startId) {

        List<Vertex> hasil = traversal(graph, startId);

        System.out.println("\n===== HASIL DEPTH-FIRST SEARCH =====");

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
        System.out.println("Total vertex dikunjungi : " + hasil.size());
    }
}
