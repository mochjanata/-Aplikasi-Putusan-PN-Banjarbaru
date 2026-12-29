
package com.kelompok.pnbanjarbaru.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DisjointSetTest {

    private DisjointSet disjointSet;

    @BeforeEach
    void setUp() {
        disjointSet = new DisjointSet(5);
    }

    // ==========================================
    // TEST CONSTRUCTOR
    // ==========================================

    @Test
    void testConstructor() {

        assertEquals(5, disjointSet.getJumlahElemen());

        assertEquals(5, disjointSet.getJumlahKomponen());

        assertTrue(disjointSet.validateInvariant());
    }

    @Test
    void testConstructorJumlahNegatif() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new DisjointSet(-1)
        );
    }

    @Test
    void testConstructorKosong() {

        DisjointSet kosong = new DisjointSet(0);

        assertEquals(0, kosong.getJumlahElemen());
        assertEquals(0, kosong.getJumlahKomponen());

        assertTrue(kosong.validateInvariant());
    }

    // ==========================================
    // TEST FIND
    // ==========================================

    @Test
    void testFind() {

        assertEquals(0, disjointSet.find(0));
        assertEquals(1, disjointSet.find(1));
        assertEquals(2, disjointSet.find(2));
    }

    @Test
    void testFindIndeksTidakValid() {

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.find(10)
        );

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.find(-1)
        );
    }

    // ==========================================
    // TEST UNION
    // ==========================================

    @Test
    void testUnion() {

        assertTrue(disjointSet.union(0, 1));

        assertTrue(disjointSet.connected(0, 1));

        assertEquals(4, disjointSet.getJumlahKomponen());

        assertTrue(disjointSet.validateInvariant());
    }

    @Test
    void testUnionDuaKelompok() {

        disjointSet.union(0, 1);
        disjointSet.union(2, 3);

        assertTrue(disjointSet.union(0, 2));

        assertTrue(disjointSet.connected(0, 3));
        assertTrue(disjointSet.connected(1, 2));

        assertEquals(2, disjointSet.getJumlahKomponen());
    }

    @Test
    void testUnionDuplikat() {

        assertTrue(disjointSet.union(0, 1));

        assertFalse(disjointSet.union(0, 1));

        assertEquals(4, disjointSet.getJumlahKomponen());

        assertTrue(disjointSet.validateInvariant());
    }

    @Test
    void testUnionElemenTidakValid() {

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.union(0, 10)
        );
    }

    // ==========================================
    // TEST CONNECTED
    // ==========================================

    @Test
    void testConnectedBelumTerhubung() {

        assertFalse(disjointSet.connected(0, 1));
    }

    @Test
    void testConnectedSudahTerhubung() {

        disjointSet.union(0, 1);
        disjointSet.union(1, 2);

        assertTrue(disjointSet.connected(0, 2));
    }

    // ==========================================
    // TEST SIZE
    // ==========================================

    @Test
    void testGetSize() {

        disjointSet.union(0, 1);
        disjointSet.union(1, 2);

        assertEquals(3, disjointSet.getSize(0));
        assertEquals(3, disjointSet.getSize(1));
        assertEquals(3, disjointSet.getSize(2));

        assertEquals(1, disjointSet.getSize(3));
    }

    @Test
    void testGetSizeIndeksTidakValid() {

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.getSize(10)
        );
    }

    // ==========================================
    // TEST COMPONENT
    // ==========================================

    @Test
    void testJumlahKomponenSetelahUnion() {

        assertEquals(5, disjointSet.getJumlahKomponen());

        disjointSet.union(0, 1);

        assertEquals(4, disjointSet.getJumlahKomponen());

        disjointSet.union(2, 3);

        assertEquals(3, disjointSet.getJumlahKomponen());

        disjointSet.union(0, 2);

        assertEquals(2, disjointSet.getJumlahKomponen());
    }

    // ==========================================
    // TEST INVARIANT
    // ==========================================

    @Test
    void testValidateInvariant() {

        disjointSet.union(0, 1);
        disjointSet.union(2, 3);
        disjointSet.union(0, 2);

        assertTrue(disjointSet.validateInvariant());
    }
}
