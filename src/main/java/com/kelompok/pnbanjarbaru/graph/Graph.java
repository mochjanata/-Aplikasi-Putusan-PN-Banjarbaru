
package com.kelompok.pnbanjarbaru.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Implementasi Undirected Weighted Graph.
 *
 * Penyimpanan utama:
 * 1. Array untuk menyimpan vertex.
 * 2. Custom Adjacency List menggunakan linked node.
 *
 * Setiap edge memiliki hubungan dua arah.
 */
public class Graph {

    private final Vertex[] vertices;
    private final AdjacencyNode[] adjacency;

    private int jumlahVertex;
    private int jumlahEdge;

    /**
     * Node untuk menyimpan hubungan antarvertex.
     */
    private static class AdjacencyNode {

        private final Vertex vertex;
        private final double bobot;
        private AdjacencyNode next;

        public AdjacencyNode(Vertex vertex, double bobot) {
            this.vertex = vertex;
            this.bobot = bobot;
            this.next = null;
        }
    }

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    /**
     * Constructor default dengan kapasitas 50 vertex.
     */
    public Graph() {
        this(50);
    }

    /**
     * Constructor dengan kapasitas tertentu.
     */
    public Graph(int kapasitas) {

        if (kapasitas <= 0) {
            throw new IllegalArgumentException(
                    "Kapasitas graph harus lebih dari 0."
            );
        }

        vertices = new Vertex[kapasitas];
        adjacency = new AdjacencyNode[kapasitas];

        jumlahVertex = 0;
        jumlahEdge = 0;
    }

    // =====================================================
    // VERTEX
    // =====================================================

    /**
     * Menambahkan vertex ke graph.
     *
     * @return true jika berhasil.
     *         false jika vertex sudah ada.
     */
    public boolean addVertex(Vertex vertex) {

        Objects.requireNonNull(
                vertex,
                "Vertex tidak boleh null."
        );

        if (vertex.getId() == null
                || vertex.getId().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "ID vertex tidak boleh kosong."
            );
        }

        // Periksa duplikasi terlebih dahulu.
        if (searchVertex(vertex.getId()) != null) {
            return false;
        }

        // Periksa kapasitas.
        if (jumlahVertex >= vertices.length) {

            throw new IllegalStateException(
                    "Kapasitas graph sudah penuh."
            );
        }

        vertices[jumlahVertex] = vertex;
        adjacency[jumlahVertex] = null;

        jumlahVertex++;

        return true;
    }

    /**
     * Mencari vertex berdasarkan caseId.
     *
     * @return Vertex jika ditemukan, null jika tidak.
     */
    public Vertex searchVertex(String caseId) {

        if (caseId == null || caseId.trim().isEmpty()) {
            return null;
        }

        int index = indeksVertex(caseId);

        if (index == -1) {
            return null;
        }

        return vertices[index];
    }

    /**
     * Mendapatkan indeks vertex berdasarkan caseId.
     */
    private int indeksVertex(String caseId) {

        if (caseId == null) {
            return -1;
        }

        for (int i = 0; i < jumlahVertex; i++) {

            if (vertices[i].getId().equalsIgnoreCase(caseId)) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Menghapus vertex dan seluruh edge yang terhubung.
     */
    public boolean removeVertex(String caseId) {

        int index = indeksVertex(caseId);

        if (index == -1) {
            return false;
        }

        // Hapus hubungan dari vertex lain menuju vertex ini.
        for (int i = 0; i < jumlahVertex; i++) {

            if (i == index) {
                continue;
            }

            if (hapusAdjacency(i, caseId)) {
                jumlahEdge--;
            }
        }

        // Hapus adjacency milik vertex yang dihapus.
        adjacency[index] = null;

        // Geser array agar tidak ada slot kosong di tengah.
        for (int i = index; i < jumlahVertex - 1; i++) {

            vertices[i] = vertices[i + 1];
            adjacency[i] = adjacency[i + 1];
        }

        jumlahVertex--;

        // Kosongkan slot terakhir.
        vertices[jumlahVertex] = null;
        adjacency[jumlahVertex] = null;

        return true;
    }

    // =====================================================
    // EDGE
    // =====================================================

    /**
     * Menambahkan edge dua arah.
     *
     * Syarat:
     * - Kedua vertex harus tersedia.
     * - Tidak boleh menghubungkan vertex dengan dirinya sendiri.
     * - Bobot harus positif dan finite.
     * - Edge tidak boleh duplikat.
     */
    public boolean addEdge(
            String idSumber,
            String idTujuan,
            double bobot
    ) {

        int indexSumber = indeksVertex(idSumber);
        int indexTujuan = indeksVertex(idTujuan);

        if (indexSumber == -1 || indexTujuan == -1) {
            return false;
        }

        if (indexSumber == indexTujuan) {
            return false;
        }

        if (!Double.isFinite(bobot) || bobot <= 0) {
            return false;
        }

        // Pastikan edge belum tersedia di kedua sisi.
        if (cariAdjacency(indexSumber, idTujuan) != null
                || cariAdjacency(indexTujuan, idSumber) != null) {
            return false;
        }

        Vertex sumber = vertices[indexSumber];
        Vertex tujuan = vertices[indexTujuan];

        // Tambahkan hubungan dua arah.
        tambahAdjacencyTerurut(indexSumber, tujuan, bobot);
        tambahAdjacencyTerurut(indexTujuan, sumber, bobot);

        jumlahEdge++;

        return true;
    }

    /**
     * Menambahkan adjacency berdasarkan urutan caseId.
     */
    private void tambahAdjacencyTerurut(
            int index,
            Vertex vertex,
            double bobot
    ) {

        AdjacencyNode baru = new AdjacencyNode(vertex, bobot);

        // Jika list kosong atau node harus menjadi kepala.
        if (adjacency[index] == null
                || vertex.getId().compareToIgnoreCase(
                adjacency[index].vertex.getId()
        ) < 0) {

            baru.next = adjacency[index];
            adjacency[index] = baru;

            return;
        }

        AdjacencyNode current = adjacency[index];

        while (current.next != null
                && current.next.vertex.getId().compareToIgnoreCase(
                vertex.getId()
        ) < 0) {

            current = current.next;
        }

        baru.next = current.next;
        current.next = baru;
    }

    /**
     * Menghapus edge dua arah.
     */
    public boolean removeEdge(
            String idSumber,
            String idTujuan
    ) {

        int indexSumber = indeksVertex(idSumber);
        int indexTujuan = indeksVertex(idTujuan);

        if (indexSumber == -1 || indexTujuan == -1) {
            return false;
        }

        if (indexSumber == indexTujuan) {
            return false;
        }

        // Pastikan kedua hubungan tersedia sebelum perubahan.
        if (cariAdjacency(indexSumber, idTujuan) == null
                || cariAdjacency(indexTujuan, idSumber) == null) {
            return false;
        }

        hapusAdjacency(indexSumber, idTujuan);
        hapusAdjacency(indexTujuan, idSumber);

        jumlahEdge--;

        return true;
    }

    /**
     * Menghapus satu adjacency berdasarkan ID tujuan.
     */
    private boolean hapusAdjacency(
            int index,
            String idTujuan
    ) {

        AdjacencyNode current = adjacency[index];
        AdjacencyNode previous = null;

        while (current != null) {

            if (current.vertex.getId().equalsIgnoreCase(idTujuan)) {

                if (previous == null) {
                    adjacency[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    /**
     * Mencari adjacency berdasarkan ID tujuan.
     */
    private AdjacencyNode cariAdjacency(
            int index,
            String idTujuan
    ) {

        AdjacencyNode current = adjacency[index];

        while (current != null) {

            if (current.vertex.getId().equalsIgnoreCase(idTujuan)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    /**
     * Mendapatkan bobot edge.
     *
     * @return bobot jika ditemukan, -1 jika tidak ditemukan.
     */
    public double getWeight(
            String idSumber,
            String idTujuan
    ) {

        int indexSumber = indeksVertex(idSumber);
        int indexTujuan = indeksVertex(idTujuan);

        if (indexSumber == -1 || indexTujuan == -1) {
            return -1;
        }

        AdjacencyNode node = cariAdjacency(
                indexSumber,
                idTujuan
        );

        if (node == null) {
            return -1;
        }

        return node.bobot;
    }

    // =====================================================
    // NEIGHBORS
    // =====================================================

    /**
     * Mendapatkan seluruh tetangga vertex.
     *
     * Hasil merupakan salinan.
     * Urutan berdasarkan caseId.
     */
    public List<Vertex> getNeighbors(String caseId) {

        List<Vertex> hasil = new ArrayList<>();

        int index = indeksVertex(caseId);

        if (index == -1) {
            return hasil;
        }

        AdjacencyNode current = adjacency[index];

        while (current != null) {

            hasil.add(current.vertex);
            current = current.next;
        }

        return hasil;
    }

    // =====================================================
    // GET DATA
    // =====================================================

    /**
     * Mendapatkan seluruh vertex sebagai salinan.
     */
    public List<Vertex> getVertices() {

        List<Vertex> hasil = new ArrayList<>();

        for (int i = 0; i < jumlahVertex; i++) {
            hasil.add(vertices[i]);
        }

        return hasil;
    }

    /**
     * Mendapatkan seluruh edge tanpa duplikasi.
     */
    public List<Edge> getEdges() {

        List<Edge> hasil = new ArrayList<>();

        for (int i = 0; i < jumlahVertex; i++) {

            AdjacencyNode current = adjacency[i];

            while (current != null) {

                int indexTujuan = indeksVertex(
                        current.vertex.getId()
                );

                // Mengambil hanya satu arah.
                if (indexTujuan > i) {

                    hasil.add(
                            new Edge(
                                    vertices[i],
                                    current.vertex,
                                    current.bobot
                            )
                    );
                }

                current = current.next;
            }
        }

        return hasil;
    }

    // =====================================================
    // INFORMATION
    // =====================================================

    public int jumlahVertex() {
        return jumlahVertex;
    }

    public int jumlahEdge() {
        return jumlahEdge;
    }

    public int getKapasitas() {
        return vertices.length;
    }

    public boolean isEmpty() {
        return jumlahVertex == 0;
    }

    // =====================================================
    // VALIDATION
    // =====================================================

    /**
     * Memeriksa konsistensi seluruh struktur graph.
     */
    public boolean validateInvariant() {

        int totalAdjacency = 0;

        // Memeriksa vertex yang digunakan.
        for (int i = 0; i < jumlahVertex; i++) {

            if (vertices[i] == null) {
                return false;
            }

            String id = vertices[i].getId();

            if (id == null || id.trim().isEmpty()) {
                return false;
            }

            // Memeriksa duplikasi vertex.
            for (int j = i + 1; j < jumlahVertex; j++) {

                if (id.equalsIgnoreCase(vertices[j].getId())) {
                    return false;
                }
            }
        }

        // Memeriksa slot array yang tidak digunakan.
        for (int i = jumlahVertex; i < vertices.length; i++) {

            if (vertices[i] != null || adjacency[i] != null) {
                return false;
            }
        }

        // Memeriksa seluruh adjacency list.
        for (int i = 0; i < jumlahVertex; i++) {

            AdjacencyNode current = adjacency[i];
            String idSebelumnya = null;

            while (current != null) {

                totalAdjacency++;

                if (current.vertex == null) {
                    return false;
                }

                if (!Double.isFinite(current.bobot)
                        || current.bobot <= 0) {
                    return false;
                }

                String idTujuan = current.vertex.getId();

                if (idTujuan == null || idTujuan.trim().isEmpty()) {
                    return false;
                }

                if (idTujuan.equalsIgnoreCase(
                        vertices[i].getId()
                )) {
                    return false;
                }

                // Pastikan vertex tujuan masih terdaftar.
                int indexTujuan = indeksVertex(idTujuan);

                if (indexTujuan == -1) {
                    return false;
                }

                // Memeriksa urutan adjacency.
                if (idSebelumnya != null
                        && idSebelumnya.compareToIgnoreCase(
                        idTujuan
                ) >= 0) {
                    return false;
                }

                // Memeriksa adjacency duplikat.
                AdjacencyNode cek = current.next;

                while (cek != null) {

                    if (cek.vertex.getId().equalsIgnoreCase(
                            idTujuan
                    )) {
                        return false;
                    }

                    cek = cek.next;
                }

                // Memastikan edge memiliki pasangan dua arah.
                AdjacencyNode pasangan = cariAdjacency(
                        indexTujuan,
                        vertices[i].getId()
                );

                if (pasangan == null) {
                    return false;
                }

                // Bobot kedua arah harus sama.
                if (Double.compare(
                        current.bobot,
                        pasangan.bobot
                ) != 0) {
                    return false;
                }

                idSebelumnya = idTujuan;
                current = current.next;
            }
        }

        // Setiap edge memiliki dua adjacency.
        return totalAdjacency == 2 * jumlahEdge;
    }

    // =====================================================
    // CLEAR
    // =====================================================

    /**
     * Menghapus seluruh vertex dan edge.
     */
    public void clear() {

        for (int i = 0; i < jumlahVertex; i++) {

            vertices[i] = null;
            adjacency[i] = null;
        }

        jumlahVertex = 0;
        jumlahEdge = 0;
    }

    // =====================================================
    // DISPLAY
    // =====================================================

    /**
     * Menampilkan adjacency list.
     */
    public void tampilkanGraph() {

        System.out.println(
                "\n===== GRAPH PENGADILAN NEGERI BANJARBARU ====="
        );

        for (int i = 0; i < jumlahVertex; i++) {

            System.out.print(vertices[i].getId() + " -> ");

            AdjacencyNode current = adjacency[i];

            if (current == null) {

                System.out.println("(Tidak memiliki tetangga)");
                continue;
            }

            while (current != null) {

                System.out.print(
                        current.vertex.getId()
                                + " (Bobot: "
                                + current.bobot
                                + ")"
                );

                if (current.next != null) {
                    System.out.print(" -> ");
                }

                current = current.next;
            }

            System.out.println();
        }

        System.out.println("---------------------------------------------");
        System.out.println("Jumlah Vertex : " + jumlahVertex);
        System.out.println("Jumlah Edge   : " + jumlahEdge);
        System.out.println(
                "Invariant     : " + validateInvariant()
        );
    }
}
