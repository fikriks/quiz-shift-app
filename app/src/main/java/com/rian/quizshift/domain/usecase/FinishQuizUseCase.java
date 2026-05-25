package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.QuizResultData;
import com.rian.quizshift.data.repository.QuizRepository;
import com.rian.quizshift.domain.model.QuizResult;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FinishQuizUseCase {
    private final QuizRepository quizRepository;

    public FinishQuizUseCase(Context context) {
        this.quizRepository = new QuizRepository(context);
    }

    public void execute(int idKuis, final FinishQuizCallback callback) {
        quizRepository.finishQuiz(idKuis).enqueue(new Callback<ApiResponse<QuizResultData>>() {
            @Override
            public void onResponse(Call<ApiResponse<QuizResultData>> call,
                                 Response<ApiResponse<QuizResultData>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse<QuizResultData> apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        QuizResult result = mapToQuizResult(apiResponse.getData());
                        callback.onSuccess(result);
                    } else {
                        callback.onError(apiResponse.getMessage());
                    }
                } else {
                    callback.onError("Gagal menyelesaikan kuis: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<QuizResultData>> call, Throwable t) {
                callback.onError("Kesalahan jaringan: " + t.getMessage());
            }
        });
    }

    private QuizResult mapToQuizResult(QuizResultData data) {
        return new QuizResult(
            data.getIdKuis(),
            data.getTotalNilai(),
            data.getPersentase(),
            data.getLevelDitetapkan(),
            data.getStatus(),
            data.getWaktuMulai(),
            data.getWaktuSelesai(),
            data.getTotalBenar(),
            data.getTotalSalah(),
            data.getTotalSoal()
        );
    }

    public interface FinishQuizCallback {
        void onSuccess(QuizResult result);
        void onError(String message);
    }
}
