package com.gymmanagement.dao;

import com.gymmanagement.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class AdminDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Admin> mapper = (rs, rowNum) -> {
        Admin a = new Admin(); a.setId(rs.getInt("id")); a.setUsername(rs.getString("username")); a.setPassword(rs.getString("password")); return a;
    };
    public Admin findByUsername(String username) {
        try { return jdbc.queryForObject("SELECT * FROM admins WHERE username = ?", mapper, username); }
        catch (Exception e) { return null; }
    }
}
