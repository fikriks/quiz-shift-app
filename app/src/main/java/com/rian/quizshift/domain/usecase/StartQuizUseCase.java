package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.KuisStartResponse;
import com.rian.quizshift.data.remote.dto.SoalDto;
import com.rian.quizshift.data.repository.QuizRepository;
import com.rian.quizshift.domain.model.QuizSession;
import com.rian.quizshift.domain.model.Soal;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StartQuizUseCase {
    private final QuizRepository quizRepository;

    public StartQuizUseCase(Context context) {
        this.quizRepository = new QuizRepository(context);
    }

    public void execute(final StartQuizCallback callback) {
        quizRepository.startQuiz().enqueue(new Callback<ApiResponse<KuisStartResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<KuisStartResponse>> call,
                                 Response<ApiResponse<KuisStartResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse<KuisStartResponse> apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        KuisStartResponse data = apiResponse.getData();
                        QuizSession session = mapToQuizSession(data);
                        callback.onSuccess(session);
                    } else {
                        callback.onError(apiResponse.getMessage());
                    }
                } else {
                    callback.onError("Gagal memulai kuis: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<KuisStartResponse>> call, Throwable t) {
                callback.onError("Kesalahan jaringan: " + t.getMessage());
            }
        });
    }

    private QuizSession mapToQuizSession(KuisStartResponse response) {
        List<Soal> questions = new ArrayList<>();
        if (response.getSoal() != null) {
            for (SoalDto dto : response.getSoal()) {
                Soal soal = new Soal(
                    dto.getIdSoal(),
                    dto.getPertanyaan(),
                    dto.getOpsiA(),
                    dto.getOpsiB(),
                    dto.getOpsiC(),
                    dto.getOpsiD(),
                    dto.getIdLevel(),
                    dto.getLevel(),
                    dto.getUrutanSoal() != null ? dto.getUrutanSoal() : 0
                );
                questions.add(soal);
            }
        }
        return new QuizSession(
            response.getIdKuis(),
            questions,
            response.getWaktuMulai(),
            response.getStatus() != null ? response.getStatus() : "BERLANGSUNG"
        );
    }

    public interface StartQuizCallback {
        void onSuccess(QuizSession quizSession);
        void onError(String message);
    }
}
