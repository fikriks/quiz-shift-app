package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class FinishQuizRequest {
    @SerializedName("id_kuis")
    private int idKuis;

    public FinishQuizRequest(int idKuis) {
        this.idKuis = idKuis;
    }

    public int getIdKuis() { return idKuis; }
}
