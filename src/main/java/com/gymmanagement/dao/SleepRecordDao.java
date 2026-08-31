package com.gymmanagement.dao;

import com.gymmanagement.model.SleepRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class SleepRecordDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<SleepRecord> mapper = (rs, rowNum) -> {
        SleepRecord s = new SleepRecord(); s.setId(rs.getInt("id")); s.setMemberId(rs.getInt("member_id"));
        s.setSleepHours(rs.getDouble("sleep_hours")); s.setQuality(rs.getString("quality"));
        s.setBedTime(rs.getTime("bed_time") != null ? rs.getTime("bed_time").toLocalTime() : null);
        s.setWakeTime(rs.getTime("wake_time") != null ? rs.getTime("wake_time").toLocalTime() : null);
        s.setLogDate(rs.getDate("log_date") != null ? rs.getDate("log_date").toLocalDate() : null); return s;
    };
    public List<SleepRecord> findByMember(int memberId) { return jdbc.query("SELECT * FROM sleep_records WHERE member_id = ? ORDER BY log_date DESC", mapper, memberId); }
    public SleepRecord findLatest(int memberId) {
        try { return jdbc.queryForObject("SELECT * FROM sleep_records WHERE member_id = ? ORDER BY log_date DESC LIMIT 1", mapper, memberId); }
        catch (Exception e) { return null; }
    }
    public int save(SleepRecord s) { return jdbc.update("INSERT INTO sleep_records (member_id, sleep_hours, quality, bed_time, wake_time, log_date) VALUES (?,?,?,?,?,?)", s.getMemberId(), s.getSleepHours(), s.getQuality(), s.getBedTime(), s.getWakeTime(), s.getLogDate()); }
    public int delete(int id) { return jdbc.update("DELETE FROM sleep_records WHERE id = ?", id); }
}
