package com.rian.quizshift.domain.model;

import java.util.ArrayList;
import java.util.List;

public class QuizSession {
    private final int idKuis;
    private final List<Soal> questions;
    private final String startTime;
    private final String status;
    private int currentPosition;

    public QuizSession(int idKuis, List<Soal> questions, String startTime, String status) {
        this.idKuis = idKuis;
        this.questions = questions != null ? questions : new ArrayList<>();
        this.startTime = startTime;
        this.status = status;
        this.currentPosition = 0;
    }

    public int getIdKuis() { return idKuis; }
    public List<Soal> getQuestions() { return questions; }
    public String getStartTime() { return startTime; }
    public String getStatus() { return status; }

    public int getCurrentPosition() { return currentPosition; }
    public void setCurrentPosition(int position) {
        this.currentPosition = Math.max(0, Math.min(position, questions.size() - 1));
    }

    public Soal getCurrentQuestion() {
        if (currentPosition >= 0 && currentPosition < questions.size()) {
            return questions.get(currentPosition);
        }
        return null;
    }

    public boolean canGoNext() {
        return currentPosition < questions.size() - 1;
    }

    public boolean canGoPrevious() {
        return currentPosition > 0;
    }

    public void goNext() {
        if (canGoNext()) currentPosition++;
    }

    public void goPrevious() {
        if (canGoPrevious()) currentPosition--;
    }

    public int getTotalQuestions() { return questions.size(); }
    public int getAnsweredCount() {
        int count = 0;
        for (Soal q : questions) {
            if (q.hasAnswer()) count++;
        }
        return count;
    }
    public boolean isAllAnswered() {
        return getAnsweredCount() == questions.size();
    }
}
