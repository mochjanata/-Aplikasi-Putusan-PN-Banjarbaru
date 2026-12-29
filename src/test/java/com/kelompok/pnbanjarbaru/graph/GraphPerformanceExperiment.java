
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import com.kelompok.pnbanjarbaru.service.CsvLoader;
import com.kelompok.pnbanjarbaru.service.PutusanService;

import java.io.IOException;
import java.util.Locale;

/**
 * Eksperimen performa Graph menggunakan dataset asli.
 *
 * Ukuran dataset:
 * 10, 25, dan 50 putusan.
 *
 * Algoritma yang diuji:
 * 1. GraphBuilder
 * 2. BFS
 * 3. DFS
 * 4. Kruskal
 */
public class GraphPerformanceExperiment {

    private static final int[] UKURAN_DATASET = {
            10, 25, 50
    };

    private static final int JUMLAH_PENGULANGAN = 30;

    private static final int JUMLAH_WARMUP = 5;

    private final GraphBuilder builder = new GraphBuilder();

    private final BFS bfs = new BFS();

    private final DFS dfs = new DFS();

    private final Kruskal kruskal = new Kruskal();

    public static void main(String[] args) {

        GraphPerformanceExperiment eksperimen =
                new GraphPerformanceExperiment();

        try {

            eksperimen.jalankanEksperimen();

        } catch (IOException e) {

            System.err.println(
                    "Gagal membaca dataset: " + e.getMessage()
            );

        } catch (RuntimeException e) {

            System.err.println(
                    "Eksperimen gagal: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    /**
     * Memuat dataset asli dan menjalankan seluruh eksperimen.
     */
    public void jalankanEksperimen() throws IOException {

        System.out.println();
        System.out.println(
                "===================================================="
        );

        System.out.println(
                "       EKSPERIMEN PERFORMA GRAPH"
        );

        System.out.println(
                "===================================================="
        );

        // Muat seluruh dataset asli.
        PutusanService datasetLengkap = new PutusanService();

        int jumlahData = CsvLoader.muatData(datasetLengkap);

        if (jumlahData != 50) {

            throw new IllegalStateException(
                    "Dataset harus berisi tepat 50 putusan."
            );
        }

        if (!datasetLengkap.validateInvariant()) {

            throw new IllegalStateException(
                    "Invariant PutusanService tidak valid."
            );
        }

        System.out.println("\nDataset berhasil disiapkan.");
        System.out.println(
                "Jumlah data asli: " + jumlahData
        );

        System.out.println(
                "Pengulangan pengukuran: "
                        + JUMLAH_PENGULANGAN
        );

        System.out.println(
                "Warm-up: " + JUMLAH_WARMUP
        );

        tampilkanHeader();

        for (int ukuran : UKURAN_DATASET) {

            PutusanService subset =
                    buatSubset(datasetLengkap, ukuran);

            HasilEksperimen hasil =
                    ukurPerforma(subset);

            tampilkanHasil(hasil);
        }

        System.out.println(
                "\n===================================================="
        );

        System.out.println(
                "       EKSPERIMEN SELESAI"
        );

        System.out.println(
                "===================================================="
        );
    }

    /**
     * Membuat service baru berisi sejumlah data pertama
     * dari dataset asli.
     */
    private PutusanService buatSubset(
            PutusanService sumber,
            int jumlah
    ) {

        if (jumlah < 1 || jumlah > sumber.jumlahPutusan()) {

            throw new IllegalArgumentException(
                    "Ukuran subset tidak valid."
            );
        }

        PutusanService subset = new PutusanService();

        for (int i = 0; i < jumlah; i++) {

            subset.tambahPutusan(
                    sumber.ambilPutusan(i)
            );
        }

        if (!subset.validateInvariant()) {

            throw new IllegalStateException(
                    "Invariant subset tidak valid."
            );
        }

        return subset;
    }

    /**
     * Melakukan warm-up dan pengukuran berulang.
     */
    private HasilEksperimen ukurPerforma(
            PutusanService service
    ) {

        String startId = service.ambilPutusan(0).getCaseId();

        // Warm-up JVM.
        for (int i = 0; i < JUMLAH_WARMUP; i++) {

            Graph graph = builder.bangunGraph(service);

            bfs.traversal(graph, startId);

            dfs.traversal(graph, startId);

            kruskal.cariMST(graph);
        }

        long totalBuild = 0;
        long totalBFS = 0;
        long totalDFS = 0;
        long totalKruskal = 0;

        Graph graphTerakhir = null;

        for (int i = 0; i < JUMLAH_PENGULANGAN; i++) {

            // Ukur pembangunan Graph.
            long mulaiBuild = System.nanoTime();

            Graph graph = builder.bangunGraph(service);

            long selesaiBuild = System.nanoTime();

            totalBuild += selesaiBuild - mulaiBuild;

            // Ukur BFS.
            long mulaiBFS = System.nanoTime();

            bfs.traversal(graph, startId);

            long selesaiBFS = System.nanoTime();

            totalBFS += selesaiBFS - mulaiBFS;

            // Ukur DFS.
            long mulaiDFS = System.nanoTime();

            dfs.traversal(graph, startId);

            long selesaiDFS = System.nanoTime();

            totalDFS += selesaiDFS - mulaiDFS;

            // Ukur Kruskal.
            long mulaiKruskal = System.nanoTime();

            kruskal.cariMST(graph);

            long selesaiKruskal = System.nanoTime();

            totalKruskal += selesaiKruskal - mulaiKruskal;

            graphTerakhir = graph;
        }

        if (graphTerakhir == null
                || !graphTerakhir.validateInvariant()) {

            throw new IllegalStateException(
                    "Hasil Graph tidak valid."
            );
        }

        return new HasilEksperimen(
                service.jumlahPutusan(),
                graphTerakhir.jumlahVertex(),
                graphTerakhir.jumlahEdge(),
                rataRataMs(totalBuild),
                rataRataMs(totalBFS),
                rataRataMs(totalDFS),
                rataRataMs(totalKruskal)
        );
    }

    /**
     * Mengubah total nanodetik menjadi rata-rata milidetik.
     */
    private double rataRataMs(long totalNano) {

        return totalNano
                / (double) JUMLAH_PENGULANGAN
                / 1_000_000.0;
    }

    private void tampilkanHeader() {

        System.out.println();

        System.out.printf(
                Locale.US,
                "%-10s %-10s %-10s %-14s %-12s %-12s %-12s%n",
                "Data",
                "Vertex",
                "Edge",
                "Build (ms)",
                "BFS (ms)",
                "DFS (ms)",
                "Kruskal (ms)"
        );

        System.out.println(
                "--------------------------------------------------------------------------"
        );
    }

    private void tampilkanHasil(HasilEksperimen hasil) {

        System.out.printf(
                Locale.US,
                "%-10d %-10d %-10d %-14.6f %-12.6f %-12.6f %-12.6f%n",
                hasil.jumlahData,
                hasil.jumlahVertex,
                hasil.jumlahEdge,
                hasil.waktuBuild,
                hasil.waktuBFS,
                hasil.waktuDFS,
                hasil.waktuKruskal
        );
    }

    /**
     * Menyimpan hasil satu ukuran dataset.
     */
    private static class HasilEksperimen {

        private final int jumlahData;
        private final int jumlahVertex;
        private final int jumlahEdge;

        private final double waktuBuild;
        private final double waktuBFS;
        private final double waktuDFS;
        private final double waktuKruskal;

        private HasilEksperimen(
                int jumlahData,
                int jumlahVertex,
                int jumlahEdge,
                double waktuBuild,
                double waktuBFS,
                double waktuDFS,
                double waktuKruskal
        ) {

            this.jumlahData = jumlahData;
            this.jumlahVertex = jumlahVertex;
            this.jumlahEdge = jumlahEdge;

            this.waktuBuild = waktuBuild;
            this.waktuBFS = waktuBFS;
            this.waktuDFS = waktuDFS;
            this.waktuKruskal = waktuKruskal;
        }
    }
}
