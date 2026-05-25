package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class LevelDto {
    @SerializedName("id_level")
    private int idLevel;

    @SerializedName("nama_level")
    private String namaLevel;

    @SerializedName("nilai_min")
    private int nilaiMin;

    @SerializedName("nilai_max")
    private int nilaiMax;

    @SerializedName("keterangan")
    private String keterangan;

    public int getIdLevel() { return idLevel; }
    public String getNamaLevel() { return namaLevel; }
    public int getNilaiMin() { return nilaiMin; }
    public int getNilaiMax() { return nilaiMax; }
    public String getKeterangan() { return keterangan; }
}
