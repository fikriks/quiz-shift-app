package com.rian.quizshift.domain.model;

public class Soal {
    private final int idSoal;
    private final String pertanyaan;
    private final String opsiA;
    private final String opsiB;
    private final String opsiC;
    private final String opsiD;
    private final int idLevel;
    private final String level;
    private final int urutanSoal;
    private String selectedAnswer;

    public Soal(int idSoal, String pertanyaan, String opsiA, String opsiB, String opsiC,
               String opsiD, int idLevel, String level, int urutanSoal) {
        this.idSoal = idSoal;
        this.pertanyaan = pertanyaan;
        this.opsiA = opsiA;
        this.opsiB = opsiB;
        this.opsiC = opsiC;
        this.opsiD = opsiD;
        this.idLevel = idLevel;
        this.level = level;
        this.urutanSoal = urutanSoal;
    }

    public int getIdSoal() { return idSoal; }
    public String getPertanyaan() { return pertanyaan; }
    public String getOpsiA() { return opsiA; }
    public String getOpsiB() { return opsiB; }
    public String getOpsiC() { return opsiC; }
    public String getOpsiD() { return opsiD; }
    public int getIdLevel() { return idLevel; }
    public String getLevel() { return level; }
    public int getUrutanSoal() { return urutanSoal; }
    public String getSelectedAnswer() { return selectedAnswer; }

    public void setSelectedAnswer(String selectedAnswer) {
        this.selectedAnswer = selectedAnswer;
    }

    public boolean hasAnswer() {
        return selectedAnswer != null && !selectedAnswer.isEmpty();
    }
}
