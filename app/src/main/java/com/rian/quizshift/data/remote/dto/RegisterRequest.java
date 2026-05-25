package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class RegisterRequest {
    @SerializedName("username")
    private String username;

    @SerializedName("password")
    private String password;

    @SerializedName("nama_lengkap")
    private String namaLengkap;

    @SerializedName("email")
    private String email;

    @SerializedName("no_hp")
    private String noHp;

    public RegisterRequest(String username, String password, String namaLengkap, String email, String noHp) {
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.noHp = noHp;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getEmail() { return email; }
    public String getNoHp() { return noHp; }
}
