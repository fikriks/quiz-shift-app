package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class SubmitAnswerResponse {
    @SerializedName("is_benar")
    private boolean isBenar;

    public boolean isBenar() { return isBenar; }
}
