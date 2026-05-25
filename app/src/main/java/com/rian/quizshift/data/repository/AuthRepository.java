package com.rian.quizshift.data.repository;

import android.content.Context;

import com.rian.quizshift.data.local.SharedPreferencesManager;
import com.rian.quizshift.data.remote.api.QuizShiftApi;
import com.rian.quizshift.data.remote.api.RetrofitClient;
import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.LoginRequest;
import com.rian.quizshift.data.remote.dto.LoginResponse;
import com.rian.quizshift.data.remote.dto.PesertaDto;
import com.rian.quizshift.data.remote.dto.RegisterRequest;

public class AuthRepository {
    private final QuizShiftApi apiService;
    private final SharedPreferencesManager prefsManager;

    public AuthRepository(Context context) {
        this.apiService = RetrofitClient.getApiService(context);
        this.prefsManager = new SharedPreferencesManager(context);
    }

    public retrofit2.Call<ApiResponse<LoginResponse>> login(String username, String password) {
        return apiService.login(new LoginRequest(username, password));
    }

    public void saveLoginData(LoginResponse loginResponse) {
        prefsManager.saveToken(loginResponse.getToken());
        if (loginResponse.getPeserta() != null) {
            prefsManager.saveUser(loginResponse.getPeserta());
        }
    }

    public retrofit2.Call<ApiResponse<LoginResponse>> register(String username, String password,
                                                                String namaLengkap, String email,
                                                                String noHp) {
        return apiService.register(new RegisterRequest(username, password, namaLengkap, email, noHp));
    }

    public retrofit2.Call<ApiResponse<Void>> logout() {
        return apiService.logout();
    }

    public void clearSession() {
        prefsManager.clearAll();
        RetrofitClient.reset();
    }

    public boolean isLoggedIn() {
        return prefsManager.isLoggedIn();
    }

    public PesertaDto getCurrentUser() {
        return prefsManager.getUser();
    }

    public String getToken() {
        return prefsManager.getToken();
    }

    public retrofit2.Call<ApiResponse<PesertaDto>> getCurrentUserFromApi() {
        return apiService.getCurrentUser();
    }
}
