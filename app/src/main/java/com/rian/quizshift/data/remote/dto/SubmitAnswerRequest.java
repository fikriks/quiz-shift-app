package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class SubmitAnswerRequest {
    @SerializedName("id_kuis")
    private int idKuis;

    @SerializedName("id_soal")
    private int idSoal;

    @SerializedName("jawaban")
    private String jawaban;

    @SerializedName("urutan_soal")
    private int urutanSoal;

    public SubmitAnswerRequest(int idKuis, int idSoal, String jawaban, int urutanSoal) {
        this.idKuis = idKuis;
        this.idSoal = idSoal;
        this.jawaban = jawaban;
        this.urutanSoal = urutanSoal;
    }

    public int getIdKuis() { return idKuis; }
    public int getIdSoal() { return idSoal; }
    public String getJawaban() { return jawaban; }
    public int getUrutanSoal() { return urutanSoal; }
}
