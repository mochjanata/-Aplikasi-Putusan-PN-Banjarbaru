
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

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

    @Test
    void testInsert() {

        BinaryTree tree = new BinaryTree();

        tree.insert(buatPutusan("PNBJB-001"));
        tree.insert(buatPutusan("PNBJB-002"));
        tree.insert(buatPutusan("PNBJB-003"));

        assertEquals(3, tree.size());
        assertFalse(tree.isEmpty());
        assertTrue(tree.validateInvariant());
    }

    @Test
    void testInsertNull() {

        BinaryTree tree = new BinaryTree();

        assertThrows(
                IllegalArgumentException.class,
                () -> tree.insert(null)
        );

        assertEquals(0, tree.size());
    }

    @Test
    void testLevelOrderStructure() {

        BinaryTree tree = new BinaryTree();

        tree.insert(buatPutusan("PNBJB-001"));
        tree.insert(buatPutusan("PNBJB-002"));
        tree.insert(buatPutusan("PNBJB-003"));
        tree.insert(buatPutusan("PNBJB-004"));
        tree.insert(buatPutusan("PNBJB-005"));

        assertEquals(
                "PNBJB-001",
                tree.getRoot().getData().getCaseId()
        );

        assertEquals(
                "PNBJB-002",
                tree.getRoot().getLeft()
                        .getData().getCaseId()
        );

        assertEquals(
                "PNBJB-003",
                tree.getRoot().getRight()
                        .getData().getCaseId()
        );

        assertEquals(5, tree.size());
        assertTrue(tree.validateInvariant());
    }

    @Test
    void testClear() {

        BinaryTree tree = new BinaryTree();

        tree.insert(buatPutusan("PNBJB-001"));
        tree.insert(buatPutusan("PNBJB-002"));

        tree.clear();

        assertEquals(0, tree.size());
        assertTrue(tree.isEmpty());
        assertTrue(tree.validateInvariant());
    }

    @Test
    void testEmptyTree() {

        BinaryTree tree = new BinaryTree();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertTrue(tree.validateInvariant());
    }
}
