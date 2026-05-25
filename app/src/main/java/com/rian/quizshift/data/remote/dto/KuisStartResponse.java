package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class KuisStartResponse {
    @SerializedName("id_kuis")
    private int idKuis;

    @SerializedName("soal")
    private List<SoalDto> soal;

    @SerializedName("total_soal")
    private int totalSoal;

    @SerializedName("nama_kuis")
    private String namaKuis;

    @SerializedName("waktu_mulai")
    private String waktuMulai;

    @SerializedName("status")
    private String status;

    public int getIdKuis() { return idKuis; }
    public List<SoalDto> getSoal() { return soal; }
    public int getTotalSoal() { return totalSoal; }
    public String getNamaKuis() { return namaKuis; }
    public String getWaktuMulai() { return waktuMulai; }
    public String getStatus() { return status; }
}
