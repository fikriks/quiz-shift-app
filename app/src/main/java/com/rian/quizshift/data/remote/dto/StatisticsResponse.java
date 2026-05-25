package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

public class StatisticsResponse {
    @SerializedName("total_kuis")
    private int totalKuis;

    @SerializedName("rata_rata")
    private int rataRata;

    @SerializedName("level_counts")
    private Map<String, Integer> levelCounts;

    public int getTotalKuis() { return totalKuis; }
    public int getRataRata() { return rataRata; }
    public Map<String, Integer> getLevelCounts() { return levelCounts; }
}
