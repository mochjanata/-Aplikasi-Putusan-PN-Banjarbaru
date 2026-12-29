
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi Breadth-First Search (BFS).
 *
 * BFS menelusuri graph berdasarkan tingkat kedekatan
 * menggunakan prinsip FIFO.
 *
 * Queue dibuat sendiri menggunakan array.
 */
public class BFS {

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

        // Ambil seluruh vertex sebagai snapshot.
        List<Vertex> vertices = graph.getVertices();

        int jumlahVertex = vertices.size();

        // Graph kosong tidak dapat ditelusuri.
        if (jumlahVertex == 0) {
            return hasil;
        }

        // Cari indeks vertex awal.
        int indeksAwal = cariIndeks(vertices, startId);

        if (indeksAwal == -1) {
            return hasil;
        }

        // Array untuk menandai vertex yang sudah dikunjungi.
        boolean[] visited = new boolean[jumlahVertex];

        // Queue menggunakan array.
        int[] queue = new int[jumlahVertex];

        int front = 0;
        int rear = 0;

        // Masukkan vertex awal.
        queue[rear++] = indeksAwal;
        visited[indeksAwal] = true;

        // Proses Queue sampai kosong.
        while (front < rear) {

            // Ambil vertex paling depan.
            int currentIndex = queue[front++];

            Vertex currentVertex = vertices.get(currentIndex);

            // Masukkan ke hasil traversal.
            hasil.add(currentVertex);

            // Ambil seluruh tetangga.
            List<Vertex> neighbors = graph.getNeighbors(
                    currentVertex.getId()
            );

            // Periksa setiap tetangga.
            for (Vertex neighbor : neighbors) {

                int neighborIndex = cariIndeks(
                        vertices,
                        neighbor.getId()
                );

                // Abaikan jika vertex tidak terdaftar.
                if (neighborIndex == -1) {
                    continue;
                }

                // Kunjungi hanya vertex yang belum dikunjungi.
                if (!visited[neighborIndex]) {

                    visited[neighborIndex] = true;

                    // Masukkan tetangga ke belakang Queue.
                    queue[rear++] = neighborIndex;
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
     * Menampilkan hasil traversal BFS.
     */
    public void tampilkanBFS(Graph graph, String startId) {

        List<Vertex> hasil = traversal(graph, startId);

        System.out.println("\n===== HASIL BREADTH-FIRST SEARCH =====");

        if (hasil.isEmpty()) {

            System.out.println(
                    "Vertex awal tidak ditemukan atau graph kosong."
            );

            return;
        }

        System.out.println("Vertex awal : " + startId);
        System.out.println("Urutan BFS  : ");

        for (int i = 0; i < hasil.size(); i++) {

            Vertex vertex = hasil.get(i);

            System.out.println(
                    (i + 1) + ". " + vertex.getId()
                            + " | "
                            + vertex.getData().getNomorPerkara()
            );
        }

        System.out.println("-------------------------------------");
        System.out.println("Total vertex dikunjungi : " + hasil.size());
    }
}
