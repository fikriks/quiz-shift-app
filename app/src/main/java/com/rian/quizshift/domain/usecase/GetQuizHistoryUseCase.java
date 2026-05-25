package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.HasilItemDto;
import com.rian.quizshift.data.remote.dto.HasilListResponse;
import com.rian.quizshift.data.repository.ResultRepository;
import com.rian.quizshift.domain.model.QuizHistory;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GetQuizHistoryUseCase {
    private final ResultRepository resultRepository;

    public GetQuizHistoryUseCase(Context context) {
        this.resultRepository = new ResultRepository(context);
    }

    public void execute(final GetHistoryCallback callback) {
        resultRepository.getQuizHistory().enqueue(new Callback<ApiResponse<HasilListResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<HasilListResponse>> call,
                                 Response<ApiResponse<HasilListResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse<HasilListResponse> apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        List<QuizHistory> history = mapToQuizHistory(apiResponse.getData());
                        callback.onSuccess(history);
                    } else {
                        callback.onError(apiResponse.getMessage());
                    }
                } else {
                    callback.onError("Gagal mengambil riwayat: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<HasilListResponse>> call, Throwable t) {
                callback.onError("Kesalahan jaringan: " + t.getMessage());
            }
        });
    }

    private List<QuizHistory> mapToQuizHistory(HasilListResponse response) {
        List<QuizHistory> history = new ArrayList<>();
        if (response.getHasil() != null) {
            for (HasilItemDto dto : response.getHasil()) {
                history.add(new QuizHistory(
                    dto.getIdKuis(),
                    dto.getNamaKuis(),
                    dto.getTotalNilai(),
                    dto.getPersentase(),
                    dto.getLevelDitetapkan(),
                    dto.getStatus(),
                    dto.getWaktuMulai(),
                    dto.getWaktuSelesai()
                ));
            }
        }
        return history;
    }

    public interface GetHistoryCallback {
        void onSuccess(List<QuizHistory> history);
        void onError(String message);
    }
}
