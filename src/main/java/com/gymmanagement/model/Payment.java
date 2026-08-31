package com.gymmanagement.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Payment {
    private Integer id;
    private Integer memberId;
    private String memberName;
    private double amount;
    private String paymentType;
    private String status;
    private String description;
    private LocalDate dueDate;
    private LocalDate paidDate;
    private LocalDateTime createdAt;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String n) { this.memberName = n; }
    public double getAmount() { return amount; }
    public void setAmount(double a) { this.amount = a; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String p) { this.paymentType = p; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate d) { this.dueDate = d; }
    public LocalDate getPaidDate() { return paidDate; }
    public void setPaidDate(LocalDate d) { this.paidDate = d; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime c) { this.createdAt = c; }
}
