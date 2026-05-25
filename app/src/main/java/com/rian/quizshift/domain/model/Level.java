package com.rian.quizshift.domain.model;

public enum Level {
    BEGINNER("BEGINNER", "Pemula", 0, 59),
    INTERMEDIATE("INTERMEDIATE", "Menengah", 60, 79),
    ADVANCED("ADVANCED", "Lanjutan", 80, 100);

    private final String code;
    private final String name;
    private final int minScore;
    private final int maxScore;

    Level(String code, String name, int minScore, int maxScore) {
        this.code = code;
        this.name = name;
        this.minScore = minScore;
        this.maxScore = maxScore;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getMinScore() { return minScore; }
    public int getMaxScore() { return maxScore; }

    public static Level fromCode(String code) {
        for (Level level : values()) {
            if (level.code.equals(code)) {
                return level;
            }
        }
        return BEGINNER;
    }

    public static Level fromScore(int score) {
        if (score >= ADVANCED.minScore) return ADVANCED;
        if (score >= INTERMEDIATE.minScore) return INTERMEDIATE;
        return BEGINNER;
    }

    public int getColorRes() {
        switch (this) {
            case BEGINNER: return android.R.color.holo_blue_dark;
            case INTERMEDIATE: return android.R.color.holo_orange_dark;
            case ADVANCED: return android.R.color.holo_red_dark;
            default: return android.R.color.darker_gray;
        }
    }
}
