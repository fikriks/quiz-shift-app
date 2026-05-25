package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.remote.dto.ApiResponse;
import com.rian.quizshift.data.remote.dto.StatisticsResponse;
import com.rian.quizshift.data.repository.ResultRepository;
import com.rian.quizshift.domain.model.Statistics;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GetStatisticsUseCase {
    private final ResultRepository resultRepository;

    public GetStatisticsUseCase(Context context) {
        this.resultRepository = new ResultRepository(context);
    }

    public void execute(final GetStatisticsCallback callback) {
        resultRepository.getStatistics().enqueue(new Callback<ApiResponse<StatisticsResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<StatisticsResponse>> call,
                                 Response<ApiResponse<StatisticsResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse<StatisticsResponse> apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        Statistics stats = new Statistics(
                            apiResponse.getData().getTotalKuis(),
                            apiResponse.getData().getRataRata(),
                            apiResponse.getData().getLevelCounts()
                        );
                        callback.onSuccess(stats);
                    } else {
                        callback.onError(apiResponse.getMessage());
                    }
                } else {
                    callback.onError("Gagal mengambil statistik: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<StatisticsResponse>> call, Throwable t) {
                callback.onError("Kesalahan jaringan: " + t.getMessage());
            }
        });
    }

    public interface GetStatisticsCallback {
        void onSuccess(Statistics statistics);
        void onError(String message);
    }
}
