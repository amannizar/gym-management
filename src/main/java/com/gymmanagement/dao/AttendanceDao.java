package com.gymmanagement.dao;

import com.gymmanagement.model.Attendance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class AttendanceDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Attendance> mapper = (rs, rowNum) -> {
        Attendance a = new Attendance(); a.setId(rs.getInt("id")); a.setMemberId(rs.getInt("member_id"));
        a.setCheckInTime(rs.getTimestamp("check_in_time") != null ? rs.getTimestamp("check_in_time").toLocalDateTime() : null);
        a.setCheckOutTime(rs.getTimestamp("check_out_time") != null ? rs.getTimestamp("check_out_time").toLocalDateTime() : null);
        a.setStatus(rs.getString("status")); a.setDate(rs.getDate("date") != null ? rs.getDate("date").toLocalDate() : null);
        return a;
    };
    public List<Attendance> findAll() { return jdbc.query("SELECT a.*, m.name as member_name FROM attendance a JOIN members m ON a.member_id = m.id ORDER BY a.date DESC, a.id DESC", (rs, rowNum) -> { Attendance a = mapper.mapRow(rs, rowNum); a.setMemberName(rs.getString("member_name")); return a; }); }
    public List<Attendance> findByMember(int memberId) { return jdbc.query("SELECT * FROM attendance WHERE member_id = ? ORDER BY date DESC", mapper, memberId); }
    public List<Attendance> findToday() { return jdbc.query("SELECT a.*, m.name as member_name FROM attendance a JOIN members m ON a.member_id = m.id WHERE a.date = CURRENT_DATE() ORDER BY a.check_in_time DESC", (rs, rowNum) -> { Attendance a = mapper.mapRow(rs, rowNum); a.setMemberName(rs.getString("member_name")); return a; }); }
    public int countToday() { return jdbc.queryForObject("SELECT COUNT(*) FROM attendance WHERE date = CURRENT_DATE()", Integer.class); }
    public int checkIn(int memberId) { return jdbc.update("INSERT INTO attendance (member_id, check_in_time, status, date) VALUES (?, NOW(), 'Present', CURRENT_DATE())", memberId); }
    public int checkOut(int attendanceId) { return jdbc.update("UPDATE attendance SET check_out_time = NOW() WHERE id = ? AND check_out_time IS NULL", attendanceId); }
}
