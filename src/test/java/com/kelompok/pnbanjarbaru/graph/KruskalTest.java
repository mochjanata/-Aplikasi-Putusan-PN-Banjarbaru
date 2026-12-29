
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KruskalTest {

    private Graph graph;
    private Kruskal kruskal;

    @BeforeEach
    void setUp() {

        graph = new Graph(50);
        kruskal = new Kruskal();

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));
        graph.addVertex(buatVertex("PNBJB-003"));
        graph.addVertex(buatVertex("PNBJB-004"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 10);
        graph.addEdge("PNBJB-001", "PNBJB-003", 6);
        graph.addEdge("PNBJB-001", "PNBJB-004", 5);
        graph.addEdge("PNBJB-002", "PNBJB-003", 15);
        graph.addEdge("PNBJB-003", "PNBJB-004", 4);
    }

    /**
     * Membuat vertex untuk kebutuhan pengujian.
     */
    private Vertex buatVertex(String caseId) {

        Putusan putusan = new Putusan(
                caseId,
                "123/Pid.Sus/2026/PN Bjb",
                "Pengadilan Negeri Banjarbaru",
                LocalDate.of(2026, 1, 10),
                "T-" + caseId,
                "Narkotika",
                1.5,
                "Pasal 112",
                "Pasal 112",
                48,
                36,
                100000000L,
                "Barang bukti narkotika",
                "Keadaan memberatkan",
                "Keadaan meringankan",
                "Halaman 1-5",
                "Terverifikasi"
        );

        return new Vertex(putusan);
    }

    // =====================================================
    // PENGUJIAN MST
    // =====================================================

    @Test
    void testKruskalTotalBobot() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        // Bobot minimum: 4 + 5 + 10 = 19.
        assertEquals(19.0, hasil.getTotalWeight(), 0.000001);
    }

    @Test
    void testJumlahEdgeTerpilih() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        // Graph terhubung dengan 4 vertex memiliki 3 edge MST.
        assertEquals(3, hasil.getJumlahEdgeTerpilih());
    }

    @Test
    void testGraphTerhubung() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        assertTrue(hasil.isSpanningTree());
        assertFalse(hasil.isSpanningForest());

        assertEquals(1, hasil.getJumlahKomponen());
    }

    @Test
    void testEdgeDitolakKarenaSiklus() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        // 5 edge awal, 3 dipilih, 2 ditolak.
        assertEquals(2, hasil.getRejectedEdges().size());
    }

    @Test
    void testEdgeTerpilihTidakMembentukSiklus() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        DisjointSet ds = new DisjointSet(graph.jumlahVertex());

        for (Edge edge : hasil.getSelectedEdges()) {

            int a = indeksVertex(
                    graph,
                    edge.getSumber().getId()
            );

            int b = indeksVertex(
                    graph,
                    edge.getTujuan().getId()
            );

            assertNotEquals(-1, a);
            assertNotEquals(-1, b);

            // Union harus selalu berhasil untuk edge terpilih.
            assertTrue(ds.union(a, b));
        }

        assertEquals(
                graph.jumlahVertex() - hasil.getJumlahKomponen(),
                hasil.getJumlahEdgeTerpilih()
        );

        assertTrue(ds.validateInvariant());
    }

    @Test
    void testEdgeDitolakMembentukSiklus() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        DisjointSet ds = new DisjointSet(graph.jumlahVertex());

        // Masukkan seluruh edge terpilih.
        for (Edge edge : hasil.getSelectedEdges()) {

            int a = indeksVertex(
                    graph,
                    edge.getSumber().getId()
            );

            int b = indeksVertex(
                    graph,
                    edge.getTujuan().getId()
            );

            assertNotEquals(-1, a);
            assertNotEquals(-1, b);

            assertTrue(ds.union(a, b));
        }

        // Edge yang ditolak harus menghubungkan
        // dua vertex yang sudah satu komponen.
        for (Edge edge : hasil.getRejectedEdges()) {

            int a = indeksVertex(
                    graph,
                    edge.getSumber().getId()
            );

            int b = indeksVertex(
                    graph,
                    edge.getTujuan().getId()
            );

            assertNotEquals(-1, a);
            assertNotEquals(-1, b);

            assertTrue(ds.connected(a, b));
        }

        assertTrue(ds.validateInvariant());
    }

    // =====================================================
    // GRAPH KOSONG DAN TIDAK TERHUBUNG
    // =====================================================

    @Test
    void testGraphKosong() {

        Graph kosong = new Graph(50);

        Kruskal.Result hasil = kruskal.cariMST(kosong);

        assertEquals(0, hasil.getJumlahEdgeTerpilih());
        assertEquals(0, hasil.getTotalWeight(), 0.000001);
        assertEquals(0, hasil.getJumlahKomponen());

        assertTrue(hasil.getSelectedEdges().isEmpty());
        assertTrue(hasil.getRejectedEdges().isEmpty());
    }

    @Test
    void testGraphSatuVertex() {

        Graph satuVertex = new Graph(50);

        satuVertex.addVertex(buatVertex("PNBJB-001"));

        Kruskal.Result hasil = kruskal.cariMST(satuVertex);

        assertTrue(hasil.isSpanningTree());

        assertEquals(0, hasil.getJumlahEdgeTerpilih());
        assertEquals(1, hasil.getJumlahKomponen());
        assertEquals(0, hasil.getTotalWeight(), 0.000001);
    }

    @Test
    void testGraphTidakTerhubung() {

        Graph tidakTerhubung = new Graph(50);

        tidakTerhubung.addVertex(buatVertex("PNBJB-001"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-002"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-003"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-004"));

        tidakTerhubung.addEdge(
                "PNBJB-001",
                "PNBJB-002",
                5
        );

        tidakTerhubung.addEdge(
                "PNBJB-003",
                "PNBJB-004",
                7
        );

        Kruskal.Result hasil = kruskal.cariMST(tidakTerhubung);

        assertTrue(hasil.isSpanningForest());
        assertEquals(2, hasil.getJumlahKomponen());
        assertEquals(2, hasil.getJumlahEdgeTerpilih());

        assertEquals(12.0, hasil.getTotalWeight(), 0.000001);
    }

    @Test
    void testGraphDenganVertexTerisolasi() {

        Graph tidakTerhubung = new Graph(50);

        tidakTerhubung.addVertex(buatVertex("PNBJB-001"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-002"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-003"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-004"));
        tidakTerhubung.addVertex(buatVertex("PNBJB-005"));

        tidakTerhubung.addEdge(
                "PNBJB-001",
                "PNBJB-002",
                5
        );

        tidakTerhubung.addEdge(
                "PNBJB-003",
                "PNBJB-004",
                7
        );

        // PNBJB-005 merupakan vertex terisolasi.

        Kruskal.Result hasil = kruskal.cariMST(tidakTerhubung);

        assertTrue(hasil.isSpanningForest());

        assertEquals(3, hasil.getJumlahKomponen());
        assertEquals(2, hasil.getJumlahEdgeTerpilih());

        // V - k = 5 - 3 = 2.
        assertEquals(
                tidakTerhubung.jumlahVertex()
                        - hasil.getJumlahKomponen(),
                hasil.getJumlahEdgeTerpilih()
        );

        assertEquals(12.0, hasil.getTotalWeight(), 0.000001);
    }

    // =====================================================
    // PENGUJIAN VALIDASI INPUT
    // =====================================================

    @Test
    void testGraphNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> kruskal.cariMST(null)
        );
    }

    // =====================================================
    // PENGUJIAN KONSISTENSI GRAPH
    // =====================================================

    @Test
    void testGraphTidakBerubahSetelahKruskal() {

        int jumlahVertexAwal = graph.jumlahVertex();
        int jumlahEdgeAwal = graph.jumlahEdge();

        List<Vertex> verticesAwal = graph.getVertices();
        List<Edge> edgesAwal = graph.getEdges();

        kruskal.cariMST(graph);

        assertEquals(jumlahVertexAwal, graph.jumlahVertex());
        assertEquals(jumlahEdgeAwal, graph.jumlahEdge());

        assertEquals(verticesAwal, graph.getVertices());

        List<Edge> edgesSesudah = graph.getEdges();

        assertEquals(edgesAwal.size(), edgesSesudah.size());

        for (int i = 0; i < edgesAwal.size(); i++) {

            Edge sebelum = edgesAwal.get(i);
            Edge sesudah = edgesSesudah.get(i);

            assertEquals(
                    sebelum.getSumber().getId(),
                    sesudah.getSumber().getId()
            );

            assertEquals(
                    sebelum.getTujuan().getId(),
                    sesudah.getTujuan().getId()
            );

            assertEquals(
                    sebelum.getBobot(),
                    sesudah.getBobot(),
                    0.000001
            );
        }

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testHasilMSTTidakMemilikiEdgeDuplikat() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        List<Edge> selected = hasil.getSelectedEdges();

        for (int i = 0; i < selected.size(); i++) {

            for (int j = i + 1; j < selected.size(); j++) {

                Edge a = selected.get(i);
                Edge b = selected.get(j);

                boolean sama =
                        a.getSumber().getId().equalsIgnoreCase(
                                b.getSumber().getId()
                        )
                                && a.getTujuan().getId().equalsIgnoreCase(
                                b.getTujuan().getId()
                        );

                boolean terbalik =
                        a.getSumber().getId().equalsIgnoreCase(
                                b.getTujuan().getId()
                        )
                                && a.getTujuan().getId().equalsIgnoreCase(
                                b.getSumber().getId()
                        );

                assertFalse(sama || terbalik);
            }
        }
    }

    // =====================================================
    // PENGUJIAN TIE-BREAKING
    // =====================================================

    @Test
    void testBobotSamaMenghasilkanUrutanDeterministik() {

        Graph graphSama = new Graph(50);

        graphSama.addVertex(buatVertex("PNBJB-001"));
        graphSama.addVertex(buatVertex("PNBJB-002"));
        graphSama.addVertex(buatVertex("PNBJB-003"));

        // Urutan penambahan sengaja tidak alfabetis.
        graphSama.addEdge(
                "PNBJB-002",
                "PNBJB-003",
                5
        );

        graphSama.addEdge(
                "PNBJB-001",
                "PNBJB-003",
                5
        );

        graphSama.addEdge(
                "PNBJB-001",
                "PNBJB-002",
                5
        );

        Kruskal.Result hasil = kruskal.cariMST(graphSama);

        List<Edge> selected = hasil.getSelectedEdges();

        assertEquals(2, selected.size());

        // Pasangan alfabetis pertama harus dipilih dahulu.
        assertEquals(
                "PNBJB-001",
                selected.get(0).getSumber().getId()
        );

        assertEquals(
                "PNBJB-002",
                selected.get(0).getTujuan().getId()
        );

        // Dua edge terpilih masing-masing berbobot 5.
        assertEquals(10.0, hasil.getTotalWeight(), 0.000001);
    }

    // =====================================================
    // HELPER
    // =====================================================

    /**
     * Mencari indeks vertex berdasarkan caseId.
     */
    private int indeksVertex(Graph graph, String id) {

        List<Vertex> vertices = graph.getVertices();

        for (int i = 0; i < vertices.size(); i++) {

            if (vertices.get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }
}
