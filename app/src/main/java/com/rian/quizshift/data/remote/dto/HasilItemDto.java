package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class HasilItemDto {
    @SerializedName("id_kuis")
    private int idKuis;

    @SerializedName("nama_kuis")
    private String namaKuis;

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

    public int getIdKuis() { return idKuis; }
    public String getNamaKuis() { return namaKuis; }
    public int getTotalNilai() { return totalNilai; }
    public int getPersentase() { return persentase; }
    public String getLevelDitetapkan() { return levelDitetapkan; }
    public String getStatus() { return status; }
    public String getWaktuMulai() { return waktuMulai; }
    public String getWaktuSelesai() { return waktuSelesai; }
}
