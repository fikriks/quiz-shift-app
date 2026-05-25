package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class QuizResultData {
    @SerializedName("id_kuis")
    private int idKuis;

    @SerializedName("id_peserta")
    private int idPeserta;

    @SerializedName("total_nilai")
    private int totalNilai;

    @SerializedName("persentase")
    private int persentase;

    @SerializedName("level_ditetapkan")
    private String levelDitetapkan;

    @SerializedName("status")
    private String status;

    @SerializedName("waktu_mulai")
    private String waktuMulai;

    @SerializedName("waktu_selesai")
    private String waktuSelesai;

    @SerializedName("total_benar")
    private int totalBenar;

    @SerializedName("total_salah")
    private int totalSalah;

    @SerializedName("total_soal")
    private int totalSoal;

    public int getIdKuis() { return idKuis; }
    public int getIdPeserta() { return idPeserta; }
    public int getTotalNilai() { return totalNilai; }
    public int getPersentase() { return persentase; }
    public String getLevelDitetapkan() { return levelDitetapkan; }
    public String getStatus() { return status; }
    public String getWaktuMulai() { return waktuMulai; }
    public String getWaktuSelesai() { return waktuSelesai; }
    public int getTotalBenar() { return totalBenar; }
    public int getTotalSalah() { return totalSalah; }
    public int getTotalSoal() { return totalSoal; }
}
