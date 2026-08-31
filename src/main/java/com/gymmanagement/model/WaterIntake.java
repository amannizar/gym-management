package com.gymmanagement.model;

import java.time.LocalDate;

public class WaterIntake {
    private Integer id;
    private Integer memberId;
    private int glasses;
    private int targetGlasses;
    private LocalDate logDate;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public int getGlasses() { return glasses; }
    public void setGlasses(int g) { this.glasses = g; }
    public int getTargetGlasses() { return targetGlasses; }
    public void setTargetGlasses(int t) { this.targetGlasses = t; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate d) { this.logDate = d; }
}
