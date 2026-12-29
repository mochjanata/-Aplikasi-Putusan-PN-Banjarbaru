
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi algoritma Kruskal untuk mencari
 * Minimum Spanning Tree (MST) atau Minimum
 * Spanning Forest pada graph tidak terhubung.
 *
 * Pengurutan edge dilakukan menggunakan Insertion Sort.
 * Deteksi siklus menggunakan Disjoint Set.
 */
public class Kruskal {

    /**
     * Menyimpan hasil algoritma Kruskal.
     */
    public static class Result {

        private final List<Edge> selectedEdges;
        private final List<Edge> rejectedEdges;
        private final double totalWeight;
        private final int jumlahKomponen;

        public Result(
                List<Edge> selectedEdges,
                List<Edge> rejectedEdges,
                double totalWeight,
                int jumlahKomponen
        ) {

            this.selectedEdges = new ArrayList<>(selectedEdges);
            this.rejectedEdges = new ArrayList<>(rejectedEdges);
            this.totalWeight = totalWeight;
            this.jumlahKomponen = jumlahKomponen;
        }

        public List<Edge> getSelectedEdges() {
            return new ArrayList<>(selectedEdges);
        }

        public List<Edge> getRejectedEdges() {
            return new ArrayList<>(rejectedEdges);
        }

        public double getTotalWeight() {
            return totalWeight;
        }

        public int getJumlahKomponen() {
            return jumlahKomponen;
        }

        public int getJumlahEdgeTerpilih() {
            return selectedEdges.size();
        }

        public boolean isSpanningTree() {
            return jumlahKomponen == 1;
        }

        public boolean isSpanningForest() {
            return jumlahKomponen > 1;
        }
    }

    /**
     * Menjalankan algoritma Kruskal.
     */
    public Result cariMST(Graph graph) {

        if (graph == null) {
            throw new IllegalArgumentException(
                    "Graph tidak boleh null."
            );
        }

        if (!graph.validateInvariant()) {
            throw new IllegalArgumentException(
                    "Struktur graph tidak valid."
            );
        }

        List<Vertex> vertices = graph.getVertices();
        List<Edge> edges = graph.getEdges();

        int jumlahVertex = vertices.size();

        List<Edge> selectedEdges = new ArrayList<>();
        List<Edge> rejectedEdges = new ArrayList<>();

        double totalWeight = 0;

        // Graph kosong.
        if (jumlahVertex == 0) {

            return new Result(
                    selectedEdges,
                    rejectedEdges,
                    totalWeight,
                    0
            );
        }

        // Salin edge agar graph asli tidak berubah.
        Edge[] sortedEdges = new Edge[edges.size()];

        for (int i = 0; i < edges.size(); i++) {
            sortedEdges[i] = edges.get(i);
        }

        // Urutkan edge berdasarkan bobot.
        insertionSort(sortedEdges);

        // Buat Disjoint Set.
        DisjointSet disjointSet = new DisjointSet(jumlahVertex);

        // Proses setiap edge.
        for (Edge edge : sortedEdges) {

            int indexSumber = cariIndeks(
                    vertices,
                    edge.getSumber().getId()
            );

            int indexTujuan = cariIndeks(
                    vertices,
                    edge.getTujuan().getId()
            );

            if (indexSumber == -1 || indexTujuan == -1) {
                throw new IllegalStateException(
                        "Vertex pada edge tidak ditemukan."
                );
            }

            // Jika berhasil union, edge tidak membentuk siklus.
            if (disjointSet.union(indexSumber, indexTujuan)) {

                selectedEdges.add(edge);
                totalWeight += edge.getBobot();

            } else {

                // Edge ditolak karena membentuk siklus.
                rejectedEdges.add(edge);
            }
        }

        return new Result(
                selectedEdges,
                rejectedEdges,
                totalWeight,
                disjointSet.getJumlahKomponen()
        );
    }

    /**
     * Mengurutkan edge menggunakan Insertion Sort.
     *
     * Prioritas:
     * 1. Bobot terkecil.
     * 2. ID sumber secara alfabetis.
     * 3. ID tujuan secara alfabetis.
     *
     * Aturan tambahan membuat hasil deterministik
     * ketika beberapa edge memiliki bobot sama.
     */
    private void insertionSort(Edge[] edges) {

        for (int i = 1; i < edges.length; i++) {

            Edge key = edges[i];
            int j = i - 1;

            while (j >= 0 && bandingkan(edges[j], key) > 0) {

                edges[j + 1] = edges[j];
                j--;
            }

            edges[j + 1] = key;
        }
    }

    /**
     * Membandingkan dua edge.
     */
    private int bandingkan(Edge a, Edge b) {

        int hasilBobot = Double.compare(
                a.getBobot(),
                b.getBobot()
        );

        if (hasilBobot != 0) {
            return hasilBobot;
        }

        int hasilSumber = a.getSumber().getId()
                .compareToIgnoreCase(
                        b.getSumber().getId()
                );

        if (hasilSumber != 0) {
            return hasilSumber;
        }

        return a.getTujuan().getId()
                .compareToIgnoreCase(
                        b.getTujuan().getId()
                );
    }

    /**
     * Mencari indeks vertex berdasarkan caseId.
     */
    private int cariIndeks(
            List<Vertex> vertices,
            String caseId
    ) {

        for (int i = 0; i < vertices.size(); i++) {

            if (vertices.get(i).getId().equalsIgnoreCase(caseId)) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Menampilkan hasil algoritma Kruskal.
     */
    public void tampilkanHasil(Graph graph) {

        Result hasil = cariMST(graph);

        System.out.println("\n===== HASIL ALGORITMA KRUSKAL =====");

        System.out.println("\nEDGE TERPILIH:");

        if (hasil.getSelectedEdges().isEmpty()) {
            System.out.println("Tidak ada edge terpilih.");
        }

        int nomor = 1;

        for (Edge edge : hasil.getSelectedEdges()) {

            System.out.println(
                    nomor++ + ". "
                            + edge.getSumber().getId()
                            + " -- "
                            + edge.getTujuan().getId()
                            + " | Bobot: "
                            + edge.getBobot()
            );
        }

        System.out.println("\nEDGE DITOLAK:");

        if (hasil.getRejectedEdges().isEmpty()) {
            System.out.println("Tidak ada edge yang ditolak.");
        }

        nomor = 1;

        for (Edge edge : hasil.getRejectedEdges()) {

            System.out.println(
                    nomor++ + ". "
                            + edge.getSumber().getId()
                            + " -- "
                            + edge.getTujuan().getId()
                            + " | Bobot: "
                            + edge.getBobot()
                            + " | Alasan: Membentuk siklus"
            );
        }

        System.out.println("\nRINGKASAN:");

        System.out.println(
                "Jumlah vertex       : " + graph.jumlahVertex()
        );

        System.out.println(
                "Jumlah edge awal    : " + graph.jumlahEdge()
        );

        System.out.println(
                "Edge terpilih       : "
                        + hasil.getJumlahEdgeTerpilih()
        );

        System.out.println(
                "Edge ditolak        : "
                        + hasil.getRejectedEdges().size()
        );

        System.out.println(
                "Jumlah komponen     : "
                        + hasil.getJumlahKomponen()
        );

        System.out.println(
                "Total bobot         : "
                        + hasil.getTotalWeight()
        );

        if (hasil.isSpanningTree()) {

            System.out.println(
                    "Hasil               : Minimum Spanning Tree"
            );

        } else {

            System.out.println(
                    "Hasil               : Minimum Spanning Forest"
            );
        }

        System.out.println("===================================");
    }
}
