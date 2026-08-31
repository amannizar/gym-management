package com.gymmanagement.dao;

import com.gymmanagement.model.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class MemberDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Member> mapper = (rs, rowNum) -> {
        Member m = new Member();
        m.setId(rs.getInt("id")); m.setName(rs.getString("name")); m.setEmail(rs.getString("email"));
        m.setPassword(rs.getString("password")); m.setPhone(rs.getString("phone"));
        m.setEmergencyContact(rs.getString("emergency_contact")); m.setGender(rs.getString("gender"));
        m.setDob(rs.getDate("dob") != null ? rs.getDate("dob").toLocalDate() : null);
        m.setBloodGroup(rs.getString("blood_group")); m.setAddress(rs.getString("address"));
        m.setMembershipType(rs.getString("membership_type"));
        m.setStartDate(rs.getDate("start_date") != null ? rs.getDate("start_date").toLocalDate() : null);
        m.setEndDate(rs.getDate("end_date") != null ? rs.getDate("end_date").toLocalDate() : null);
        m.setHeightCm(rs.getDouble("height_cm")); m.setWeightKg(rs.getDouble("weight_kg"));
        m.setGoalWeightKg(rs.getDouble("goal_weight_kg")); m.setAge(rs.getInt("age")); m.setBmi(rs.getDouble("bmi"));
        return m;
    };
    public Member findByEmail(String email) { try { return jdbc.queryForObject("SELECT * FROM members WHERE email = ?", mapper, email); } catch (Exception e) { return null; } }
    public Member findById(int id) { try { return jdbc.queryForObject("SELECT * FROM members WHERE id = ?", mapper, id); } catch (Exception e) { return null; } }
    public List<Member> findAll() { return jdbc.query("SELECT * FROM members ORDER BY created_at DESC", mapper); }
    public int countAll() { return jdbc.queryForObject("SELECT COUNT(*) FROM members", Integer.class); }
    public int countByType(String type) { return jdbc.queryForObject("SELECT COUNT(*) FROM members WHERE membership_type = ?", Integer.class, type); }
    public int save(Member m) {
        return jdbc.update("INSERT INTO members (name, email, password, phone, emergency_contact, gender, dob, blood_group, address, membership_type, start_date, end_date, height_cm, weight_kg, goal_weight_kg, age, bmi) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
            m.getName(), m.getEmail(), m.getPassword(), m.getPhone(), m.getEmergencyContact(), m.getGender(), m.getDob(),
            m.getBloodGroup(), m.getAddress(), m.getMembershipType(), m.getStartDate(), m.getEndDate(),
            m.getHeightCm(), m.getWeightKg(), m.getGoalWeightKg(), m.getAge(), m.getBmi());
    }
    public int update(Member m) {
        return jdbc.update("UPDATE members SET name=?, email=?, phone=?, emergency_contact=?, gender=?, dob=?, blood_group=?, address=?, membership_type=?, start_date=?, end_date=?, height_cm=?, weight_kg=?, goal_weight_kg=?, age=?, bmi=? WHERE id=?",
            m.getName(), m.getEmail(), m.getPhone(), m.getEmergencyContact(), m.getGender(), m.getDob(), m.getBloodGroup(),
            m.getAddress(), m.getMembershipType(), m.getStartDate(), m.getEndDate(), m.getHeightCm(), m.getWeightKg(),
            m.getGoalWeightKg(), m.getAge(), m.getBmi(), m.getId());
    }
    public int delete(int id) { return jdbc.update("DELETE FROM members WHERE id = ?", id); }
    public int updateBmi(int id, double bmi) { return jdbc.update("UPDATE members SET bmi = ? WHERE id = ?", bmi, id); }
}
