package com.gymmanagement.model;

import java.time.LocalDate;

public class DietLog {
    private Integer id;
    private Integer memberId;
    private String mealType;
    private String foodName;
    private int calories;
    private double proteinG;
    private double carbsG;
    private double fatG;
    private LocalDate logDate;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public String getMealType() { return mealType; }
    public void setMealType(String m) { this.mealType = m; }
    public String getFoodName() { return foodName; }
    public void setFoodName(String f) { this.foodName = f; }
    public int getCalories() { return calories; }
    public void setCalories(int c) { this.calories = c; }
    public double getProteinG() { return proteinG; }
    public void setProteinG(double p) { this.proteinG = p; }
    public double getCarbsG() { return carbsG; }
    public void setCarbsG(double c) { this.carbsG = c; }
    public double getFatG() { return fatG; }
    public void setFatG(double f) { this.fatG = f; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate d) { this.logDate = d; }
}
