package com.gymmanagement.dao;

import com.gymmanagement.model.MemberPlan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class MemberPlanDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<MemberPlan> mapper = (rs, rowNum) -> {
        MemberPlan p = new MemberPlan(); p.setId(rs.getInt("id")); p.setMemberId(rs.getInt("member_id"));
        p.setPlanName(rs.getString("plan_name")); p.setPlanContent(rs.getString("plan_content"));
        p.setPlanType(rs.getString("plan_type")); p.setCalories(rs.getInt("calories")); return p;
    };
    public List<MemberPlan> findByMemberAndType(int memberId, String type) { return jdbc.query("SELECT * FROM member_plans WHERE member_id = ? AND plan_type = ? ORDER BY id DESC", mapper, memberId, type); }
    public int save(MemberPlan p) { return jdbc.update("INSERT INTO member_plans (member_id, plan_name, plan_content, plan_type, calories) VALUES (?,?,?,?,?)", p.getMemberId(), p.getPlanName(), p.getPlanContent(), p.getPlanType(), p.getCalories()); }
    public int delete(int id) { return jdbc.update("DELETE FROM member_plans WHERE id = ?", id); }
}
