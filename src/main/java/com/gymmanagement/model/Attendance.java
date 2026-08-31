package com.gymmanagement.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Attendance {
    private Integer id;
    private Integer memberId;
    private String memberName;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private String status;
    private LocalDate date;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer m) { this.memberId = m; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String n) { this.memberName = n; }
    public LocalDateTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalDateTime c) { this.checkInTime = c; }
    public LocalDateTime getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(LocalDateTime c) { this.checkOutTime = c; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate d) { this.date = d; }
}
