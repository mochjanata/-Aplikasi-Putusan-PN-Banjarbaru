
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Implementasi algoritma Kruskal untuk mencari
 * Minimum Spanning Tree (MST) atau Minimum
 * Spanning Forest pada graph tidak terhubung.
 *
 * Pengurutan edge menggunakan Insertion Sort.
 * Deteksi siklus menggunakan Disjoint Set.
 * Pemetaan vertex menggunakan custom Hash Table.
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
            if (selectedEdges == null || rejectedEdges == null) {
                throw new IllegalArgumentException(
                        "Daftar edge tidak boleh null."
                );
            }

            if (!Double.isFinite(totalWeight) || totalWeight < 0) {
                throw new IllegalArgumentException(
                        "Total bobot tidak valid."
                );
            }

            if (jumlahKomponen < 0) {
                throw new IllegalArgumentException(
                        "Jumlah komponen tidak boleh negatif."
                );
            }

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
     * Node custom Hash Table.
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
     * Custom Hash Table untuk memetakan caseId
     * menjadi indeks vertex.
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

            if (key == null || key.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Key tidak boleh kosong."
                );
            }

            int index = hash(key);
            HashNode current = buckets[index];

            while (current != null) {

                if (current.key.equalsIgnoreCase(key)) {
                    throw new IllegalArgumentException(
                            "Key vertex duplikat: " + key
                    );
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

        // Salin edge agar graph asli tidak berubah.
        Edge[] sortedEdges = edges.toArray(new Edge[0]);

        // Urutkan edge berdasarkan bobot dan ID.
        insertionSort(sortedEdges);

        // Membuat Disjoint Set.
        DisjointSet disjointSet = new DisjointSet(jumlahVertex);

        // Memproses setiap edge.
        for (Edge edge : sortedEdges) {

            int indexSumber = indexTable.get(
                    edge.getSumber().getId()
            );

            int indexTujuan = indexTable.get(
                    edge.getTujuan().getId()
            );

            if (indexSumber == -1 || indexTujuan == -1) {
                throw new IllegalStateException(
                        "Vertex pada edge tidak ditemukan."
                );
            }

            // Union berhasil berarti tidak membentuk siklus.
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
     * 2. ID endpoint terkecil secara alfabetis.
     * 3. ID endpoint terbesar secara alfabetis.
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

        // Normalisasi endpoint edge pertama.
        String aPertama = endpointTerkecil(a);
        String aKedua = endpointTerbesar(a);

        // Normalisasi endpoint edge kedua.
        String bPertama = endpointTerkecil(b);
        String bKedua = endpointTerbesar(b);

        int hasilPertama = aPertama.compareToIgnoreCase(bPertama);

        if (hasilPertama != 0) {
            return hasilPertama;
        }

        return aKedua.compareToIgnoreCase(bKedua);
    }

    /**
     * Mengambil ID endpoint yang lebih kecil.
     */
    private String endpointTerkecil(Edge edge) {

        String sumber = edge.getSumber().getId();
        String tujuan = edge.getTujuan().getId();

        if (sumber.compareToIgnoreCase(tujuan) <= 0) {
            return sumber;
        }

        return tujuan;
    }

    /**
     * Mengambil ID endpoint yang lebih besar.
     */
    private String endpointTerbesar(Edge edge) {

        String sumber = edge.getSumber().getId();
        String tujuan = edge.getTujuan().getId();

        if (sumber.compareToIgnoreCase(tujuan) >= 0) {
            return sumber;
        }

        return tujuan;
    }

    /**
     * Menampilkan hasil algoritma Kruskal.
     */
    public void tampilkanHasil(Graph graph) {

        Result hasil = cariMST(graph);

        System.out.println(
                "\n===== HASIL ALGORITMA KRUSKAL ====="
        );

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

        if (graph.jumlahVertex() == 0) {

            System.out.println(
                    "Hasil               : Graph kosong"
            );

        } else if (hasil.isSpanningTree()) {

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
