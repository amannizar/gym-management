package com.gymmanagement.model;

public class HealthDeclaration {
    private Integer id;
    private Integer memberId;
    private boolean hasHeartCondition;
    private boolean hasDiabetes;
    private boolean hasAsthma;
    private boolean hasJointProblems;
    private String medications;
    private String allergies;
    private String fitnessGoal;
    private String activityLevel;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public boolean isHasHeartCondition() { return hasHeartCondition; }
    public void setHasHeartCondition(boolean h) { this.hasHeartCondition = h; }
    public boolean isHasDiabetes() { return hasDiabetes; }
    public void setHasDiabetes(boolean h) { this.hasDiabetes = h; }
    public boolean isHasAsthma() { return hasAsthma; }
    public void setHasAsthma(boolean h) { this.hasAsthma = h; }
    public boolean isHasJointProblems() { return hasJointProblems; }
    public void setHasJointProblems(boolean h) { this.hasJointProblems = h; }
    public String getMedications() { return medications; }
    public void setMedications(String m) { this.medications = m; }
    public String getAllergies() { return allergies; }
    public void setAllergies(String a) { this.allergies = a; }
    public String getFitnessGoal() { return fitnessGoal; }
    public void setFitnessGoal(String f) { this.fitnessGoal = f; }
    public String getActivityLevel() { return activityLevel; }
    public void setActivityLevel(String a) { this.activityLevel = a; }
}
