
package com.kelompok.pnbanjarbaru.service;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CsvLoader {

    private static final int JUMLAH_KOLOM = 17;
    private static final int TARGET_DATA = 50;

    private static final Pattern POLA_ANGKA_TERDAKWA =
            Pattern.compile(
                    "^\\s*(\\d+)\\s*(?:\\(\\s*Terdakwa\\s+[^)]*\\))?\\s*$",
                    Pattern.CASE_INSENSITIVE
            );

    // ==========================================
    // 1. MEMUAT DATA CSV
    // ==========================================

    public static int muatData(PutusanService service)
            throws IOException {

        if (service == null) {
            throw new IllegalArgumentException(
                    "PutusanService tidak boleh null!"
            );
        }

        InputStream input = CsvLoader.class
                .getClassLoader()
                .getResourceAsStream("data/putusan-50.csv");

        if (input == null) {
            throw new IOException(
                    "File putusan-50.csv tidak ditemukan!"
            );
        }

        int jumlahData = 0;
        int jumlahGagal = 0;
        int nomorRecord = 0;

        Set<String> caseIdFile = new HashSet<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        input,
                        StandardCharsets.UTF_8))) {

            // ==================================
            // MEMBACA HEADER
            // ==================================

            String header = bacaRecord(reader);

            if (header == null || header.isBlank()) {
                throw new IOException(
                        "Header CSV tidak ditemukan atau kosong."
                );
            }

            String[] kolomHeader = pisahkanKolom(header);

            if (kolomHeader.length != JUMLAH_KOLOM) {
                throw new IOException(
                        "Header CSV harus memiliki "
                                + JUMLAH_KOLOM
                                + " kolom, ditemukan "
                                + kolomHeader.length
                );
            }

            // ==================================
            // MEMBACA RECORD DATA
            // ==================================

            String record;

            while ((record = bacaRecord(reader)) != null) {

                if (record.isBlank()) {
                    continue;
                }

                nomorRecord++;

                // Membatasi jumlah record sebanyak 50.
                if (nomorRecord > TARGET_DATA) {

                    jumlahGagal++;

                    System.out.println(
                            "Record ke-" + nomorRecord
                                    + " ditolak: melebihi batas "
                                    + TARGET_DATA + " data."
                    );

                    continue;
                }

                try {

                    // Memisahkan kolom.
                    String[] kolom = pisahkanKolom(record);

                    if (kolom.length != JUMLAH_KOLOM) {

                        throw new IllegalArgumentException(
                                "Jumlah kolom harus "
                                        + JUMLAH_KOLOM
                                        + ", ditemukan "
                                        + kolom.length
                        );
                    }

                    // Membuat objek Putusan.
                    Putusan putusan = buatPutusan(kolom);

                    // Validasi identitas.
                    validasiPutusan(putusan);

                    String caseId = putusan.getCaseId();

                    // Memeriksa duplikasi dalam file CSV.
                    String key = caseId.toUpperCase(Locale.ROOT);

                    if (!caseIdFile.add(key)) {

                        throw new IllegalArgumentException(
                                "Case ID duplikat dalam CSV: "
                                        + caseId
                        );
                    }

                    // Memeriksa duplikasi dalam service.
                    if (service.cariBerdasarkanCaseId(caseId) != null) {

                        throw new IllegalArgumentException(
                                "Case ID sudah terdaftar: "
                                        + caseId
                        );
                    }

                    // Memasukkan data ke seluruh struktur.
                    service.tambahPutusan(putusan);

                    jumlahData++;

                } catch (RuntimeException exception) {

                    jumlahGagal++;

                    System.out.println(
                            "Record ke-" + nomorRecord
                                    + " ditolak: "
                                    + exception.getMessage()
                    );
                }
            }
        }

        // ==================================
        // HASIL IMPORT
        // ==================================

        System.out.println();
        System.out.println("===== HASIL IMPORT CSV =====");

        System.out.println(
                "Target data       : " + TARGET_DATA
        );

        System.out.println(
                "Record dibaca     : " + nomorRecord
        );

        System.out.println(
                "Berhasil dimuat   : " + jumlahData
        );

        System.out.println(
                "Gagal / ditolak   : " + jumlahGagal
        );

        System.out.println(
                "Jumlah dalam service: "
                        + service.jumlahPutusan()
        );

        boolean invariantValid = service.validateInvariant();

        System.out.println(
                "Invariant struktur: " + invariantValid
        );

        if (jumlahData == TARGET_DATA
                && jumlahGagal == 0
                && invariantValid) {

            System.out.println(
                    "IMPORT BERHASIL: 50 data valid berhasil dimuat."
            );

        } else {

            System.out.println(
                    "PERINGATAN: Import belum memenuhi target "
                            + TARGET_DATA
                            + " data valid."
            );
        }

        return jumlahData;
    }

    // ==========================================
    // 2. MEMBUAT OBJEK PUTUSAN
    // ==========================================

    private static Putusan buatPutusan(String[] kolom) {

        if (kolom == null || kolom.length != JUMLAH_KOLOM) {

            throw new IllegalArgumentException(
                    "Data CSV harus memiliki 17 kolom."
            );
        }

        String caseId = teks(kolom[0]);

        String nomorPerkara = teks(kolom[1]);

        String pengadilan = teks(kolom[2]);

        LocalDate tanggalPutusan = tanggal(kolom[3]);

        String terdakwaKode = teks(kolom[4]);

        String jenisNarkotika = teks(kolom[5]);

        double berat = angkaDouble(kolom[6]);

        String pasalDakwaan = teks(kolom[7]);

        String pasalTerbukti = teks(kolom[8]);

        int[] tuntutan = angkaPerTerdakwa(kolom[9]);

        int[] vonis = angkaPerTerdakwa(kolom[10]);

        long denda = angkaLong(kolom[11]);

        String barangBukti = teks(kolom[12]);

        String keadaanMemberatkan = teks(kolom[13]);

        String keadaanMeringankan = teks(kolom[14]);

        String sourcePages = teks(kolom[15]);

        String statusVerifikasi = teks(kolom[16]);

        // ==================================
        // VALIDASI NILAI
        // ==================================

        if (caseId == null) {
            throw new IllegalArgumentException(
                    "Case ID tidak boleh kosong."
            );
        }

        if (nomorPerkara == null) {
            throw new IllegalArgumentException(
                    "Nomor perkara tidak boleh kosong."
            );
        }

        if (berat < 0) {
            throw new IllegalArgumentException(
                    "Berat barang bukti tidak boleh negatif."
            );
        }

        if (denda < 0) {
            throw new IllegalArgumentException(
                    "Denda tidak boleh negatif."
            );
        }

        if (tuntutan.length != vonis.length) {

            throw new IllegalArgumentException(
                    "Jumlah nilai tuntutan dan vonis tidak sama."
            );
        }

        return new Putusan(
                caseId,
                nomorPerkara,
                pengadilan,
                tanggalPutusan,
                terdakwaKode,
                jenisNarkotika,
                berat,
                pasalDakwaan,
                pasalTerbukti,
                tuntutan,
                vonis,
                denda,
                barangBukti,
                keadaanMemberatkan,
                keadaanMeringankan,
                sourcePages,
                statusVerifikasi
        );
    }

    // ==========================================
    // 3. VALIDASI PUTUSAN
    // ==========================================

    private static void validasiPutusan(Putusan putusan) {

        if (putusan == null) {
            throw new IllegalArgumentException(
                    "Objek Putusan tidak boleh null."
            );
        }

        if (putusan.getCaseId() == null
                || putusan.getCaseId().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Case ID tidak boleh kosong."
            );
        }

        if (putusan.getNomorPerkara() == null
                || putusan.getNomorPerkara().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nomor perkara tidak boleh kosong."
            );
        }

        if (!Double.isFinite(putusan.getBeratBarangBuktiGram())
                || putusan.getBeratBarangBuktiGram() < 0) {

            throw new IllegalArgumentException(
                    "Berat barang bukti tidak valid."
            );
        }

        if (putusan.getDendaRupiah() < 0) {

            throw new IllegalArgumentException(
                    "Denda tidak boleh negatif."
            );
        }

        int[] tuntutan = putusan.getTuntutanBulanPerTerdakwa();

        int[] vonis = putusan.getVonisBulanPerTerdakwa();

        if (tuntutan.length != vonis.length) {

            throw new IllegalArgumentException(
                    "Jumlah tuntutan dan vonis tidak sama."
            );
        }

        for (int nilai : tuntutan) {

            if (nilai < 0) {
                throw new IllegalArgumentException(
                        "Nilai tuntutan tidak boleh negatif."
                );
            }
        }

        for (int nilai : vonis) {

            if (nilai < 0) {
                throw new IllegalArgumentException(
                        "Nilai vonis tidak boleh negatif."
                );
            }
        }
    }

    // ==========================================
    // 4. MEMBACA ANGKA MULTI-TERDAKWA
    // ==========================================

    private static int[] angkaPerTerdakwa(String nilai) {

        String hasil = teks(nilai);

        if (hasil == null
                || hasil.equalsIgnoreCase("Tidak disebutkan")) {

            return new int[]{0};
        }

        // Format yang didukung:
        // 72
        // 72 (Terdakwa I); 66 (Terdakwa II)

        String[] bagian = hasil.split(";", -1);

        int[] angka = new int[bagian.length];

        for (int i = 0; i < bagian.length; i++) {

            Matcher matcher =
                    POLA_ANGKA_TERDAKWA.matcher(bagian[i]);

            if (!matcher.matches()) {

                throw new IllegalArgumentException(
                        "Format angka multi-terdakwa tidak valid: "
                                + bagian[i]
                );
            }

            try {

                angka[i] = Integer.parseInt(
                        matcher.group(1)
                );

            } catch (NumberFormatException exception) {

                throw new IllegalArgumentException(
                        "Angka tuntutan atau vonis terlalu besar: "
                                + bagian[i],
                        exception
                );
            }
        }

        return angka;
    }

    // ==========================================
    // 5. MEMBACA SATU RECORD CSV
    // ==========================================

    private static String bacaRecord(BufferedReader reader)
            throws IOException {

        StringBuilder record = new StringBuilder();

        String baris;

        boolean dalamKutipan = false;

        boolean sudahMembaca = false;

        while ((baris = reader.readLine()) != null) {

            if (sudahMembaca) {
                record.append("\n");
            }

            record.append(baris);

            sudahMembaca = true;

            for (int i = 0; i < baris.length(); i++) {

                char karakter = baris.charAt(i);

                if (karakter == '"') {

                    if (dalamKutipan
                            && i + 1 < baris.length()
                            && baris.charAt(i + 1) == '"') {

                        // Dua kutip berarti satu kutip literal.
                        i++;

                    } else {

                        dalamKutipan = !dalamKutipan;
                    }
                }
            }

            if (!dalamKutipan) {
                return record.toString();
            }
        }

        if (dalamKutipan) {

            throw new IOException(
                    "Tanda kutip CSV tidak berpasangan."
            );
        }

        return sudahMembaca ? record.toString() : null;
    }

    // ==========================================
    // 6. MEMISAHKAN KOLOM CSV
    // ==========================================

    private static String[] pisahkanKolom(String baris) {

        String[] hasil = new String[JUMLAH_KOLOM];

        int jumlahKolom = 0;

        StringBuilder nilai = new StringBuilder();

        boolean dalamKutipan = false;

        boolean kutipanDitutup = false;

        for (int i = 0; i < baris.length(); i++) {

            char karakter = baris.charAt(i);

            if (dalamKutipan) {

                if (karakter == '"') {

                    if (i + 1 < baris.length()
                            && baris.charAt(i + 1) == '"') {

                        nilai.append('"');

                        i++;

                    } else {

                        dalamKutipan = false;

                        kutipanDitutup = true;
                    }

                } else {

                    nilai.append(karakter);
                }

            } else {

                if (karakter == '"') {

                    if (nilai.length() != 0 || kutipanDitutup) {

                        throw new IllegalArgumentException(
                                "Format tanda kutip CSV tidak valid."
                        );
                    }

                    dalamKutipan = true;

                } else if (karakter == ',') {

                    if (jumlahKolom >= JUMLAH_KOLOM) {

                        throw new IllegalArgumentException(
                                "Jumlah kolom melebihi 17."
                        );
                    }

                    hasil[jumlahKolom++] = nilai.toString();

                    nilai.setLength(0);

                    kutipanDitutup = false;

                } else {

                    if (kutipanDitutup
                            && !Character.isWhitespace(karakter)) {

                        throw new IllegalArgumentException(
                                "Karakter tidak valid setelah tanda kutip."
                        );
                    }

                    if (!kutipanDitutup) {
                        nilai.append(karakter);
                    }
                }
            }
        }

        if (dalamKutipan) {

            throw new IllegalArgumentException(
                    "Tanda kutip CSV tidak berpasangan."
            );
        }

        if (jumlahKolom >= JUMLAH_KOLOM) {

            throw new IllegalArgumentException(
                    "Jumlah kolom melebihi 17."
            );
        }

        hasil[jumlahKolom++] = nilai.toString();

        String[] kolomAkhir = new String[jumlahKolom];

        System.arraycopy(
                hasil,
                0,
                kolomAkhir,
                0,
                jumlahKolom
        );

        return kolomAkhir;
    }

    // ==========================================
    // 7. MENGUBAH NILAI TEKS
    // ==========================================

    private static String teks(String nilai) {

        if (nilai == null) {
            return null;
        }

        nilai = nilai.trim();

        if (nilai.isEmpty()
                || nilai.equalsIgnoreCase("PERLU_VERIFIKASI")) {

            return null;
        }

        return nilai;
    }

    // ==========================================
    // 8. MENGUBAH TEKS MENJADI LOCALDATE
    // ==========================================

    private static LocalDate tanggal(String nilai) {

        String hasil = teks(nilai);

        if (hasil == null
                || hasil.equalsIgnoreCase("Tidak disebutkan")) {

            return null;
        }

        try {

            return LocalDate.parse(hasil);

        } catch (DateTimeParseException exception) {

            throw new IllegalArgumentException(
                    "Format tanggal tidak valid: " + hasil,
                    exception
            );
        }
    }

    // ==========================================
    // 9. MENGUBAH TEKS MENJADI DOUBLE
    // ==========================================

    private static double angkaDouble(String nilai) {

        String hasil = teks(nilai);

        if (hasil == null
                || hasil.equalsIgnoreCase("Tidak disebutkan")) {

            return 0;
        }

        try {

            double angka = Double.parseDouble(hasil);

            if (!Double.isFinite(angka)) {

                throw new IllegalArgumentException(
                        "Nilai berat barang bukti tidak valid."
                );
            }

            return angka;

        } catch (NumberFormatException exception) {

            throw new IllegalArgumentException(
                    "Format angka berat tidak valid: " + hasil,
                    exception
            );
        }
    }

    // ==========================================
    // 10. MENGUBAH TEKS MENJADI LONG
    // ==========================================

    private static long angkaLong(String nilai) {

        String hasil = teks(nilai);

        if (hasil == null
                || hasil.equalsIgnoreCase("Tidak disebutkan")) {

            return 0;
        }

        try {

            return Long.parseLong(hasil);

        } catch (NumberFormatException exception) {

            throw new IllegalArgumentException(
                    "Format angka denda tidak valid: " + hasil,
                    exception
            );
        }
    }
}
