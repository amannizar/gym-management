package com.gymmanagement.dao;

import com.gymmanagement.model.Equipment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class EquipmentDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Equipment> mapper = (rs, rowNum) -> {
        Equipment e = new Equipment(); e.setId(rs.getInt("id")); e.setName(rs.getString("name"));
        e.setCategory(rs.getString("category")); e.setStatus(rs.getString("status"));
        e.setPurchaseDate(rs.getDate("purchase_date") != null ? rs.getDate("purchase_date").toLocalDate() : null);
        e.setLastMaintenance(rs.getDate("last_maintenance") != null ? rs.getDate("last_maintenance").toLocalDate() : null);
        e.setNextMaintenance(rs.getDate("next_maintenance") != null ? rs.getDate("next_maintenance").toLocalDate() : null);
        e.setNotes(rs.getString("notes")); e.setQuantity(rs.getInt("quantity"));
        return e;
    };
    public List<Equipment> findAll() { return jdbc.query("SELECT * FROM equipment ORDER BY id DESC", mapper); }
    public List<Equipment> findByStatus(String status) { return jdbc.query("SELECT * FROM equipment WHERE status = ? ORDER BY id DESC", mapper, status); }
    public int countAll() { return jdbc.queryForObject("SELECT COUNT(*) FROM equipment", Integer.class); }
    public int countByStatus(String status) { return jdbc.queryForObject("SELECT COUNT(*) FROM equipment WHERE status = ?", Integer.class, status); }
    public int save(Equipment e) {
        return jdbc.update("INSERT INTO equipment (name, category, status, purchase_date, last_maintenance, next_maintenance, notes, quantity) VALUES (?,?,?,?,?,?,?,?)",
            e.getName(), e.getCategory(), e.getStatus(), e.getPurchaseDate(), e.getLastMaintenance(), e.getNextMaintenance(), e.getNotes(), e.getQuantity());
    }
    public int update(Equipment e) {
        return jdbc.update("UPDATE equipment SET name=?, category=?, status=?, purchase_date=?, last_maintenance=?, next_maintenance=?, notes=?, quantity=? WHERE id=?",
            e.getName(), e.getCategory(), e.getStatus(), e.getPurchaseDate(), e.getLastMaintenance(), e.getNextMaintenance(), e.getNotes(), e.getQuantity(), e.getId());
    }
    public int delete(int id) { return jdbc.update("DELETE FROM equipment WHERE id = ?", id); }
}
