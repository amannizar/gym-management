package com.gymmanagement.dao;

import com.gymmanagement.model.Trainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class TrainerDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Trainer> mapper = (rs, rowNum) -> {
        Trainer t = new Trainer(); t.setId(rs.getInt("id")); t.setName(rs.getString("name"));
        t.setSpecialty(rs.getString("specialty")); t.setBio(rs.getString("bio"));
        t.setPhone(rs.getString("phone")); t.setEmail(rs.getString("email")); t.setPhotoUrl(rs.getString("photo_url"));
        return t;
    };
    public List<Trainer> findAll() { return jdbc.query("SELECT * FROM trainers ORDER BY id DESC", mapper); }
    public Trainer findById(int id) { try { return jdbc.queryForObject("SELECT * FROM trainers WHERE id = ?", mapper, id); } catch (Exception e) { return null; } }
    public int save(Trainer t) {
        return jdbc.update("INSERT INTO trainers (name, specialty, bio, phone, email, photo_url) VALUES (?,?,?,?,?,?)",
            t.getName(), t.getSpecialty(), t.getBio(), t.getPhone(), t.getEmail(), t.getPhotoUrl());
    }
    public int update(Trainer t) {
        return jdbc.update("UPDATE trainers SET name=?, specialty=?, bio=?, phone=?, email=?, photo_url=? WHERE id=?",
            t.getName(), t.getSpecialty(), t.getBio(), t.getPhone(), t.getEmail(), t.getPhotoUrl(), t.getId());
    }
    public int delete(int id) { return jdbc.update("DELETE FROM trainers WHERE id = ?", id); }
}
