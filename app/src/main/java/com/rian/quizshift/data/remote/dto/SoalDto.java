package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class SoalDto {
    @SerializedName("id_soal")
    private int idSoal;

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

    @SerializedName("id_level")
    private int idLevel;

    @SerializedName("level")
    private String level;

    @SerializedName("urutan_soal")
    private Integer urutanSoal;

    public int getIdSoal() { return idSoal; }
    public String getPertanyaan() { return pertanyaan; }
    public String getOpsiA() { return opsiA; }
    public String getOpsiB() { return opsiB; }
    public String getOpsiC() { return opsiC; }
    public String getOpsiD() { return opsiD; }
    public int getIdLevel() { return idLevel; }
    public String getLevel() { return level; }
    public Integer getUrutanSoal() { return urutanSoal; }
}
