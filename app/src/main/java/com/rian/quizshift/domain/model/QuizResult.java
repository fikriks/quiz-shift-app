package com.rian.quizshift.domain.model;

import java.io.Serializable;

public class QuizResult implements Serializable {
    private final int idKuis;
    private final int totalNilai;
    private final int persentase;
    private final Level level;
    private final String status;
    private final String waktuMulai;
    private final String waktuSelesai;
    private final int totalBenar;
    private final int totalSalah;
    private final int totalSoal;

    public QuizResult(int idKuis, int totalNilai, int persentase, String levelDitetapkan,
                     String status, String waktuMulai, String waktuSelesai,
                     int totalBenar, int totalSalah, int totalSoal) {
        this.idKuis = idKuis;
        this.totalNilai = totalNilai;
        this.persentase = persentase;
        this.level = Level.fromCode(levelDitetapkan);
        this.status = status;
        this.waktuMulai = waktuMulai;
        this.waktuSelesai = waktuSelesai;
        this.totalBenar = totalBenar;
        this.totalSalah = totalSalah;
        this.totalSoal = totalSoal;
    }

    public int getIdKuis() { return idKuis; }
    public int getTotalNilai() { return totalNilai; }
    public int getPersentase() { return persentase; }
    public Level getLevel() { return level; }
    public String getStatus() { return status; }
    public String getWaktuMulai() { return waktuMulai; }
    public String getWaktuSelesai() { return waktuSelesai; }
    public int getTotalBenar() { return totalBenar; }
    public int getTotalSalah() { return totalSalah; }
    public int getTotalSoal() { return totalSoal; }

    public boolean isPassed() {
        return persentase >= 60;
    }

    public String getGradeLetter() {
        if (persentase >= 80) return "A";
        if (persentase >= 70) return "B";
        if (persentase >= 60) return "C";
        if (persentase >= 50) return "D";
        return "E";
    }
}
