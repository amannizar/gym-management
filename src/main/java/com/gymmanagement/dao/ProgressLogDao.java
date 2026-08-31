package com.gymmanagement.dao;

import com.gymmanagement.model.ProgressLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ProgressLogDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<ProgressLog> mapper = (rs, rowNum) -> {
        ProgressLog p = new ProgressLog(); p.setId(rs.getInt("id")); p.setMemberId(rs.getInt("member_id"));
        p.setWeightKg(rs.getDouble("weight_kg")); p.setHeightCm(rs.getDouble("height_cm")); p.setBmi(rs.getDouble("bmi"));
        p.setBodyFatPercent(rs.getDouble("body_fat_percent")); p.setMuscleMassKg(rs.getDouble("muscle_mass_kg"));
        p.setLogDate(rs.getDate("log_date") != null ? rs.getDate("log_date").toLocalDate() : null); return p;
    };
    public List<ProgressLog> findByMember(int memberId) { return jdbc.query("SELECT * FROM progress_logs WHERE member_id = ? ORDER BY log_date DESC", mapper, memberId); }
    public int save(ProgressLog p) { return jdbc.update("INSERT INTO progress_logs (member_id, weight_kg, height_cm, bmi, body_fat_percent, muscle_mass_kg, log_date) VALUES (?,?,?,?,?,?,?)", p.getMemberId(), p.getWeightKg(), p.getHeightCm(), p.getBmi(), p.getBodyFatPercent(), p.getMuscleMassKg(), p.getLogDate()); }
    public int delete(int id) { return jdbc.update("DELETE FROM progress_logs WHERE id = ?", id); }
}
