package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class ApiResponse<T> {
    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private T data;

    @SerializedName("errors")
    private Errors errors;

    public static class Errors {
        @SerializedName("username")
        private String username;

        @SerializedName("password")
        private String password;

        @SerializedName("email")
        private String email;

        @SerializedName("nama_lengkap")
        private String namaLengkap;

        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getEmail() { return email; }
        public String getNamaLengkap() { return namaLengkap; }
    }

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public Errors getErrors() { return errors; }

    public boolean isSuccess() { return "success".equals(status); }
}
