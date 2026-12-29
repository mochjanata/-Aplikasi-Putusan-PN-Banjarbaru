
package com.kelompok.pnbanjarbaru.service;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PutusanServiceIntegrationTest {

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
}
