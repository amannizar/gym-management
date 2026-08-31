package com.gymmanagement.dao;

import com.gymmanagement.model.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PaymentDao {
    @Autowired private JdbcTemplate jdbc;
    private final RowMapper<Payment> mapper = (rs, rowNum) -> {
        Payment p = new Payment(); p.setId(rs.getInt("id")); p.setMemberId(rs.getInt("member_id"));
        p.setMemberName(rs.getString("member_name")); p.setAmount(rs.getDouble("amount"));
        p.setPaymentType(rs.getString("payment_type")); p.setStatus(rs.getString("status"));
        p.setDescription(rs.getString("description"));
        p.setDueDate(rs.getDate("due_date") != null ? rs.getDate("due_date").toLocalDate() : null);
        p.setPaidDate(rs.getDate("paid_date") != null ? rs.getDate("paid_date").toLocalDate() : null);
        p.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime()); return p;
    };
    public List<Payment> findAll() { return jdbc.query("SELECT p.*, m.name as member_name FROM payments p LEFT JOIN members m ON p.member_id = m.id ORDER BY p.created_at DESC", mapper); }
    public List<Payment> findByMember(int memberId) { return jdbc.query("SELECT p.*, m.name as member_name FROM payments p LEFT JOIN members m ON p.member_id = m.id WHERE p.member_id = ? ORDER BY p.created_at DESC", mapper, memberId); }
    public List<Payment> findPending() { return jdbc.query("SELECT p.*, m.name as member_name FROM payments p LEFT JOIN members m ON p.member_id = m.id WHERE p.status = 'Pending' ORDER BY p.due_date ASC", mapper); }
    public List<Payment> findOverdue() { return jdbc.query("SELECT p.*, m.name as member_name FROM payments p LEFT JOIN members m ON p.member_id = m.id WHERE p.status = 'Pending' AND p.due_date < CURRENT_DATE() ORDER BY p.due_date ASC", mapper); }
    public double getTotalRevenue() { try { return jdbc.queryForObject("SELECT COALESCE(SUM(amount),0) FROM payments WHERE status = 'Paid'", Double.class); } catch (Exception e) { return 0; } }
    public double getPendingRevenue() { try { return jdbc.queryForObject("SELECT COALESCE(SUM(amount),0) FROM payments WHERE status = 'Pending'", Double.class); } catch (Exception e) { return 0; } }
    public int save(Payment p) { return jdbc.update("INSERT INTO payments (member_id, amount, payment_type, status, description, due_date) VALUES (?,?,?,?,?,?)", p.getMemberId(), p.getAmount(), p.getPaymentType(), p.getStatus(), p.getDescription(), p.getDueDate()); }
    public int markPaid(int id) { return jdbc.update("UPDATE payments SET status = 'Paid', paid_date = CURRENT_DATE() WHERE id = ?", id); }
    public int delete(int id) { return jdbc.update("DELETE FROM payments WHERE id = ?", id); }
}
