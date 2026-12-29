
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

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

    @Test
    void testKruskalTotalBobot() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        // Bobot minimum: 4 + 5 + 10 = 19.
        assertEquals(19.0, hasil.getTotalWeight(), 0.000001);
    }

    @Test
    void testJumlahEdgeTerpilih() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        // Graph terhubung dengan 4 vertex harus memiliki 3 edge.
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

        // Graph memiliki 5 edge, 3 dipilih, 2 ditolak.
        assertEquals(2, hasil.getRejectedEdges().size());
    }

    @Test
    void testGraphKosong() {

        Graph kosong = new Graph(50);

        Kruskal.Result hasil = kruskal.cariMST(kosong);

        assertEquals(0, hasil.getJumlahEdgeTerpilih());
        assertEquals(0, hasil.getTotalWeight(), 0.000001);
        assertEquals(0, hasil.getJumlahKomponen());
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
    void testGraphSatuVertex() {

        Graph satuVertex = new Graph(50);

        satuVertex.addVertex(buatVertex("PNBJB-001"));

        Kruskal.Result hasil = kruskal.cariMST(satuVertex);

        assertTrue(hasil.isSpanningTree());
        assertEquals(0, hasil.getJumlahEdgeTerpilih());
        assertEquals(1, hasil.getJumlahKomponen());
    }

    @Test
    void testGraphNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> kruskal.cariMST(null)
        );
    }

    @Test
    void testGraphTidakBerubahSetelahKruskal() {

        int jumlahVertexAwal = graph.jumlahVertex();
        int jumlahEdgeAwal = graph.jumlahEdge();

        kruskal.cariMST(graph);

        assertEquals(jumlahVertexAwal, graph.jumlahVertex());
        assertEquals(jumlahEdgeAwal, graph.jumlahEdge());
        assertTrue(graph.validateInvariant());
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

            assertTrue(ds.union(a, b));
        }

        assertEquals(
                graph.jumlahVertex() - hasil.getJumlahKomponen(),
                hasil.getJumlahEdgeTerpilih()
        );
    }

    private int indeksVertex(Graph graph, String id) {

        for (int i = 0; i < graph.getVertices().size(); i++) {

            if (graph.getVertices().get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }
}
