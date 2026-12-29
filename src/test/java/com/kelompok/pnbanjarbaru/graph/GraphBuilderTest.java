
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import com.kelompok.pnbanjarbaru.service.PutusanService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GraphBuilderTest {

    private GraphBuilder builder;
    private PutusanService service;

    @BeforeEach
    void setUp() {

        builder = new GraphBuilder();
        service = new PutusanService();
    }

    /**
     * Membuat data putusan untuk pengujian.
     */
    private Putusan buatPutusan(
            String caseId,
            String pasal,
            int vonis
    ) {

        return new Putusan(
                caseId,
                "123/Pid.Sus/2023/PN Bjb",
                "Pengadilan Negeri Banjarbaru",
                LocalDate.of(2023, 1, 10),
                "TERDAKWA-" + caseId,
                "Narkotika",
                1.5,
                "Pasal 112",
                pasal,
                48,
                vonis,
                100000000L,
                "Barang bukti narkotika",
                "Keadaan memberatkan",
                "Keadaan meringankan",
                "Halaman 1-5",
                "Terverifikasi"
        );
    }

    // ==========================================
    // TEST GRAPH BUILDER
    // ==========================================

    @Test
    void testBangunGraphKosong() {

        Graph graph = builder.bangunGraph(service);

        assertNotNull(graph);
        assertEquals(0, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testBangunGraphDenganSatuVertex() {

        service.tambahPutusan(
                buatPutusan(
                        "PNBJB-001",
                        "Pasal 112",
                        36
                )
        );

        Graph graph = builder.bangunGraph(service);

        assertEquals(1, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());
        assertTrue(graph.validateInvariant());
    }

    @Test
    void testSemuaPutusanMenjadiVertex() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 36)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 114", 48)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-003", "Pasal 127", 24)
        );

        Graph graph = builder.bangunGraph(service);

        assertEquals(3, graph.jumlahVertex());

        assertNotNull(graph.searchVertex("PNBJB-001"));
        assertNotNull(graph.searchVertex("PNBJB-002"));
        assertNotNull(graph.searchVertex("PNBJB-003"));
    }

    @Test
    void testEdgeDibuatJikaPasalSama() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 36)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 112", 48)
        );

        Graph graph = builder.bangunGraph(service);

        assertEquals(2, graph.jumlahVertex());
        assertEquals(1, graph.jumlahEdge());

        assertEquals(
                13.0,
                graph.getWeight("PNBJB-001", "PNBJB-002"),
                0.000001
        );
    }

    @Test
    void testEdgeTidakDibuatJikaPasalBerbeda() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 36)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 114", 48)
        );

        Graph graph = builder.bangunGraph(service);

        assertEquals(2, graph.jumlahVertex());
        assertEquals(0, graph.jumlahEdge());
    }

    @Test
    void testBobotMenggunakanSelisihVonis() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 24)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 112", 60)
        );

        Graph graph = builder.bangunGraph(service);

        // Bobot = 1 + |24 - 60| = 37.
        assertEquals(
                37.0,
                graph.getWeight("PNBJB-001", "PNBJB-002"),
                0.000001
        );
    }

    @Test
    void testPasalTidakMembedakanHurufBesarKecil() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 36)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "PASAL 112", 48)
        );

        Graph graph = builder.bangunGraph(service);

        assertEquals(1, graph.jumlahEdge());
    }

    @Test
    void testVonisKosongTidakMembuatEdge() {

        Putusan pertama = buatPutusan(
                "PNBJB-001",
                "Pasal 112",
                36
        );

        Putusan kedua = buatPutusan(
                "PNBJB-002",
                "Pasal 112",
                48
        );

        // Mengosongkan nilai vonis putusan kedua.
        kedua.setVonisBulanPerTerdakwa(new int[0]);

        service.tambahPutusan(pertama);
        service.tambahPutusan(kedua);

        Graph graph = builder.bangunGraph(service);

        // Kedua putusan tetap menjadi vertex.
        assertEquals(2, graph.jumlahVertex());

        // Edge tidak dibuat karena salah satu vonis kosong.
        assertEquals(0, graph.jumlahEdge());
    }

    @Test
    void testBanyakEdgeDenganPasalSama() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 12)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 112", 24)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-003", "Pasal 112", 36)
        );

        Graph graph = builder.bangunGraph(service);

        // Tiga vertex dengan pasal sama menghasilkan
        // tiga pasangan edge.
        assertEquals(3, graph.jumlahVertex());
        assertEquals(3, graph.jumlahEdge());
    }

    @Test
    void testGraphBuilderNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> builder.bangunGraph(null)
        );
    }

    @Test
    void testGraphInvariantSetelahDibangun() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 36)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 112", 48)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-003", "Pasal 114", 60)
        );

        Graph graph = builder.bangunGraph(service);

        assertTrue(graph.validateInvariant());
    }

    @Test
    void testGraphTidakMengubahJumlahDataService() {

        service.tambahPutusan(
                buatPutusan("PNBJB-001", "Pasal 112", 36)
        );

        service.tambahPutusan(
                buatPutusan("PNBJB-002", "Pasal 112", 48)
        );

        int jumlahAwal = service.jumlahPutusan();

        builder.bangunGraph(service);

        assertEquals(jumlahAwal, service.jumlahPutusan());
        assertTrue(service.validateInvariant());
    }

    @Test
    void testGraphKapasitasLebihDari50Ditolak() {

        for (int i = 1; i <= 51; i++) {

            String caseId = String.format(
                    "PNBJB-%03d",
                    i
            );

            service.tambahPutusan(
                    buatPutusan(
                            caseId,
                            "Pasal 112",
                            36
                    )
            );
        }

        assertThrows(
                IllegalArgumentException.class,
                () -> builder.bangunGraph(service)
        );
    }
}
