package com.gymmanagement.model;

import java.time.LocalDate;

public class ProgressLog {
    private Integer id;
    private Integer memberId;
    private double weightKg;
    private double heightCm;
    private double bmi;
    private double bodyFatPercent;
    private double muscleMassKg;
    private LocalDate logDate;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double w) { this.weightKg = w; }
    public double getHeightCm() { return heightCm; }
    public void setHeightCm(double h) { this.heightCm = h; }
    public double getBmi() { return bmi; }
    public void setBmi(double b) { this.bmi = b; }
    public double getBodyFatPercent() { return bodyFatPercent; }
    public void setBodyFatPercent(double b) { this.bodyFatPercent = b; }
    public double getMuscleMassKg() { return muscleMassKg; }
    public void setMuscleMassKg(double m) { this.muscleMassKg = m; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate d) { this.logDate = d; }
}
