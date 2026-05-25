package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class HasilDetailResponse {
    @SerializedName("kuis")
    private HasilItemDto kuis;

    @SerializedName("detail")
    private List<DetailKuisDto> detail;

    @SerializedName("statistik")
    private StatistikDto statistik;

    public HasilItemDto getKuis() { return kuis; }
    public List<DetailKuisDto> getDetail() { return detail; }
    public StatistikDto getStatistik() { return statistik; }
}
