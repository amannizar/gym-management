package com.gymmanagement.model;

import java.time.LocalDate;

public class WorkoutLog {
    private Integer id;
    private Integer memberId;
    private String exerciseName;
    private String muscleGroup;
    private int sets;
    private int reps;
    private double weightKg;
    private int durationMin;
    private int caloriesBurned;
    private LocalDate logDate;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String e) { this.exerciseName = e; }
    public String getMuscleGroup() { return muscleGroup; }
    public void setMuscleGroup(String m) { this.muscleGroup = m; }
    public int getSets() { return sets; }
    public void setSets(int s) { this.sets = s; }
    public int getReps() { return reps; }
    public void setReps(int r) { this.reps = r; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double w) { this.weightKg = w; }
    public int getDurationMin() { return durationMin; }
    public void setDurationMin(int d) { this.durationMin = d; }
    public int getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(int c) { this.caloriesBurned = c; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate d) { this.logDate = d; }
}
