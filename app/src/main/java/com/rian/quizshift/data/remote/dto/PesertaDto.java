package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class PesertaDto {
    @SerializedName("id_peserta")
    private int idPeserta;

    @SerializedName("username")
    private String username;

    @SerializedName("nama_lengkap")
    private String namaLengkap;

    @SerializedName("email")
    private String email;

    @SerializedName("no_hp")
    private String noHp;

    @SerializedName("status")
    private String status;

    @SerializedName("token")
    private String token;

    @SerializedName("jenjang")
    private String jenjang;

    public int getIdPeserta() { return idPeserta; }
    public String getUsername() { return username; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getEmail() { return email; }
    public String getNoHp() { return noHp; }
    public String getStatus() { return status; }
    public String getToken() { return token; }
    public String getJenjang() { return jenjang; }
}
