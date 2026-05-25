package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class DetailKuisDto {
    @SerializedName("id_detail")
    private int idDetail;

    @SerializedName("id_kuis")
    private int idKuis;

    @SerializedName("id_soal")
    private int idSoal;

    @SerializedName("jawaban_siswa")
    private String jawabanSiswa;

    @SerializedName("jawaban_benar")
    private String jawabanBenar;

    @SerializedName("is_benar")
    private boolean isBenar;

    @SerializedName("urutan_soal")
    private int urutanSoal;

    @SerializedName("pertanyaan")
    private String pertanyaan;

    @SerializedName("opsi_a")
    private String opsiA;

    @SerializedName("opsi_b")
    private String opsiB;

    @SerializedName("opsi_c")
    private String opsiC;

    @SerializedName("opsi_d")
    private String opsiD;

    public int getIdDetail() { return idDetail; }
    public int getIdKuis() { return idKuis; }
    public int getIdSoal() { return idSoal; }
    public String getJawabanSiswa() { return jawabanSiswa; }
    public String getJawabanBenar() { return jawabanBenar; }
    public boolean isBenar() { return isBenar; }
    public int getUrutanSoal() { return urutanSoal; }
    public String getPertanyaan() { return pertanyaan; }
    public String getOpsiA() { return opsiA; }
    public String getOpsiB() { return opsiB; }
    public String getOpsiC() { return opsiC; }
    public String getOpsiD() { return opsiD; }
}
