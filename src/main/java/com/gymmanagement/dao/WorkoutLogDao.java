package com.gymmanagement.dao;

import com.gymmanagement.model.WorkoutLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class WorkoutLogDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<WorkoutLog> mapper = (rs, rowNum) -> {
        WorkoutLog w = new WorkoutLog(); w.setId(rs.getInt("id")); w.setMemberId(rs.getInt("member_id"));
        w.setExerciseName(rs.getString("exercise_name")); w.setMuscleGroup(rs.getString("muscle_group"));
        w.setSets(rs.getInt("sets")); w.setReps(rs.getInt("reps")); w.setWeightKg(rs.getDouble("weight_kg"));
        w.setDurationMin(rs.getInt("duration_min")); w.setCaloriesBurned(rs.getInt("calories_burned"));
        w.setLogDate(rs.getDate("log_date") != null ? rs.getDate("log_date").toLocalDate() : null); return w;
    };
    public List<WorkoutLog> findByMember(int memberId) { return jdbc.query("SELECT * FROM workout_logs WHERE member_id = ? ORDER BY log_date DESC, id DESC", mapper, memberId); }
    public List<WorkoutLog> findByMemberAndDate(int memberId, String date) { return jdbc.query("SELECT * FROM workout_logs WHERE member_id = ? AND log_date = ? ORDER BY id DESC", mapper, memberId, date); }
    public int getTotalCaloriesBurnedToday(int memberId) {
        try { return jdbc.queryForObject("SELECT COALESCE(SUM(calories_burned),0) FROM workout_logs WHERE member_id = ? AND log_date = CURRENT_DATE()", Integer.class, memberId); }
        catch (Exception e) { return 0; }
    }
    public int save(WorkoutLog w) { return jdbc.update("INSERT INTO workout_logs (member_id, exercise_name, muscle_group, sets, reps, weight_kg, duration_min, calories_burned, log_date) VALUES (?,?,?,?,?,?,?,?,?)", w.getMemberId(), w.getExerciseName(), w.getMuscleGroup(), w.getSets(), w.getReps(), w.getWeightKg(), w.getDurationMin(), w.getCaloriesBurned(), w.getLogDate()); }
    public int delete(int id) { return jdbc.update("DELETE FROM workout_logs WHERE id = ?", id); }
}
