package com.gymmanagement.model;

import java.time.LocalDate;

public class Member {
    private Integer id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String emergencyContact;
    private String gender;
    private LocalDate dob;
    private String bloodGroup;
    private String address;
    private String membershipType;
    private LocalDate startDate;
    private LocalDate endDate;
    private double heightCm;
    private double weightKg;
    private double goalWeightKg;
    private int age;
    private double bmi;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String e) { this.emergencyContact = e; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bg) { this.bloodGroup = bg; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String mt) { this.membershipType = mt; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate sd) { this.startDate = sd; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate ed) { this.endDate = ed; }
    public double getHeightCm() { return heightCm; }
    public void setHeightCm(double h) { this.heightCm = h; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double w) { this.weightKg = w; }
    public double getGoalWeightKg() { return goalWeightKg; }
    public void setGoalWeightKg(double g) { this.goalWeightKg = g; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getBmi() { return bmi; }
    public void setBmi(double bmi) { this.bmi = bmi; }
}
