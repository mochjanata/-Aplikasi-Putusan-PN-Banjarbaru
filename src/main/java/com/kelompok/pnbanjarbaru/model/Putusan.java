
package com.kelompok.pnbanjarbaru.model;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

/**
 * Model utama untuk menyimpan data putusan pengadilan.
 *
 * Mendukung:
 * 1. Perkara satu terdakwa.
 * 2. Perkara multi-terdakwa.
 * 3. Informasi tuntutan dan vonis.
 * 4. Informasi barang bukti dan denda.
 * 5. Sumber halaman dan status verifikasi.
 */
public class Putusan {

    // ==========================================
    // IDENTITAS PERKARA
    // ==========================================

    private String caseId;
    private String nomorPerkara;
    private String pengadilan;
    private LocalDate tanggalPutusan;

    // ==========================================
    // IDENTITAS TERDAKWA
    // ==========================================

    private String terdakwaKode;

    // ==========================================
    // INFORMASI NARKOTIKA
    // ==========================================

    private String jenisNarkotika;
    private double beratBarangBuktiGram;

    // ==========================================
    // INFORMASI PASAL
    // ==========================================

    private String pasalDakwaan;
    private String pasalTerbukti;

    // ==========================================
    // TUNTUTAN DAN VONIS
    // ==========================================

    // Mendukung lebih dari satu terdakwa.
    private int[] tuntutanBulanPerTerdakwa;
    private int[] vonisBulanPerTerdakwa;

    // Kompatibilitas untuk perkara satu terdakwa.
    // Bernilai null jika terdapat lebih dari satu nilai.
    private Integer tuntutanBulan;
    private Integer vonisBulan;

    // ==========================================
    // DENDA DAN BARANG BUKTI
    // ==========================================

    private long dendaRupiah;
    private String barangBukti;

    // ==========================================
    // KEADAAN PERKARA
    // ==========================================

    private String keadaanMemberatkan;
    private String keadaanMeringankan;

    // ==========================================
    // SUMBER DAN VERIFIKASI
    // ==========================================

    private String sourcePages;
    private String statusVerifikasi;

    // ==========================================
    // CONSTRUCTOR 1: SATU TERDAKWA
    // ==========================================

    public Putusan(
            String caseId,
            String nomorPerkara,
            String pengadilan,
            LocalDate tanggalPutusan,
            String terdakwaKode,
            String jenisNarkotika,
            double beratBarangBuktiGram,
            String pasalDakwaan,
            String pasalTerbukti,
            int tuntutanBulan,
            int vonisBulan,
            long dendaRupiah,
            String barangBukti,
            String keadaanMemberatkan,
            String keadaanMeringankan,
            String sourcePages,
            String statusVerifikasi) {

        this(
                caseId,
                nomorPerkara,
                pengadilan,
                tanggalPutusan,
                terdakwaKode,
                jenisNarkotika,
                beratBarangBuktiGram,
                pasalDakwaan,
                pasalTerbukti,
                new int[]{tuntutanBulan},
                new int[]{vonisBulan},
                dendaRupiah,
                barangBukti,
                keadaanMemberatkan,
                keadaanMeringankan,
                sourcePages,
                statusVerifikasi
        );
    }

    // ==========================================
    // CONSTRUCTOR 2: MULTI-TERDAKWA
    // ==========================================

    public Putusan(
            String caseId,
            String nomorPerkara,
            String pengadilan,
            LocalDate tanggalPutusan,
            String terdakwaKode,
            String jenisNarkotika,
            double beratBarangBuktiGram,
            String pasalDakwaan,
            String pasalTerbukti,
            int[] tuntutanBulanPerTerdakwa,
            int[] vonisBulanPerTerdakwa,
            long dendaRupiah,
            String barangBukti,
            String keadaanMemberatkan,
            String keadaanMeringankan,
            String sourcePages,
            String statusVerifikasi) {

        setCaseId(caseId);

        this.nomorPerkara = nomorPerkara;
        this.pengadilan = pengadilan;
        this.tanggalPutusan = tanggalPutusan;

        this.terdakwaKode = terdakwaKode;

        this.jenisNarkotika = jenisNarkotika;

        setBeratBarangBuktiGram(beratBarangBuktiGram);

        this.pasalDakwaan = pasalDakwaan;
        this.pasalTerbukti = pasalTerbukti;

        setTuntutanBulanPerTerdakwa(
                tuntutanBulanPerTerdakwa
        );

        setVonisBulanPerTerdakwa(
                vonisBulanPerTerdakwa
        );

        setDendaRupiah(dendaRupiah);

        this.barangBukti = barangBukti;

        this.keadaanMemberatkan = keadaanMemberatkan;
        this.keadaanMeringankan = keadaanMeringankan;

        this.sourcePages = sourcePages;
        this.statusVerifikasi = statusVerifikasi;
    }

    // ==========================================
    // VALIDASI INTERNAL
    // ==========================================

    private void validasiNilaiBulan(
            int[] nilai,
            String namaAtribut) {

        if (nilai == null) {
            return;
        }

        for (int i = 0; i < nilai.length; i++) {

            if (nilai[i] < 0) {

                throw new IllegalArgumentException(
                        namaAtribut
                                + " pada indeks "
                                + i
                                + " tidak boleh negatif."
                );
            }
        }
    }

    // ==========================================
    // IDENTITAS PERKARA
    // ==========================================

    public String getCaseId() {
        return caseId;
    }

    public void setCaseId(String caseId) {

        if (caseId == null || caseId.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Case ID tidak boleh kosong."
            );
        }

        this.caseId = caseId.trim();
    }

    public String getNomorPerkara() {
        return nomorPerkara;
    }

    public void setNomorPerkara(String nomorPerkara) {
        this.nomorPerkara = nomorPerkara;
    }

    public String getPengadilan() {
        return pengadilan;
    }

    public void setPengadilan(String pengadilan) {
        this.pengadilan = pengadilan;
    }

    public LocalDate getTanggalPutusan() {
        return tanggalPutusan;
    }

    public void setTanggalPutusan(LocalDate tanggalPutusan) {
        this.tanggalPutusan = tanggalPutusan;
    }

    // ==========================================
    // IDENTITAS TERDAKWA
    // ==========================================

    public String getTerdakwaKode() {
        return terdakwaKode;
    }

    public void setTerdakwaKode(String terdakwaKode) {
        this.terdakwaKode = terdakwaKode;
    }

    // ==========================================
    // INFORMASI NARKOTIKA
    // ==========================================

    public String getJenisNarkotika() {
        return jenisNarkotika;
    }

    public void setJenisNarkotika(String jenisNarkotika) {
        this.jenisNarkotika = jenisNarkotika;
    }

    public double getBeratBarangBuktiGram() {
        return beratBarangBuktiGram;
    }

    public void setBeratBarangBuktiGram(
            double beratBarangBuktiGram) {

        if (!Double.isFinite(beratBarangBuktiGram)
                || beratBarangBuktiGram < 0) {

            throw new IllegalArgumentException(
                    "Berat barang bukti harus berupa angka "
                            + "positif atau nol yang valid."
            );
        }

        this.beratBarangBuktiGram = beratBarangBuktiGram;
    }

    // ==========================================
    // INFORMASI PASAL
    // ==========================================

    public String getPasalDakwaan() {
        return pasalDakwaan;
    }

    public void setPasalDakwaan(String pasalDakwaan) {
        this.pasalDakwaan = pasalDakwaan;
    }

    public String getPasalTerbukti() {
        return pasalTerbukti;
    }

    public void setPasalTerbukti(String pasalTerbukti) {
        this.pasalTerbukti = pasalTerbukti;
    }

    // ==========================================
    // TUNTUTAN MULTI-TERDAKWA
    // ==========================================

    public int[] getTuntutanBulanPerTerdakwa() {

        return tuntutanBulanPerTerdakwa.clone();
    }

    public void setTuntutanBulanPerTerdakwa(
            int[] tuntutanBulanPerTerdakwa) {

        if (tuntutanBulanPerTerdakwa == null) {

            this.tuntutanBulanPerTerdakwa = new int[0];

        } else {

            validasiNilaiBulan(
                    tuntutanBulanPerTerdakwa,
                    "Tuntutan"
            );

            this.tuntutanBulanPerTerdakwa =
                    tuntutanBulanPerTerdakwa.clone();
        }

        perbaruiTuntutanTunggal();
    }

    private void perbaruiTuntutanTunggal() {

        if (tuntutanBulanPerTerdakwa.length == 1) {

            tuntutanBulan =
                    tuntutanBulanPerTerdakwa[0];

        } else {

            tuntutanBulan = null;
        }
    }

    public Integer getTuntutanBulan() {
        return tuntutanBulan;
    }

    public void setTuntutanBulan(int tuntutanBulan) {

        setTuntutanBulanPerTerdakwa(
                new int[]{tuntutanBulan}
        );
    }

    public int getJumlahNilaiTuntutan() {

        return tuntutanBulanPerTerdakwa.length;
    }

    // ==========================================
    // VONIS MULTI-TERDAKWA
    // ==========================================

    public int[] getVonisBulanPerTerdakwa() {

        return vonisBulanPerTerdakwa.clone();
    }

    public void setVonisBulanPerTerdakwa(
            int[] vonisBulanPerTerdakwa) {

        if (vonisBulanPerTerdakwa == null) {

            this.vonisBulanPerTerdakwa = new int[0];

        } else {

            validasiNilaiBulan(
                    vonisBulanPerTerdakwa,
                    "Vonis"
            );

            this.vonisBulanPerTerdakwa =
                    vonisBulanPerTerdakwa.clone();
        }

        perbaruiVonisTunggal();
    }

    private void perbaruiVonisTunggal() {

        if (vonisBulanPerTerdakwa.length == 1) {

            vonisBulan =
                    vonisBulanPerTerdakwa[0];

        } else {

            vonisBulan = null;
        }
    }

    public Integer getVonisBulan() {
        return vonisBulan;
    }

    public void setVonisBulan(int vonisBulan) {

        setVonisBulanPerTerdakwa(
                new int[]{vonisBulan}
        );
    }

    public int getJumlahNilaiVonis() {

        return vonisBulanPerTerdakwa.length;
    }

    // ==========================================
    // DENDA
    // ==========================================

    public long getDendaRupiah() {
        return dendaRupiah;
    }

    public void setDendaRupiah(long dendaRupiah) {

        if (dendaRupiah < 0) {

            throw new IllegalArgumentException(
                    "Denda tidak boleh bernilai negatif."
            );
        }

        this.dendaRupiah = dendaRupiah;
    }

    // ==========================================
    // BARANG BUKTI
    // ==========================================

    public String getBarangBukti() {
        return barangBukti;
    }

    public void setBarangBukti(String barangBukti) {
        this.barangBukti = barangBukti;
    }

    // ==========================================
    // KEADAAN PERKARA
    // ==========================================

    public String getKeadaanMemberatkan() {
        return keadaanMemberatkan;
    }

    public void setKeadaanMemberatkan(
            String keadaanMemberatkan) {

        this.keadaanMemberatkan = keadaanMemberatkan;
    }

    public String getKeadaanMeringankan() {
        return keadaanMeringankan;
    }

    public void setKeadaanMeringankan(
            String keadaanMeringankan) {

        this.keadaanMeringankan = keadaanMeringankan;
    }

    // ==========================================
    // SUMBER DATA DAN VERIFIKASI
    // ==========================================

    public String getSourcePages() {
        return sourcePages;
    }

    public void setSourcePages(String sourcePages) {
        this.sourcePages = sourcePages;
    }

    public String getStatusVerifikasi() {
        return statusVerifikasi;
    }

    public void setStatusVerifikasi(String statusVerifikasi) {
        this.statusVerifikasi = statusVerifikasi;
    }

    // ==========================================
    // TAMPILAN DATA PUTUSAN
    // ==========================================

    @Override
    public String toString() {

        return "Putusan{" +
                "caseId='" + caseId + '\'' +
                ", nomorPerkara='" + nomorPerkara + '\'' +
                ", pengadilan='" + pengadilan + '\'' +
                ", tanggalPutusan=" + tanggalPutusan +
                ", terdakwaKode='" + terdakwaKode + '\'' +
                ", jenisNarkotika='" + jenisNarkotika + '\'' +
                ", beratBarangBuktiGram=" + beratBarangBuktiGram +
                ", pasalDakwaan='" + pasalDakwaan + '\'' +
                ", pasalTerbukti='" + pasalTerbukti + '\'' +
                ", tuntutan=" +
                Arrays.toString(tuntutanBulanPerTerdakwa) +
                ", vonis=" +
                Arrays.toString(vonisBulanPerTerdakwa) +
                ", dendaRupiah=" + dendaRupiah +
                ", barangBukti='" + barangBukti + '\'' +
                ", keadaanMemberatkan='" + keadaanMemberatkan + '\'' +
                ", keadaanMeringankan='" + keadaanMeringankan + '\'' +
                ", sourcePages='" + sourcePages + '\'' +
                ", statusVerifikasi='" + statusVerifikasi + '\'' +
                '}';
    }
}
