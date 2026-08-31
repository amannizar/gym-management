package com.gymmanagement.dao;

import com.gymmanagement.model.DietLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class DietLogDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<DietLog> mapper = (rs, rowNum) -> {
        DietLog d = new DietLog(); d.setId(rs.getInt("id")); d.setMemberId(rs.getInt("member_id"));
        d.setMealType(rs.getString("meal_type")); d.setFoodName(rs.getString("food_name"));
        d.setCalories(rs.getInt("calories")); d.setProteinG(rs.getDouble("protein_g"));
        d.setCarbsG(rs.getDouble("carbs_g")); d.setFatG(rs.getDouble("fat_g"));
        d.setLogDate(rs.getDate("log_date") != null ? rs.getDate("log_date").toLocalDate() : null); return d;
    };
    public List<DietLog> findByMember(int memberId) { return jdbc.query("SELECT * FROM diet_logs WHERE member_id = ? ORDER BY log_date DESC, id DESC", mapper, memberId); }
    public List<DietLog> findByMemberAndDate(int memberId, String date) { return jdbc.query("SELECT * FROM diet_logs WHERE member_id = ? AND log_date = ? ORDER BY id DESC", mapper, memberId, date); }
    public int getTotalCaloriesToday(int memberId) {
        try { return jdbc.queryForObject("SELECT COALESCE(SUM(calories),0) FROM diet_logs WHERE member_id = ? AND log_date = CURRENT_DATE()", Integer.class, memberId); }
        catch (Exception e) { return 0; }
    }
    public int getTotalCaloriesByDate(int memberId, String date) {
        try { return jdbc.queryForObject("SELECT COALESCE(SUM(calories),0) FROM diet_logs WHERE member_id = ? AND log_date = ?", Integer.class, memberId, date); }
        catch (Exception e) { return 0; }
    }
    public int save(DietLog d) { return jdbc.update("INSERT INTO diet_logs (member_id, meal_type, food_name, calories, protein_g, carbs_g, fat_g, log_date) VALUES (?,?,?,?,?,?,?,?)", d.getMemberId(), d.getMealType(), d.getFoodName(), d.getCalories(), d.getProteinG(), d.getCarbsG(), d.getFatG(), d.getLogDate()); }
    public int delete(int id) { return jdbc.update("DELETE FROM diet_logs WHERE id = ?", id); }
}
