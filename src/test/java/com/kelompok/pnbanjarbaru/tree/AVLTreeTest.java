
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AVLTreeTest {

    private Putusan buatPutusan(String caseId) {
        return new Putusan(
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
    }

    // ==========================================
    // INSERT DAN SEARCH
    // ==========================================

    @Test
    void testInsert() {

        AVLTree avl = new AVLTree();

        assertTrue(avl.insert(buatPutusan("PNBJB-003")));
        assertTrue(avl.insert(buatPutusan("PNBJB-002")));
        assertTrue(avl.insert(buatPutusan("PNBJB-001")));

        assertEquals(3, avl.size());
        assertTrue(avl.validateInvariant());
    }

    @Test
    void testInsertDuplicate() {

        AVLTree avl = new AVLTree();

        assertTrue(avl.insert(buatPutusan("PNBJB-001")));
        assertFalse(avl.insert(buatPutusan("PNBJB-001")));

        assertEquals(1, avl.size());
        assertTrue(avl.validateInvariant());
    }

    @Test
    void testInsertNull() {

        AVLTree avl = new AVLTree();

        assertThrows(
                IllegalArgumentException.class,
                () -> avl.insert(null)
        );

        assertEquals(0, avl.size());
    }

    @Test
    void testSearchFound() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-002"));

        Putusan hasil = avl.search("PNBJB-002");

        assertNotNull(hasil);
        assertEquals("PNBJB-002", hasil.getCaseId());
    }

    @Test
    void testSearchNotFound() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-001"));

        assertNull(avl.search("PNBJB-999"));
    }

    // ==========================================
    // ROTASI AVL
    // ==========================================

    @Test
    void testRotasiLL() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-002"));
        avl.insert(buatPutusan("PNBJB-001"));

        assertEquals(
                "PNBJB-002",
                avl.getRoot().getData().getCaseId()
        );

        assertTrue(avl.validateInvariant());
    }

    @Test
    void testRotasiRR() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-002"));
        avl.insert(buatPutusan("PNBJB-003"));

        assertEquals(
                "PNBJB-002",
                avl.getRoot().getData().getCaseId()
        );

        assertTrue(avl.validateInvariant());
    }

    @Test
    void testRotasiLR() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-002"));

        assertEquals(
                "PNBJB-002",
                avl.getRoot().getData().getCaseId()
        );

        assertTrue(avl.validateInvariant());
    }

    @Test
    void testRotasiRL() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-002"));

        assertEquals(
                "PNBJB-002",
                avl.getRoot().getData().getCaseId()
        );

        assertTrue(avl.validateInvariant());
    }

    // ==========================================
    // DELETE
    // ==========================================

    @Test
    void testDelete() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-002"));
        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-004"));

        assertTrue(avl.delete("PNBJB-002"));

        assertNull(avl.search("PNBJB-002"));
        assertEquals(3, avl.size());
        assertTrue(avl.validateInvariant());
    }

    @Test
    void testDeleteNotFound() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-001"));

        assertFalse(avl.delete("PNBJB-999"));

        assertEquals(1, avl.size());
        assertTrue(avl.validateInvariant());
    }

    // ==========================================
    // HEIGHT DAN BALANCE FACTOR
    // ==========================================

    @Test
    void testHeight() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-002"));
        avl.insert(buatPutusan("PNBJB-001"));

        assertEquals(2, avl.getHeight());
    }

    @Test
    void testBalanceFactor() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-002"));
        avl.insert(buatPutusan("PNBJB-001"));

        int balance = avl.getBalanceFactor(avl.getRoot());

        assertEquals(0, balance);
    }

    // ==========================================
    // VALIDASI DAN CLEAR
    // ==========================================

    @Test
    void testValidateInvariant() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-005"));
        avl.insert(buatPutusan("PNBJB-003"));
        avl.insert(buatPutusan("PNBJB-007"));
        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-004"));

        assertTrue(avl.validateInvariant());
        assertEquals(5, avl.size());
    }

    @Test
    void testClear() {

        AVLTree avl = new AVLTree();

        avl.insert(buatPutusan("PNBJB-001"));
        avl.insert(buatPutusan("PNBJB-002"));

        avl.clear();

        assertTrue(avl.isEmpty());
        assertEquals(0, avl.size());
        assertEquals(0, avl.getHeight());
        assertTrue(avl.validateInvariant());
    }
}
