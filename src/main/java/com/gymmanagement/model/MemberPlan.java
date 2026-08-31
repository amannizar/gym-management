package com.gymmanagement.model;

public class MemberPlan {
    private Integer id;
    private Integer memberId;
    private String planName;
    private String planContent;
    private String planType;
    private int calories;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public String getPlanName() { return planName; }
    public void setPlanName(String n) { this.planName = n; }
    public String getPlanContent() { return planContent; }
    public void setPlanContent(String p) { this.planContent = p; }
    public String getPlanType() { return planType; }
    public void setPlanType(String t) { this.planType = t; }
    public int getCalories() { return calories; }
    public void setCalories(int c) { this.calories = c; }
}
