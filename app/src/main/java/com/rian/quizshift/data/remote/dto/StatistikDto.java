package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class StatistikDto {
    @SerializedName("total_soal")
    private int totalSoal;

    @SerializedName("total_benar")
    private int totalBenar;

    @SerializedName("total_salah")
    private int totalSalah;

    @SerializedName("persentase")
    private int persentase;

    public int getTotalSoal() { return totalSoal; }
    public int getTotalBenar() { return totalBenar; }
    public int getTotalSalah() { return totalSalah; }
    public int getPersentase() { return persentase; }
}
