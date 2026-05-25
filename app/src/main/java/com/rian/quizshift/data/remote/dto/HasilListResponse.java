package com.rian.quizshift.data.remote.dto;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class HasilListResponse {
    @SerializedName("hasil")
    private List<HasilItemDto> hasil;

    @SerializedName("total_hasil")
    private int totalHasil;

    public List<HasilItemDto> getHasil() { return hasil; }
    public int getTotalHasil() { return totalHasil; }
}
