
package com.kelompok.pnbanjarbaru.service;

import com.kelompok.pnbanjarbaru.model.Putusan;
import com.kelompok.pnbanjarbaru.graph.Graph;
import com.kelompok.pnbanjarbaru.graph.BFS;
import com.kelompok.pnbanjarbaru.graph.DFS;
import com.kelompok.pnbanjarbaru.graph.Kruskal;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PutusanServiceIntegrationTest {

    /**
     * Membuat data putusan untuk pengujian.
     */
    private Putusan buatPutusan(String id) {

        return new Putusan(
                id,
                "123/Pid.Sus/2026/PN Bjb",
                "Pengadilan Negeri Banjarbaru",
                LocalDate.of(2026, 1, 10),
                "T-" + id,
                "Narkotika",
                1.5,
                "Pasal 112",
                "Pasal 112",
                48,
                36,
                100000000L,
                "Barang bukti",
                "Memberatkan",
                "Meringankan",
                "Halaman 1-5",
                "Terverifikasi"
        );
    }

    // ==========================================
    // SINKRONISASI STRUKTUR DATA
    // ==========================================

    @Test
    void testSinkronisasiEmpatStruktur() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        assertEquals(3, service.jumlahPutusan());
        assertEquals(3, service.getBinaryTree().size());
        assertEquals(3, service.getBinarySearchTree().size());
        assertEquals(3, service.getAVLTree().size());

        assertTrue(service.validateInvariant());
    }

    @Test
    void testHapusDataSinkron() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        service.hapusPutusan(1);

        assertEquals(2, service.jumlahPutusan());
        assertEquals(2, service.getBinaryTree().size());
        assertEquals(2, service.getBinarySearchTree().size());
        assertEquals(2, service.getAVLTree().size());

        assertNull(service.cariMenggunakanBST("PNBJB-002"));
        assertNull(service.cariMenggunakanAVL("PNBJB-002"));

        assertTrue(service.validateInvariant());
    }

    @Test
    void testTambahDataSetelahPenghapusan() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));

        service.hapusPutusan(0);

        service.tambahPutusan(buatPutusan("PNBJB-003"));

        assertEquals(2, service.jumlahPutusan());
        assertEquals(2, service.getBinaryTree().size());
        assertEquals(2, service.getBinarySearchTree().size());
        assertEquals(2, service.getAVLTree().size());

        assertNotNull(service.cariBerdasarkanCaseId("PNBJB-003"));

        assertTrue(service.validateInvariant());
    }

    @Test
    void testHapusSemuaDataSinkron() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));

        service.hapusSemuaPutusan();

        assertEquals(0, service.jumlahPutusan());
        assertEquals(0, service.getBinaryTree().size());
        assertEquals(0, service.getBinarySearchTree().size());
        assertEquals(0, service.getAVLTree().size());

        assertTrue(service.validateInvariant());
    }

    // ==========================================
    // PENGUJIAN GRAPH
    // ==========================================

    @Test
    void testJumlahVertexGraphSesuaiDataPutusan() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        Graph graph = service.bangunGraph();

        assertEquals(3, graph.jumlahVertex());
        assertEquals(service.jumlahPutusan(), graph.jumlahVertex());

        assertTrue(graph.validateInvariant());
        assertTrue(service.validateGraphInvariant());
    }

    @Test
    void testGraphBerubahSetelahPenambahanData() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));

        assertEquals(1, service.bangunGraph().jumlahVertex());

        service.tambahPutusan(buatPutusan("PNBJB-002"));

        assertEquals(2, service.bangunGraph().jumlahVertex());

        assertTrue(service.validateGraphInvariant());
    }

    @Test
    void testGraphBerubahSetelahPenghapusanData() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        assertEquals(3, service.bangunGraph().jumlahVertex());

        service.hapusPutusan(1);

        Graph graph = service.bangunGraph();

        assertEquals(2, graph.jumlahVertex());

        assertNull(graph.searchVertex("PNBJB-002"));

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testGraphKosongSetelahHapusSemuaData() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));

        service.hapusSemuaPutusan();

        Graph graph = service.bangunGraph();

        assertEquals(0, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());

        assertTrue(graph.isEmpty());
        assertTrue(graph.validateInvariant());
    }

    // ==========================================
    // PENGUJIAN BFS DAN DFS
    // ==========================================

    @Test
    void testBFSMelaluiGraphService() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        Graph graph = service.bangunGraph();

        BFS bfs = new BFS();

        assertFalse(
                bfs.traversal(graph, "PNBJB-001").isEmpty()
        );
    }

    @Test
    void testDFSMelaluiGraphService() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        Graph graph = service.bangunGraph();

        DFS dfs = new DFS();

        assertFalse(
                dfs.traversal(graph, "PNBJB-001").isEmpty()
        );
    }

    // ==========================================
    // PENGUJIAN KRUSKAL
    // ==========================================

    @Test
    void testKruskalMelaluiGraphService() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));
        service.tambahPutusan(buatPutusan("PNBJB-003"));

        Graph graph = service.bangunGraph();

        Kruskal kruskal = new Kruskal();

        Kruskal.Result hasil = kruskal.cariMST(graph);

        assertNotNull(hasil);

        assertTrue(
                hasil.getJumlahKomponen() >= 1
        );

        assertEquals(
                graph.jumlahVertex() - hasil.getJumlahKomponen(),
                hasil.getJumlahEdgeTerpilih()
        );
    }

    // ==========================================
    // PENGUJIAN PENCARIAN
    // ==========================================

    @Test
    void testPencarianDataSinkron() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));
        service.tambahPutusan(buatPutusan("PNBJB-002"));

        assertNotNull(
                service.cariBerdasarkanCaseId("PNBJB-001")
        );

        assertNotNull(
                service.cariMenggunakanBST("PNBJB-001")
        );

        assertNotNull(
                service.cariMenggunakanAVL("PNBJB-001")
        );
    }

    // ==========================================
    // PENGUJIAN DUPLIKASI
    // ==========================================

    @Test
    void testCaseIdDuplikatDitolak() {

        PutusanService service = new PutusanService();

        service.tambahPutusan(buatPutusan("PNBJB-001"));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.tambahPutusan(
                        buatPutusan("PNBJB-001")
                )
        );

        assertEquals(1, service.jumlahPutusan());

        assertTrue(service.validateInvariant());
    }
}
