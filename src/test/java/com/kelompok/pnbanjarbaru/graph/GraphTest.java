
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    private Graph graph;

    @BeforeEach
    void setUp() {
        graph = new Graph(50);
    }

    /**
     * Membuat objek Vertex untuk pengujian.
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

    // ==========================================
    // TEST CONSTRUCTOR
    // ==========================================

    @Test
    void testConstructor() {

        assertEquals(50, graph.getKapasitas());
        assertEquals(0, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());
        assertTrue(graph.isEmpty());
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testConstructorKapasitasTidakValid() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Graph(0)
        );
    }

    // ==========================================
    // TEST ADD VERTEX
    // ==========================================

    @Test
    void testAddVertex() {

        Vertex vertex = buatVertex("PNBJB-001");

        assertTrue(graph.addVertex(vertex));
        assertEquals(1, graph.jumlahVertex());

        assertNotNull(graph.searchVertex("PNBJB-001"));
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testAddVertexDuplikat() {

        Vertex vertex1 = buatVertex("PNBJB-001");
        Vertex vertex2 = buatVertex("PNBJB-001");

        assertTrue(graph.addVertex(vertex1));
        assertFalse(graph.addVertex(vertex2));

        assertEquals(1, graph.jumlahVertex());
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testAddVertexSampaiKapasitasPenuh() {

        for (int i = 1; i <= 50; i++) {

            String id = String.format("PNBJB-%03d", i);

            assertTrue(graph.addVertex(buatVertex(id)));
        }

        assertEquals(50, graph.jumlahVertex());
        assertTrue(graph.validateInvariant());

        assertThrows(
                IllegalStateException.class,
                () -> graph.addVertex(
                        buatVertex("PNBJB-051")
                )
        );
    }

    // ==========================================
    // TEST SEARCH VERTEX
    // ==========================================

    @Test
    void testSearchVertexDitemukan() {

        graph.addVertex(buatVertex("PNBJB-001"));

        Vertex hasil = graph.searchVertex("PNBJB-001");

        assertNotNull(hasil);
        assertEquals("PNBJB-001", hasil.getId());
    }

    @Test
    void testSearchVertexTidakDitemukan() {

        assertNull(graph.searchVertex("PNBJB-999"));
    }

    // ==========================================
    // TEST ADD EDGE
    // ==========================================

    @Test
    void testAddEdge() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));

        assertTrue(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        5
                )
        );

        assertEquals(1, graph.jumlahEdge());

        assertEquals(
                5,
                graph.getWeight(
                        "PNBJB-001",
                        "PNBJB-002"
                )
        );

        // Graph harus memiliki hubungan dua arah.
        assertEquals(
                5,
                graph.getWeight(
                        "PNBJB-002",
                        "PNBJB-001"
                )
        );

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testAddEdgeDuplikat() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));

        assertTrue(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        5
                )
        );

        assertFalse(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        10
                )
        );

        assertEquals(1, graph.jumlahEdge());
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testAddEdgeVertexTidakAda() {

        graph.addVertex(buatVertex("PNBJB-001"));

        assertFalse(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        5
                )
        );

        assertEquals(0, graph.jumlahEdge());
    }

    @Test
    void testAddEdgeBobotTidakValid() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));

        assertFalse(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        0
                )
        );

        assertFalse(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        -5
                )
        );

        assertFalse(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-002",
                        Double.NaN
                )
        );

        assertEquals(0, graph.jumlahEdge());
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testAddEdgeKeVertexSendiri() {

        graph.addVertex(buatVertex("PNBJB-001"));

        assertFalse(
                graph.addEdge(
                        "PNBJB-001",
                        "PNBJB-001",
                        5
                )
        );

        assertEquals(0, graph.jumlahEdge());
    }

    // ==========================================
    // TEST GET NEIGHBORS
    // ==========================================

    @Test
    void testGetNeighbors() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));
        graph.addVertex(buatVertex("PNBJB-003"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);
        graph.addEdge("PNBJB-001", "PNBJB-003", 8);

        assertEquals(
                2,
                graph.getNeighbors("PNBJB-001").size()
        );

        assertEquals(
                "PNBJB-002",
                graph.getNeighbors("PNBJB-001")
                        .get(0)
                        .getId()
        );

        assertEquals(
                "PNBJB-003",
                graph.getNeighbors("PNBJB-001")
                        .get(1)
                        .getId()
        );
    }

    // ==========================================
    // TEST REMOVE EDGE
    // ==========================================

    @Test
    void testRemoveEdge() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);

        assertTrue(
                graph.removeEdge(
                        "PNBJB-001",
                        "PNBJB-002"
                )
        );

        assertEquals(0, graph.jumlahEdge());

        assertEquals(
                -1,
                graph.getWeight(
                        "PNBJB-001",
                        "PNBJB-002"
                )
        );

        assertTrue(graph.validateInvariant());
    }

    // ==========================================
    // TEST REMOVE VERTEX
    // ==========================================

    @Test
    void testRemoveVertex() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));
        graph.addVertex(buatVertex("PNBJB-003"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);
        graph.addEdge("PNBJB-002", "PNBJB-003", 8);

        assertTrue(graph.removeVertex("PNBJB-002"));

        assertEquals(2, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());

        assertNull(graph.searchVertex("PNBJB-002"));

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testRemoveVertexTidakDitemukan() {

        graph.addVertex(buatVertex("PNBJB-001"));

        assertFalse(graph.removeVertex("PNBJB-999"));

        assertEquals(1, graph.jumlahVertex());
        assertTrue(graph.validateInvariant());
    }

    // ==========================================
    // TEST GET EDGES
    // ==========================================

    @Test
    void testGetEdgesTidakDuplikat() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));
        graph.addVertex(buatVertex("PNBJB-003"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);
        graph.addEdge("PNBJB-002", "PNBJB-003", 8);

        assertEquals(2, graph.getEdges().size());
    }

    // ==========================================
    // TEST CLEAR
    // ==========================================

    @Test
    void testClear() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);

        graph.clear();

        assertEquals(0, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());

        assertTrue(graph.isEmpty());
        assertTrue(graph.validateInvariant());
    }

    // ==========================================
    // TEST INVARIANT
    // ==========================================

    @Test
    void testValidateInvariant() {

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));
        graph.addVertex(buatVertex("PNBJB-003"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);
        graph.addEdge("PNBJB-002", "PNBJB-003", 8);

        assertTrue(graph.validateInvariant());
    }
}
