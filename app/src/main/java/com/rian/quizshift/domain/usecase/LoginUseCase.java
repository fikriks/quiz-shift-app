package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.LoginResponse;
import com.rian.quizshift.data.repository.AuthRepository;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginUseCase {
    private final AuthRepository authRepository;

    public LoginUseCase(Context context) {
        this.authRepository = new AuthRepository(context);
    }

    public void execute(String username, String password, final LoginCallback callback) {
        if (username == null || username.isEmpty()) {
            callback.onError("Username tidak boleh kosong");
            return;
        }
        if (password == null || password.isEmpty()) {
            callback.onError("Password tidak boleh kosong");
            return;
        }

        authRepository.login(username, password).enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call, Response<ApiResponse<LoginResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse<LoginResponse> apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        authRepository.saveLoginData(apiResponse.getData());
                        callback.onSuccess(apiResponse.getData());
                    } else {
                        callback.onError(apiResponse.getMessage());
                    }
                } else {
                    callback.onError("Login gagal: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable t) {
                callback.onError("Kesalahan jaringan: " + t.getMessage());
            }
        });
    }

    public interface LoginCallback {
        void onSuccess(LoginResponse loginResponse);
        void onError(String message);
    }
}
