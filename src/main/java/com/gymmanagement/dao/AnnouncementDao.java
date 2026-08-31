package com.gymmanagement.dao;

import com.gymmanagement.model.Announcement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class AnnouncementDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Announcement> mapper = (rs, rowNum) -> {
        Announcement a = new Announcement(); a.setId(rs.getInt("id")); a.setTitle(rs.getString("title"));
        a.setMessage(rs.getString("message")); a.setPriority(rs.getString("priority"));
        a.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime()); return a;
    };
    public List<Announcement> findAll() { return jdbc.query("SELECT * FROM announcements ORDER BY created_at DESC", mapper); }
    public List<Announcement> findLatest(int limit) { return jdbc.query("SELECT * FROM announcements ORDER BY created_at DESC LIMIT ?", mapper, limit); }
    public int save(Announcement a) { return jdbc.update("INSERT INTO announcements (title, message, priority) VALUES (?,?,?)", a.getTitle(), a.getMessage(), a.getPriority()); }
    public int delete(int id) { return jdbc.update("DELETE FROM announcements WHERE id = ?", id); }
}
