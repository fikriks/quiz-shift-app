package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.SubmitAnswerResponse;
import com.rian.quizshift.data.repository.QuizRepository;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SubmitAnswerUseCase {
    private final QuizRepository quizRepository;

    public SubmitAnswerUseCase(Context context) {
        this.quizRepository = new QuizRepository(context);
    }

    public void execute(int idKuis, int idSoal, String jawaban, int urutanSoal,
                       final SubmitAnswerCallback callback) {
        quizRepository.submitAnswer(idKuis, idSoal, jawaban, urutanSoal)
                .enqueue(new Callback<ApiResponse<SubmitAnswerResponse>>() {
                    @Override
                    public void onResponse(Call<ApiResponse<SubmitAnswerResponse>> call,
                                         Response<ApiResponse<SubmitAnswerResponse>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            ApiResponse<SubmitAnswerResponse> apiResponse = response.body();
                            if (apiResponse.isSuccess()) {
                                boolean isBenar = false;
                                if (apiResponse.getData() != null) {
                                    isBenar = apiResponse.getData().isBenar();
                                }
                                callback.onSuccess(isBenar);
                            } else {
                                callback.onError(apiResponse.getMessage());
                            }
                        } else {
                            callback.onError("Gagal menyimpan jawaban: " + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<SubmitAnswerResponse>> call, Throwable t) {
                        callback.onError("Kesalahan jaringan: " + t.getMessage());
                    }
                });
    }

    public interface SubmitAnswerCallback {
        void onSuccess(boolean isCorrect);
        void onError(String message);
    }
}
