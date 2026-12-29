
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;
import com.kelompok.pnbanjarbaru.service.PutusanService;

import java.util.Locale;

/**
 * Membangun Graph berdasarkan data PutusanService.
 *
 * Aturan:
 * 1. Satu putusan menjadi satu vertex.
 * 2. Edge dibuat jika pasal terbukti sama.
 * 3. Bobot = 1 + selisih rata-rata vonis.
 * 4. Data pasal atau vonis tidak valid tidak
 *    digunakan untuk membentuk edge.
 */
public class GraphBuilder {

    private static final int KAPASITAS_GRAPH = 50;

    /**
     * Membangun graph dari seluruh data PutusanService.
     */
    public Graph bangunGraph(PutusanService service) {

        if (service == null) {
            throw new IllegalArgumentException(
                    "PutusanService tidak boleh null."
            );
        }

        if (service.jumlahPutusan() > KAPASITAS_GRAPH) {
            throw new IllegalArgumentException(
                    "Jumlah putusan melebihi kapasitas graph."
            );
        }

        Graph graph = new Graph(KAPASITAS_GRAPH);

        // Tahap 1: semua putusan menjadi vertex.
        for (int i = 0; i < service.jumlahPutusan(); i++) {

            Putusan putusan = service.ambilPutusan(i);

            if (putusan == null) {
                throw new IllegalStateException(
                        "Data putusan pada posisi " + i + " kosong."
                );
            }

            Vertex vertex = new Vertex(putusan);

            if (!graph.addVertex(vertex)) {
                throw new IllegalStateException(
                        "Case ID duplikat: " + putusan.getCaseId()
                );
            }
        }

        // Tahap 2: membentuk edge berdasarkan aturan.
        for (int i = 0; i < service.jumlahPutusan(); i++) {

            Putusan putusanA = service.ambilPutusan(i);

            for (int j = i + 1;
                 j < service.jumlahPutusan();
                 j++) {

                Putusan putusanB = service.ambilPutusan(j);

                // Pasal terbukti harus sama.
                if (!pasalSama(putusanA, putusanB)) {
                    continue;
                }

                // Kedua putusan harus mempunyai vonis valid.
                Double rataA = rataRataVonis(putusanA);
                Double rataB = rataRataVonis(putusanB);

                if (rataA == null || rataB == null) {
                    continue;
                }

                double bobot = 1.0 + Math.abs(rataA - rataB);

                boolean berhasil = graph.addEdge(
                        putusanA.getCaseId(),
                        putusanB.getCaseId(),
                        bobot
                );

                if (!berhasil) {
                    throw new IllegalStateException(
                            "Gagal membuat edge antara "
                                    + putusanA.getCaseId()
                                    + " dan "
                                    + putusanB.getCaseId()
                    );
                }
            }
        }

        if (!graph.validateInvariant()) {
            throw new IllegalStateException(
                    "Graph hasil pembangunan tidak valid."
            );
        }

        return graph;
    }

    /**
     * Membandingkan pasal terbukti.
     */
    private boolean pasalSama(Putusan a, Putusan b) {

        String pasalA = normalisasiPasal(a.getPasalTerbukti());
        String pasalB = normalisasiPasal(b.getPasalTerbukti());

        if (pasalA == null || pasalB == null) {
            return false;
        }

        return pasalA.equals(pasalB);
    }

    /**
     * Membersihkan dan menormalisasi teks pasal.
     */
    private String normalisasiPasal(String pasal) {

        if (pasal == null) {
            return null;
        }

        String hasil = pasal.trim()
                .replaceAll("\\s+", " ")
                .toLowerCase(Locale.ROOT);

        if (hasil.isEmpty()
                || hasil.equalsIgnoreCase("PERLU_VERIFIKASI")) {
            return null;
        }

        return hasil;
    }

    /**
     * Menghitung rata-rata vonis seluruh terdakwa.
     *
     * Mengembalikan null jika:
     * - Data vonis kosong.
     * - Ada nilai vonis nol atau negatif.
     */
    private Double rataRataVonis(Putusan putusan) {

        int[] vonis = putusan.getVonisBulanPerTerdakwa();

        if (vonis == null || vonis.length == 0) {
            return null;
        }

        long total = 0;

        for (int nilai : vonis) {

            if (nilai <= 0) {
                return null;
            }

            total += nilai;
        }

        return (double) total / vonis.length;
    }
}
