package com.gymmanagement.dao;

import com.gymmanagement.model.WaterIntake;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class WaterIntakeDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<WaterIntake> mapper = (rs, rowNum) -> {
        WaterIntake w = new WaterIntake(); w.setId(rs.getInt("id")); w.setMemberId(rs.getInt("member_id"));
        w.setGlasses(rs.getInt("glasses")); w.setTargetGlasses(rs.getInt("target_glasses"));
        w.setLogDate(rs.getDate("log_date") != null ? rs.getDate("log_date").toLocalDate() : null); return w;
    };
    public WaterIntake findToday(int memberId) {
        try { return jdbc.queryForObject("SELECT * FROM water_intake WHERE member_id = ? AND log_date = CURRENT_DATE()", mapper, memberId); }
        catch (Exception e) { return null; }
    }
    public int addGlass(int memberId) {
        WaterIntake today = findToday(memberId);
        if (today == null) return jdbc.update("INSERT INTO water_intake (member_id, glasses, target_glasses, log_date) VALUES (?,1,8,CURRENT_DATE())", memberId);
        return jdbc.update("UPDATE water_intake SET glasses = glasses + 1 WHERE member_id = ? AND log_date = CURRENT_DATE()", memberId);
    }
    public int reset(int memberId) { return jdbc.update("UPDATE water_intake SET glasses = 0 WHERE member_id = ? AND log_date = CURRENT_DATE()", memberId); }
}
