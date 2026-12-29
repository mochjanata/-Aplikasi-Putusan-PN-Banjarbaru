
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

    // 1. Menguji constructor dengan ukuran valid.
    @Test
    void testConstructorValid() {
        DisjointSet ds = new DisjointSet(5);

        assertEquals(5, ds.getJumlahElemen());
        assertEquals(5, ds.getJumlahKomponen());
        assertTrue(ds.validateInvariant());
    }

    // 2. Constructor tidak boleh menerima ukuran negatif.
    @Test
    void testConstructorUkuranNegatif() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DisjointSet(-1)
        );
    }

    // 3. Constructor dengan ukuran nol.
    @Test
    void testConstructorUkuranNol() {
        DisjointSet ds = new DisjointSet(0);

        assertEquals(0, ds.getJumlahElemen());
        assertEquals(0, ds.getJumlahKomponen());
        assertTrue(ds.validateInvariant());
    }

    // 4. Menguji find pada elemen yang belum digabungkan.
    @Test
    void testFindNormal() {
        assertEquals(0, disjointSet.find(0));
        assertEquals(1, disjointSet.find(1));
        assertEquals(2, disjointSet.find(2));
    }

    // 5. Menguji find dengan indeks tidak valid.
    @Test
    void testFindIndeksTidakValid() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.find(10)
        );
    }

    // 6. Menguji path compression.
    @Test
    void testPathCompression() {
        disjointSet.union(0, 1);
        disjointSet.union(2, 3);
        disjointSet.union(0, 2);

        int rootSebelum = disjointSet.find(3);
        int rootSesudah = disjointSet.find(3);

        assertEquals(rootSebelum, rootSesudah);
        assertTrue(disjointSet.connected(0, 3));
        assertTrue(disjointSet.validateInvariant());
    }

    // 7. Menguji union dua elemen.
    @Test
    void testUnion() {
        boolean hasil = disjointSet.union(0, 1);

        assertTrue(hasil);
        assertTrue(disjointSet.connected(0, 1));
        assertEquals(4, disjointSet.getJumlahKomponen());
    }

    // 8. Menguji union dua kelompok.
    @Test
    void testUnionDuaKelompok() {
        disjointSet.union(0, 1);
        disjointSet.union(2, 3);

        assertTrue(disjointSet.union(0, 2));

        assertTrue(disjointSet.connected(0, 1));
        assertTrue(disjointSet.connected(2, 3));
        assertTrue(disjointSet.connected(0, 3));

        assertEquals(2, disjointSet.getJumlahKomponen());
        assertTrue(disjointSet.validateInvariant());
    }

    // 9. Union elemen yang sudah berada dalam kelompok sama.
    @Test
    void testUnionDuplikat() {
        assertTrue(disjointSet.union(0, 1));

        boolean hasil = disjointSet.union(0, 1);

        assertFalse(hasil);
        assertEquals(4, disjointSet.getJumlahKomponen());
    }

    // 10. Menguji union dengan indeks tidak valid.
    @Test
    void testUnionIndeksTidakValid() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.union(0, 10)
        );
    }

    // 11. Menguji union by size.
    @Test
    void testUnionBySize() {
        disjointSet.union(0, 1);
        disjointSet.union(2, 3);

        // Menggabungkan dua kelompok berukuran 2.
        disjointSet.union(0, 2);

        assertEquals(4, disjointSet.getSize(0));
        assertEquals(4, disjointSet.getSize(1));
        assertEquals(4, disjointSet.getSize(2));
        assertEquals(4, disjointSet.getSize(3));

        // Elemen ke-4 masih menjadi kelompok tersendiri.
        assertEquals(1, disjointSet.getSize(4));

        // Terdapat dua komponen.
        assertEquals(2, disjointSet.getJumlahKomponen());

        assertTrue(disjointSet.validateInvariant());
    }

    // 12. Menguji connected untuk elemen berbeda kelompok.
    @Test
    void testConnectedFalse() {
        assertFalse(disjointSet.connected(0, 1));
    }

    // 13. Menguji connected untuk elemen satu kelompok.
    @Test
    void testConnectedTrue() {
        disjointSet.union(0, 1);

        assertTrue(disjointSet.connected(0, 1));
    }

    // 14. Menguji connected dengan indeks tidak valid.
    @Test
    void testConnectedIndeksTidakValid() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.connected(0, 10)
        );
    }

    // 15. Menguji ukuran kelompok.
    @Test
    void testGetSize() {
        disjointSet.union(0, 1);
        disjointSet.union(0, 2);

        assertEquals(3, disjointSet.getSize(0));
        assertEquals(3, disjointSet.getSize(1));
        assertEquals(3, disjointSet.getSize(2));
        assertEquals(1, disjointSet.getSize(3));
    }

    // 16. Menguji getSize dengan indeks tidak valid.
    @Test
    void testGetSizeIndeksTidakValid() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> disjointSet.getSize(10)
        );
    }

    // 17. Menguji jumlah komponen setelah union.
    @Test
    void testJumlahKomponenSetelahUnion() {
        assertEquals(5, disjointSet.getJumlahKomponen());

        disjointSet.union(0, 1);
        assertEquals(4, disjointSet.getJumlahKomponen());

        disjointSet.union(1, 2);
        assertEquals(3, disjointSet.getJumlahKomponen());

        disjointSet.union(3, 4);
        assertEquals(2, disjointSet.getJumlahKomponen());

        assertTrue(disjointSet.validateInvariant());
    }

    // 18. Menguji reset seluruh kelompok.
    @Test
    void testReset() {
        disjointSet.union(0, 1);
        disjointSet.union(2, 3);

        disjointSet.reset();

        assertEquals(5, disjointSet.getJumlahKomponen());

        for (int i = 0; i < 5; i++) {
            assertEquals(1, disjointSet.getSize(i));
            assertFalse(disjointSet.connected(i, (i + 1) % 5));
        }

        assertTrue(disjointSet.validateInvariant());
    }

    // 19. Menguji invariant pada kondisi awal.
    @Test
    void testValidateInvariant() {
        assertTrue(disjointSet.validateInvariant());

        disjointSet.union(0, 1);
        disjointSet.union(2, 3);

        assertTrue(disjointSet.validateInvariant());
    }

    // 20. Menguji invariant setelah semua elemen digabungkan.
    @Test
    void testValidateInvariantSemuaElemenTerhubung() {
        disjointSet.union(0, 1);
        disjointSet.union(1, 2);
        disjointSet.union(2, 3);
        disjointSet.union(3, 4);

        assertEquals(1, disjointSet.getJumlahKomponen());

        for (int i = 0; i < 5; i++) {
            assertEquals(5, disjointSet.getSize(i));
        }

        assertTrue(disjointSet.validateInvariant());
    }
}
