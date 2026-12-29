
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import com.kelompok.pnbanjarbaru.service.CsvLoader;
import com.kelompok.pnbanjarbaru.service.PutusanService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GraphMutationIntegrationTest {

    private PutusanService service;
    private GraphBuilder builder;

    @BeforeEach
    void setUp() throws IOException {

        service = new PutusanService();
        builder = new GraphBuilder();

        int jumlahData = CsvLoader.muatData(service);

        assertEquals(50, jumlahData);
        assertEquals(50, service.jumlahPutusan());
    }

    private Putusan buatPutusanBaru() {

        return new Putusan(
                "PNBJB-TEST-051",
                "999/Pid.Sus/2026/PN Bjb",
                "Pengadilan Negeri Banjarbaru",
                LocalDate.of(2026, 1, 10),
                "T-PNBJB-TEST-051",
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
    }

    // ==========================================
    // TEST KONDISI AWAL
    // ==========================================

    @Test
    void testGraphAwalMemiliki50Vertex() {

        Graph graph = builder.bangunGraph(service);

        assertEquals(50, graph.jumlahVertex());
        assertTrue(graph.validateInvariant());
    }

    // ==========================================
    // TEST DELETE
    // ==========================================

    @Test
    void testHapusPutusanDanBangunUlangGraph() {

        String caseIdTerhapus =
                service.ambilPutusan(0).getCaseId();

        Putusan terhapus = service.hapusPutusan(0);

        assertNotNull(terhapus);
        assertEquals(caseIdTerhapus, terhapus.getCaseId());

        Graph graph = builder.bangunGraph(service);

        assertEquals(49, service.jumlahPutusan());
        assertEquals(49, graph.jumlahVertex());

        assertNull(graph.searchVertex(caseIdTerhapus));
        assertTrue(graph.validateInvariant());
        assertTrue(service.validateInvariant());
    }

    // ==========================================
    // TEST INSERT
    // ==========================================

    @Test
    void testTambahPutusanSetelahMenghapusSatuData() {

        // Hapus satu data terlebih dahulu.
        service.hapusPutusan(0);

        // Tambahkan data baru.
        Putusan putusanBaru = buatPutusanBaru();

        service.tambahPutusan(putusanBaru);

        // Bangun ulang Graph.
        Graph graph = builder.bangunGraph(service);

        assertEquals(50, service.jumlahPutusan());
        assertEquals(50, graph.jumlahVertex());

        assertNotNull(
                graph.searchVertex("PNBJB-TEST-051")
        );

        assertTrue(graph.validateInvariant());
        assertTrue(service.validateInvariant());
    }

    // ==========================================
    // TEST UPDATE VONIS
    // ==========================================

    @Test
    void testUpdateVonisMemperbaruiHubunganGraph() {

        /*
         * PNBJB-001 memiliki hubungan dengan vertex lain
         * pada hasil integrasi sebelumnya.
         */

        Putusan putusan = service.cariBerdasarkanCaseId(
                "PNBJB-001"
        );

        assertNotNull(putusan);

        Graph graphSebelum = builder.bangunGraph(service);

        assertTrue(graphSebelum.searchVertex("PNBJB-001")
                != null);

        int jumlahTetanggaSebelum =
                graphSebelum.getNeighbors("PNBJB-001").size();

        assertTrue(jumlahTetanggaSebelum > 0);

        /*
         * Simulasikan perubahan data vonis.
         * Data vonis dikosongkan sehingga putusan
         * tidak lagi memenuhi syarat pembentukan edge.
         */

        putusan.setVonisBulanPerTerdakwa(new int[0]);

        Graph graphSesudah = builder.bangunGraph(service);

        assertEquals(50, graphSesudah.jumlahVertex());

        assertNotNull(
                graphSesudah.searchVertex("PNBJB-001")
        );

        assertEquals(
                0,
                graphSesudah.getNeighbors("PNBJB-001").size()
        );

        assertTrue(graphSesudah.validateInvariant());
        assertTrue(service.validateInvariant());
    }

    // ==========================================
    // TEST KONSISTENSI SETELAH PERUBAHAN
    // ==========================================

    @Test
    void testGraphTetapValidSetelahDeleteDanInsert() {

        String caseIdLama =
                service.ambilPutusan(0).getCaseId();

        service.hapusPutusan(0);

        service.tambahPutusan(buatPutusanBaru());

        Graph graph = builder.bangunGraph(service);

        assertEquals(50, graph.jumlahVertex());

        assertNull(graph.searchVertex(caseIdLama));

        assertNotNull(
                graph.searchVertex("PNBJB-TEST-051")
        );

        assertTrue(graph.validateInvariant());
        assertTrue(service.validateInvariant());
    }
}
