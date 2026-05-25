package com.rian.quizshift.data.repository;

import android.content.Context;

import com.rian.quizshift.data.remote.api.QuizShiftApi;
import com.rian.quizshift.data.remote.api.RetrofitClient;
import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.LevelDto;
import com.rian.quizshift.data.remote.dto.SoalDto;

import java.util.List;

public class SoalRepository {
    private final QuizShiftApi apiService;

    public SoalRepository(Context context) {
        this.apiService = RetrofitClient.getApiService(context);
    }

    public retrofit2.Call<ApiResponse<List<LevelDto>>> getLevels() {
        return apiService.getLevels();
    }

    public retrofit2.Call<ApiResponse<QuizShiftApi.SoalListData>> getRandomQuestions(int jumlah) {
        return apiService.getRandomQuestions(jumlah);
    }
}
