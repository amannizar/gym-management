package com.gymmanagement.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class SleepRecord {
    private Integer id;
    private Integer memberId;
    private double sleepHours;
    private String quality;
    private LocalTime bedTime;
    private LocalTime wakeTime;
    private LocalDate logDate;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public double getSleepHours() { return sleepHours; }
    public void setSleepHours(double s) { this.sleepHours = s; }
    public String getQuality() { return quality; }
    public void setQuality(String q) { this.quality = q; }
    public LocalTime getBedTime() { return bedTime; }
    public void setBedTime(LocalTime t) { this.bedTime = t; }
    public LocalTime getWakeTime() { return wakeTime; }
    public void setWakeTime(LocalTime t) { this.wakeTime = t; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate d) { this.logDate = d; }
}
