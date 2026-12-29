
package com.kelompok.pnbanjarbaru.tree;

import com.kelompok.pnbanjarbaru.model.Putusan;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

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

    private BinaryTree buatTreeLimaData() {
        BinaryTree tree = new BinaryTree();

        for (int i = 1; i <= 5; i++) {
            tree.insert(buatPutusan(
                    String.format("PNBJB-%03d", i)
            ));
        }

        return tree;
    }

    // Menangkap output traversal
    private List<String> tangkapTraversal(Runnable traversal) {
        PrintStream outputLama = System.out;
        ByteArrayOutputStream outputBaru =
                new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(
                    outputBaru, true, StandardCharsets.UTF_8
            ));

            traversal.run();

        } finally {
            System.setOut(outputLama);
        }

        return Arrays.stream(
                        outputBaru.toString(StandardCharsets.UTF_8)
                                .split("\\R")
                )
                .filter(baris -> baris.contains(" | "))
                .map(baris -> baris.split(" \\| ")[0].trim())
                .collect(Collectors.toList());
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
        BinaryTree tree = buatTreeLimaData();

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
    void testPreorderTraversal() {
        BinaryTree tree = buatTreeLimaData();

        List<String> hasil = tangkapTraversal(tree::preorder);

        assertEquals(
                List.of(
                        "PNBJB-001",
                        "PNBJB-002",
                        "PNBJB-004",
                        "PNBJB-005",
                        "PNBJB-003"
                ),
                hasil
        );
    }

    @Test
    void testInorderTraversal() {
        BinaryTree tree = buatTreeLimaData();

        List<String> hasil = tangkapTraversal(tree::inorder);

        assertEquals(
                List.of(
                        "PNBJB-004",
                        "PNBJB-002",
                        "PNBJB-005",
                        "PNBJB-001",
                        "PNBJB-003"
                ),
                hasil
        );
    }

    @Test
    void testPostorderTraversal() {
        BinaryTree tree = buatTreeLimaData();

        List<String> hasil = tangkapTraversal(tree::postorder);

        assertEquals(
                List.of(
                        "PNBJB-004",
                        "PNBJB-005",
                        "PNBJB-002",
                        "PNBJB-003",
                        "PNBJB-001"
                ),
                hasil
        );
    }

    @Test
    void testLevelOrderTraversal() {
        BinaryTree tree = buatTreeLimaData();

        List<String> hasil = tangkapTraversal(tree::levelOrder);

        assertEquals(
                List.of(
                        "PNBJB-001",
                        "PNBJB-002",
                        "PNBJB-003",
                        "PNBJB-004",
                        "PNBJB-005"
                ),
                hasil
        );
    }

    @Test
    void testClear() {
        BinaryTree tree = buatTreeLimaData();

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

    @Test
    void testTraversalTreeKosong() {
        BinaryTree tree = new BinaryTree();

        assertTrue(tangkapTraversal(tree::preorder).isEmpty());
        assertTrue(tangkapTraversal(tree::inorder).isEmpty());
        assertTrue(tangkapTraversal(tree::postorder).isEmpty());

        List<String> hasilLevelOrder =
                tangkapTraversal(tree::levelOrder);

        assertTrue(hasilLevelOrder.isEmpty());
    }
}
