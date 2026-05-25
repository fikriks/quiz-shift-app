package com.rian.quizshift.domain.model;

public class QuizHistory {
    private final int idKuis;
    private final String namaKuis;
    private final int totalNilai;
    private final int persentase;
    private final Level level;
    private final String status;
    private final String waktuMulai;
    private final String waktuSelesai;

    public QuizHistory(int idKuis, String namaKuis, int totalNilai, int persentase,
                      String levelDitetapkan, String status, String waktuMulai, String waktuSelesai) {
        this.idKuis = idKuis;
        this.namaKuis = namaKuis;
        this.totalNilai = totalNilai;
        this.persentase = persentase;
        this.level = Level.fromCode(levelDitetapkan);
        this.status = status;
        this.waktuMulai = waktuMulai;
        this.waktuSelesai = waktuSelesai;
    }

    public int getIdKuis() { return idKuis; }
    public String getNamaKuis() { return namaKuis; }
    public int getTotalNilai() { return totalNilai; }
    public int getPersentase() { return persentase; }
    public Level getLevel() { return level; }
    public String getStatus() { return status; }
    public String getWaktuMulai() { return waktuMulai; }
    public String getWaktuSelesai() { return waktuSelesai; }
}
