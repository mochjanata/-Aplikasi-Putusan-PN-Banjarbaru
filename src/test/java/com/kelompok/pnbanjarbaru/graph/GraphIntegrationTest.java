
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.service.CsvLoader;
import com.kelompok.pnbanjarbaru.service.PutusanService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GraphIntegrationTest {

    private PutusanService service;
    private Graph graph;

    private GraphBuilder builder;
    private BFS bfs;
    private DFS dfs;
    private Kruskal kruskal;

    @BeforeEach
    void setUp() throws IOException {

        service = new PutusanService();

        builder = new GraphBuilder();
        bfs = new BFS();
        dfs = new DFS();
        kruskal = new Kruskal();

        // Memuat 50 data CSV asli.
        int jumlahData = CsvLoader.muatData(service);

        assertEquals(50, jumlahData);
        assertEquals(50, service.jumlahPutusan());

        // Membangun Graph berdasarkan dataset asli.
        graph = builder.bangunGraph(service);
    }

    // ==========================================
    // TEST IMPORT DATA
    // ==========================================

    @Test
    void testJumlahVertexSesuaiDataset() {

        assertEquals(50, graph.jumlahVertex());
    }

    @Test
    void testSeluruhCaseIdMenjadiVertex() {

        for (int i = 0; i < service.jumlahPutusan(); i++) {

            String caseId = service.ambilPutusan(i).getCaseId();

            assertNotNull(graph.searchVertex(caseId));
        }
    }

    // ==========================================
    // TEST GRAPH
    // ==========================================

    @Test
    void testGraphInvariant() {

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testJumlahEdgeTidakNegatif() {

        assertTrue(graph.jumlahEdge() >= 0);
    }

    @Test
    void testGraphTidakMengubahDataset() {

        assertEquals(50, service.jumlahPutusan());
        assertTrue(service.validateInvariant());
    }

    // ==========================================
    // TEST BFS DAN DFS
    // ==========================================

    @Test
    void testBFSDataAsli() {

        String startId = service.ambilPutusan(0).getCaseId();

        var hasil = bfs.traversal(graph, startId);

        assertFalse(hasil.isEmpty());
        assertTrue(hasil.size() <= 50);

        assertEquals(startId, hasil.get(0).getId());
    }

    @Test
    void testDFSDataAsli() {

        String startId = service.ambilPutusan(0).getCaseId();

        var hasil = dfs.traversal(graph, startId);

        assertFalse(hasil.isEmpty());
        assertTrue(hasil.size() <= 50);

        assertEquals(startId, hasil.get(0).getId());
    }

    // ==========================================
    // TEST KRUSKAL
    // ==========================================

    @Test
    void testKruskalDataAsli() {

        Kruskal.Result hasil = kruskal.cariMST(graph);

        assertNotNull(hasil);

        assertTrue(hasil.getTotalWeight() >= 0);

        assertEquals(
                graph.jumlahVertex() - hasil.getJumlahKomponen(),
                hasil.getJumlahEdgeTerpilih()
        );
    }

    @Test
    void testKruskalTidakMengubahGraphAsli() {

        int vertexAwal = graph.jumlahVertex();
        int edgeAwal = graph.jumlahEdge();

        kruskal.cariMST(graph);

        assertEquals(vertexAwal, graph.jumlahVertex());
        assertEquals(edgeAwal, graph.jumlahEdge());

        assertTrue(graph.validateInvariant());
    }

    // ==========================================
    // TEST KONSISTENSI HASIL
    // ==========================================

    @Test
    void testSemuaHasilTraversalBerisiVertexGraph() {

        String startId = service.ambilPutusan(0).getCaseId();

        var hasilBFS = bfs.traversal(graph, startId);
        var hasilDFS = dfs.traversal(graph, startId);

        for (Vertex vertex : hasilBFS) {
            assertNotNull(graph.searchVertex(vertex.getId()));
        }

        for (Vertex vertex : hasilDFS) {
            assertNotNull(graph.searchVertex(vertex.getId()));
        }
    }
}
