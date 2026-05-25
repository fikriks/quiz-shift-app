package com.rian.quizshift.data.repository;

import android.content.Context;

import com.rian.quizshift.data.remote.api.QuizShiftApi;
import com.rian.quizshift.data.remote.api.RetrofitClient;
import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.HasilDetailResponse;
import com.rian.quizshift.data.remote.dto.HasilListResponse;
import com.rian.quizshift.data.remote.dto.StatisticsResponse;

public class ResultRepository {
    private final QuizShiftApi apiService;

    public ResultRepository(Context context) {
        this.apiService = RetrofitClient.getApiService(context);
    }

    public retrofit2.Call<ApiResponse<HasilListResponse>> getQuizHistory() {
        return apiService.getQuizHistory();
    }

    public retrofit2.Call<ApiResponse<HasilDetailResponse>> getLatestResult() {
        return apiService.getLatestResult();
    }

    public retrofit2.Call<ApiResponse<HasilDetailResponse>> getResultDetail(int idKuis) {
        return apiService.getResultDetail(idKuis);
    }

    public retrofit2.Call<ApiResponse<StatisticsResponse>> getStatistics() {
        return apiService.getStatistics();
    }
}
