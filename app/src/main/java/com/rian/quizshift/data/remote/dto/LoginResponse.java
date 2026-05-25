package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("token")
    private String token;

    @SerializedName("peserta")
    private PesertaDto peserta;

    public String getToken() { return token; }
    public PesertaDto getPeserta() { return peserta; }
}
