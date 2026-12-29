
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DFSTest {

    private Graph graph;
    private DFS dfs;

    @BeforeEach
    void setUp() {

        graph = new Graph(50);
        dfs = new DFS();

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
    // TEST URUTAN DFS
    // ==========================================

    @Test
    void testDFSUrutanTraversal() {

        List<Vertex> hasil = dfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(5, hasil.size());

        assertEquals("PNBJB-001", hasil.get(0).getId());
        assertEquals("PNBJB-002", hasil.get(1).getId());
        assertEquals("PNBJB-004", hasil.get(2).getId());
        assertEquals("PNBJB-003", hasil.get(3).getId());
        assertEquals("PNBJB-005", hasil.get(4).getId());
    }

    // ==========================================
    // TEST VERTEX TIDAK DITEMUKAN
    // ==========================================

    @Test
    void testDFSVertexTidakDitemukan() {

        List<Vertex> hasil = dfs.traversal(
                graph,
                "PNBJB-999"
        );

        assertTrue(hasil.isEmpty());
    }

    @Test
    void testDFSStartIdNull() {

        List<Vertex> hasil = dfs.traversal(
                graph,
                null
        );

        assertTrue(hasil.isEmpty());
    }

    @Test
    void testDFSStartIdKosong() {

        List<Vertex> hasil = dfs.traversal(
                graph,
                ""
        );

        assertTrue(hasil.isEmpty());
    }

    // ==========================================
    // TEST GRAPH KOSONG DAN NULL
    // ==========================================

    @Test
    void testDFSGrafKosong() {

        Graph graphKosong = new Graph(50);

        List<Vertex> hasil = dfs.traversal(
                graphKosong,
                "PNBJB-001"
        );

        assertTrue(hasil.isEmpty());
    }

    @Test
    void testDFSGraphNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dfs.traversal(
                        null,
                        "PNBJB-001"
                )
        );
    }

    // ==========================================
    // TEST SIKLUS DAN DUPLIKASI
    // ==========================================

    @Test
    void testDFSTidakMengunjungiVertexDuaKali() {

        graph.addEdge(
                "PNBJB-004",
                "PNBJB-005",
                7
        );

        List<Vertex> hasil = dfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(5, hasil.size());

        Set<String> idDikunjungi = new HashSet<>();

        for (Vertex vertex : hasil) {
            idDikunjungi.add(vertex.getId());
        }

        assertEquals(5, idDikunjungi.size());
    }

    @Test
    void testDFSGraphMemilikiSiklus() {

        graph.addEdge("PNBJB-004", "PNBJB-005", 7);
        graph.addEdge("PNBJB-003", "PNBJB-004", 9);

        List<Vertex> hasil = dfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(5, hasil.size());

        Set<String> idDikunjungi = new HashSet<>();

        for (Vertex vertex : hasil) {
            idDikunjungi.add(vertex.getId());
        }

        assertEquals(5, idDikunjungi.size());
    }

    // ==========================================
    // TEST VERTEX TERISOLASI
    // ==========================================

    @Test
    void testDFSVertexTerisolasi() {

        graph.addVertex(
                buatVertex("PNBJB-006")
        );

        List<Vertex> hasil = dfs.traversal(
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
    void testDFSHanyaMengunjungiKomponenAwal() {

        graph.addVertex(buatVertex("PNBJB-006"));
        graph.addVertex(buatVertex("PNBJB-007"));

        graph.addEdge(
                "PNBJB-006",
                "PNBJB-007",
                5
        );

        List<Vertex> hasil = dfs.traversal(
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
    void testDFSTidakMengubahGraph() {

        int jumlahVertexAwal = graph.jumlahVertex();
        int jumlahEdgeAwal = graph.jumlahEdge();

        dfs.traversal(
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

        List<Vertex> hasil = dfs.traversal(
                graph,
                "PNBJB-001"
        );

        assertEquals(
                graph.jumlahVertex(),
                hasil.size()
        );
    }
}
