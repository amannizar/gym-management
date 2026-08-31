package com.gymmanagement.dao;

import com.gymmanagement.model.HealthDeclaration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class HealthDeclarationDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<HealthDeclaration> mapper = (rs, rowNum) -> {
        HealthDeclaration h = new HealthDeclaration(); h.setId(rs.getInt("id")); h.setMemberId(rs.getInt("member_id"));
        h.setHasHeartCondition(rs.getBoolean("has_heart_condition")); h.setHasDiabetes(rs.getBoolean("has_diabetes"));
        h.setHasAsthma(rs.getBoolean("has_asthma")); h.setHasJointProblems(rs.getBoolean("has_joint_problems"));
        h.setMedications(rs.getString("medications")); h.setAllergies(rs.getString("allergies"));
        h.setFitnessGoal(rs.getString("fitness_goal")); h.setActivityLevel(rs.getString("activity_level")); return h;
    };
    public HealthDeclaration findByMember(int memberId) {
        try { return jdbc.queryForObject("SELECT * FROM health_declarations WHERE member_id = ?", mapper, memberId); }
        catch (Exception e) { return null; }
    }
    public int save(HealthDeclaration h) {
        return jdbc.update("INSERT INTO health_declarations (member_id, has_heart_condition, has_diabetes, has_asthma, has_joint_problems, medications, allergies, fitness_goal, activity_level) VALUES (?,?,?,?,?,?,?,?,?)",
            h.getMemberId(), h.isHasHeartCondition(), h.isHasDiabetes(), h.isHasAsthma(), h.isHasJointProblems(),
            h.getMedications(), h.getAllergies(), h.getFitnessGoal(), h.getActivityLevel());
    }
    public int update(HealthDeclaration h) {
        return jdbc.update("UPDATE health_declarations SET has_heart_condition=?, has_diabetes=?, has_asthma=?, has_joint_problems=?, medications=?, allergies=?, fitness_goal=?, activity_level=? WHERE member_id=?",
            h.isHasHeartCondition(), h.isHasDiabetes(), h.isHasAsthma(), h.isHasJointProblems(),
            h.getMedications(), h.getAllergies(), h.getFitnessGoal(), h.getActivityLevel(), h.getMemberId());
    }
}
