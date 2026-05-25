package com.rian.quizshift.domain.model;

import java.util.HashMap;
import java.util.Map;

public class Statistics {
    private final int totalKuis;
    private final int rataRata;
    private final Map<Level, Integer> levelCounts;

    public Statistics(int totalKuis, int rataRata, Map<String, Integer> levelCounts) {
        this.totalKuis = totalKuis;
        this.rataRata = rataRata;
        this.levelCounts = new HashMap<>();
        if (levelCounts != null) {
            for (Map.Entry<String, Integer> entry : levelCounts.entrySet()) {
                this.levelCounts.put(Level.fromCode(entry.getKey()), entry.getValue());
            }
        }
    }

    public int getTotalKuis() { return totalKuis; }
    public int getRataRata() { return rataRata; }
    public Map<Level, Integer> getLevelCounts() { return levelCounts; }

    public Level getOverallLevel() {
        return Level.fromScore(rataRata);
    }

    public int getBeginnerCount() {
        return levelCounts.getOrDefault(Level.BEGINNER, 0);
    }

    public int getIntermediateCount() {
        return levelCounts.getOrDefault(Level.INTERMEDIATE, 0);
    }

    public int getAdvancedCount() {
        return levelCounts.getOrDefault(Level.ADVANCED, 0);
    }
}
