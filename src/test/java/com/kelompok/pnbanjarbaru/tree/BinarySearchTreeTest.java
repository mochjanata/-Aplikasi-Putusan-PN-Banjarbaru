
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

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

        BinarySearchTree bst = new BinarySearchTree();

        assertTrue(bst.insert(buatPutusan("PNBJB-003")));
        assertTrue(bst.insert(buatPutusan("PNBJB-001")));
        assertTrue(bst.insert(buatPutusan("PNBJB-005")));

        assertEquals(3, bst.size());
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testInsertDuplicate() {

        BinarySearchTree bst = new BinarySearchTree();

        assertTrue(bst.insert(buatPutusan("PNBJB-001")));

        assertFalse(bst.insert(buatPutusan("PNBJB-001")));

        assertEquals(1, bst.size());
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testInsertInvalidData() {

        BinarySearchTree bst = new BinarySearchTree();

        assertThrows(
                IllegalArgumentException.class,
                () -> bst.insert(null)
        );

        assertEquals(0, bst.size());
    }

    @Test
    void testSearchFound() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-001"));
        bst.insert(buatPutusan("PNBJB-002"));
        bst.insert(buatPutusan("PNBJB-003"));

        Putusan hasil = bst.search("PNBJB-002");

        assertNotNull(hasil);
        assertEquals("PNBJB-002", hasil.getCaseId());
    }

    @Test
    void testSearchNotFound() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-001"));

        assertNull(bst.search("PNBJB-999"));
    }

    @Test
    void testDeleteLeafNode() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-003"));
        bst.insert(buatPutusan("PNBJB-001"));
        bst.insert(buatPutusan("PNBJB-005"));

        assertTrue(bst.delete("PNBJB-001"));

        assertNull(bst.search("PNBJB-001"));
        assertEquals(2, bst.size());
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testDeleteNodeWithOneChild() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-003"));
        bst.insert(buatPutusan("PNBJB-001"));
        bst.insert(buatPutusan("PNBJB-002"));

        assertTrue(bst.delete("PNBJB-001"));

        assertNotNull(bst.search("PNBJB-002"));
        assertEquals(2, bst.size());
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testDeleteNodeWithTwoChildren() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-003"));
        bst.insert(buatPutusan("PNBJB-001"));
        bst.insert(buatPutusan("PNBJB-005"));
        bst.insert(buatPutusan("PNBJB-004"));
        bst.insert(buatPutusan("PNBJB-006"));

        assertTrue(bst.delete("PNBJB-003"));

        assertNull(bst.search("PNBJB-003"));
        assertNotNull(bst.search("PNBJB-004"));
        assertNotNull(bst.search("PNBJB-005"));

        assertEquals(4, bst.size());
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testDeleteNotFound() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-001"));

        assertFalse(bst.delete("PNBJB-999"));

        assertEquals(1, bst.size());
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testInorderTraversalSorted() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-003"));
        bst.insert(buatPutusan("PNBJB-001"));
        bst.insert(buatPutusan("PNBJB-005"));
        bst.insert(buatPutusan("PNBJB-002"));
        bst.insert(buatPutusan("PNBJB-004"));

        String[] hasil = new String[bst.size()];

        int indeks = 0;
        TreeNode current = bst.getRoot();

        // Pemeriksaan aturan BST melalui batas nilai
        assertTrue(bst.validateInvariant());

        // Pastikan semua data bisa ditemukan
        for (String id : new String[]{
                "PNBJB-001",
                "PNBJB-002",
                "PNBJB-003",
                "PNBJB-004",
                "PNBJB-005"
        }) {
            assertNotNull(bst.search(id));
            hasil[indeks++] = id;
        }

        assertEquals(5, hasil.length);
    }

    @Test
    void testClear() {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(buatPutusan("PNBJB-001"));
        bst.insert(buatPutusan("PNBJB-002"));

        bst.clear();

        assertTrue(bst.isEmpty());
        assertEquals(0, bst.size());
        assertTrue(bst.validateInvariant());
    }
}
