
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class BFSTest {

    private Graph graph;
    private BFS bfs;

    @BeforeEach
    void setUp() {

        graph = new Graph(50);
        bfs = new BFS();

        graph.addVertex(buatVertex("PNBJB-001"));
        graph.addVertex(buatVertex("PNBJB-002"));
        graph.addVertex(buatVertex("PNBJB-003"));
        graph.addVertex(buatVertex("PNBJB-004"));
        graph.addVertex(buatVertex("PNBJB-005"));

        graph.addEdge("PNBJB-001", "PNBJB-002", 5);
        graph.addEdge("PNBJB-001", "PNBJB-003", 8);
        graph.addEdge("PNBJB-002", "PNBJB-004", 3);
        graph.addEdge("PNBJB-003", "PNBJB-005", 4);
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

    // ==========================================
    // TEST URUTAN BFS
    // ==========================================

    @Test
    void testBFSUrutanTraversal() {

        List<Vertex> hasil = bfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(5, hasil.size());

        assertEquals("PNBJB-001", hasil.get(0).getId());
        assertEquals("PNBJB-002", hasil.get(1).getId());
        assertEquals("PNBJB-003", hasil.get(2).getId());
        assertEquals("PNBJB-004", hasil.get(3).getId());
        assertEquals("PNBJB-005", hasil.get(4).getId());
    }

    // ==========================================
    // TEST VERTEX TIDAK DITEMUKAN
    // ==========================================

    @Test
    void testBFSVertexTidakDitemukan() {

        List<Vertex> hasil = bfs.traversal(
                graph,
                "PNBJB-999"
        );

        assertTrue(hasil.isEmpty());
    }

    @Test
    void testBFSStartIdNull() {

        List<Vertex> hasil = bfs.traversal(
                graph,
                null
        );

        assertTrue(hasil.isEmpty());
    }

    @Test
    void testBFSStartIdKosong() {

        List<Vertex> hasil = bfs.traversal(
                graph,
                ""
        );

        assertTrue(hasil.isEmpty());
    }

    // ==========================================
    // TEST GRAPH KOSONG
    // ==========================================

    @Test
    void testBFSGrafKosong() {

        Graph graphKosong = new Graph(50);

        List<Vertex> hasil = bfs.traversal(
                graphKosong,
                "PNBJB-001"
        );

        assertTrue(hasil.isEmpty());
    }

    @Test
    void testBFSGraphNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> bfs.traversal(
                        null,
                        "PNBJB-001"
                )
        );
    }

    // ==========================================
    // TEST SIKLUS DAN DUPLIKASI
    // ==========================================

    @Test
    void testBFSTidakMengunjungiVertexDuaKali() {

        graph.addEdge(
                "PNBJB-004",
                "PNBJB-005",
                7
        );

        List<Vertex> hasil = bfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(5, hasil.size());

        Set<String> idUnik = new HashSet<>();

        for (Vertex vertex : hasil) {
            idUnik.add(vertex.getId());
        }

        assertEquals(5, idUnik.size());
    }

    // ==========================================
    // TEST VERTEX TERISOLASI
    // ==========================================

    @Test
    void testBFSVertexTerisolasi() {

        graph.addVertex(
                buatVertex("PNBJB-006")
        );

        List<Vertex> hasil = bfs.traversal(
                graph,
                "PNBJB-006"
        );

        assertEquals(1, hasil.size());

        assertEquals(
                "PNBJB-006",
                hasil.get(0).getId()
        );
    }

    // ==========================================
    // TEST GRAPH TERPISAH
    // ==========================================

    @Test
    void testBFSHanyaMengunjungiKomponenAwal() {

        graph.addVertex(buatVertex("PNBJB-006"));
        graph.addVertex(buatVertex("PNBJB-007"));

        graph.addEdge(
                "PNBJB-006",
                "PNBJB-007",
                5
        );

        List<Vertex> hasil = bfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(5, hasil.size());

        for (Vertex vertex : hasil) {

            assertNotEquals(
                    "PNBJB-006",
                    vertex.getId()
            );

            assertNotEquals(
                    "PNBJB-007",
                    vertex.getId()
            );
        }
    }

    // ==========================================
    // TEST KONSISTENSI GRAPH
    // ==========================================

    @Test
    void testBFSTidakMengubahGraph() {

        int jumlahVertexAwal = graph.jumlahVertex();
        int jumlahEdgeAwal = graph.jumlahEdge();

        bfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(
                jumlahVertexAwal,
                graph.jumlahVertex()
        );

        assertEquals(
                jumlahEdgeAwal,
                graph.jumlahEdge()
        );

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testSemuaVertexTerjangkauDariVertexAwal() {

        List<Vertex> hasil = bfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(
                graph.jumlahVertex(),
                hasil.size()
        );
    }
}
