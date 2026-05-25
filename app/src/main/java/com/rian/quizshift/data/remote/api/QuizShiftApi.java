package com.rian.quizshift.data.remote.api;

import com.rian.quizshift.data.remote.dto.*;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface QuizShiftApi {
    // Auth endpoints
    @POST("auth/login")
    Call<ApiResponse<LoginResponse>> login(@Body LoginRequest request);

    @POST("auth/logout")
    Call<ApiResponse<Void>> logout();

    @POST("auth/register")
    Call<ApiResponse<LoginResponse>> register(@Body RegisterRequest request);

    @GET("auth/me")
    Call<ApiResponse<PesertaDto>> getCurrentUser();

    // Soal endpoints
    @GET("soal/levels")
    Call<ApiResponse<List<LevelDto>>> getLevels();

    @GET("soal/random")
    Call<ApiResponse<SoalListData>> getRandomQuestions(@Query("jumlah") int jumlah);

    // Kuis endpoints
    @POST("kuis/start")
    Call<ApiResponse<KuisStartResponse>> startQuiz();

    @POST("kuis/submit")
    Call<ApiResponse<SubmitAnswerResponse>> submitAnswer(@Body SubmitAnswerRequest request);

    @POST("kuis/finish")
    Call<ApiResponse<QuizResultData>> finishQuiz(@Body FinishQuizRequest request);

    @GET("kuis/active")
    Call<ApiResponse<KuisStartResponse>> getActiveQuiz();

    @POST("kuis/cancel")
    Call<ApiResponse<Void>> cancelQuiz(@Body FinishQuizRequest request);

    // Hasil endpoints
    @GET("hasil")
    Call<ApiResponse<HasilListResponse>> getQuizHistory();

    @GET("hasil/latest")
    Call<ApiResponse<HasilDetailResponse>> getLatestResult();

    @GET("hasil/statistics")
    Call<ApiResponse<StatisticsResponse>> getStatistics();

    @GET("hasil/{id_kuis}")
    Call<ApiResponse<HasilDetailResponse>> getResultDetail(@Path("id_kuis") int idKuis);

    class SoalListData {
        private List<SoalDto> soal;
        private int total_soal;

        public List<SoalDto> getSoal() { return soal; }
        public int getTotal_soal() { return total_soal; }
    }
}
