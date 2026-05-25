package com.rian.quizshift.data.repository;

import android.content.Context;

import com.rian.quizshift.data.remote.api.QuizShiftApi;
import com.rian.quizshift.data.remote.api.RetrofitClient;
import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.FinishQuizRequest;
import com.rian.quizshift.data.remote.dto.KuisStartResponse;
import com.rian.quizshift.data.remote.dto.QuizResultData;
import com.rian.quizshift.data.remote.dto.SubmitAnswerRequest;
import com.rian.quizshift.data.remote.dto.SubmitAnswerResponse;

public class QuizRepository {
    private final QuizShiftApi apiService;

    public QuizRepository(Context context) {
        this.apiService = RetrofitClient.getApiService(context);
    }

    public retrofit2.Call<ApiResponse<KuisStartResponse>> startQuiz() {
        return apiService.startQuiz();
    }

    public retrofit2.Call<ApiResponse<SubmitAnswerResponse>> submitAnswer(int idKuis, int idSoal,
                                                                            String jawaban, int urutanSoal) {
        return apiService.submitAnswer(new SubmitAnswerRequest(idKuis, idSoal, jawaban, urutanSoal));
    }

    public retrofit2.Call<ApiResponse<QuizResultData>> finishQuiz(int idKuis) {
        return apiService.finishQuiz(new FinishQuizRequest(idKuis));
    }

    public retrofit2.Call<ApiResponse<KuisStartResponse>> getActiveQuiz() {
        return apiService.getActiveQuiz();
    }

    public retrofit2.Call<ApiResponse<Void>> cancelQuiz(int idKuis) {
        return apiService.cancelQuiz(new FinishQuizRequest(idKuis));
    }
}
