package com.gymmanagement.controller;

import com.gymmanagement.dao.*;
import com.gymmanagement.model.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired private MemberDao memberDao;
    @Autowired private TrainerDao trainerDao;
    @Autowired private EquipmentDao equipmentDao;
    @Autowired private AnnouncementDao announcementDao;
    @Autowired private AttendanceDao attendanceDao;
    @Autowired private PaymentDao paymentDao;
    @Autowired private DietLogDao dietLogDao;
    @Autowired private WorkoutLogDao workoutLogDao;
    @Autowired private ProgressLogDao progressLogDao;

    private boolean checkAuth(HttpSession session) { return session.getAttribute("adminId") != null; }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        int total = memberDao.countAll();
        int vip = memberDao.countByType("VIP");
        int activeEq = equipmentDao.countByStatus("Active");
        int todayAttendance = attendanceDao.countToday();
        double revenue = paymentDao.getTotalRevenue();
        double pending = paymentDao.getPendingRevenue();
        model.addAttribute("totalMembers", total);
        model.addAttribute("vipMembers", vip);
        model.addAttribute("regularMembers", total - vip);
        model.addAttribute("totalEquipment", equipmentDao.countAll());
        model.addAttribute("activeEquipment", activeEq);
        model.addAttribute("todayAttendance", todayAttendance);
        model.addAttribute("revenue", revenue);
        model.addAttribute("pendingRevenue", pending);
        model.addAttribute("overduePayments", paymentDao.findOverdue().size());
        model.addAttribute("latestAnnouncement", announcementDao.findLatest(1).stream().findFirst().orElse(null));
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/dashboard";
    }

    @GetMapping("/members")
    public String members(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("members", memberDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/members";
    }

    @GetMapping("/members/{id}")
    public String memberDetails(@PathVariable int id, HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        Member member = memberDao.findById(id);
        if (member == null) return "redirect:/admin/members";
        long daysLeft = member.getEndDate() != null ? ChronoUnit.DAYS.between(LocalDate.now(), member.getEndDate()) : 0;
        model.addAttribute("member", member);
        model.addAttribute("daysLeft", daysLeft);
        model.addAttribute("dietLogs", dietLogDao.findByMember(id));
        model.addAttribute("workoutLogs", workoutLogDao.findByMember(id));
        model.addAttribute("progressLogs", progressLogDao.findByMember(id));
        model.addAttribute("payments", paymentDao.findByMember(id));
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/member-details";
    }

    @GetMapping("/members/delete/{id}")
    public String deleteMember(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        memberDao.delete(id); return "redirect:/admin/members";
    }

    @GetMapping("/trainers")
    public String trainers(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("trainers", trainerDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/trainers";
    }

    @PostMapping("/trainers/add")
    public String addTrainer(@RequestParam String name, @RequestParam(required = false) String specialty,
                             @RequestParam(required = false) String bio, @RequestParam(required = false) String phone,
                             @RequestParam(required = false) String email, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        Trainer t = new Trainer(); t.setName(name); t.setSpecialty(specialty); t.setBio(bio); t.setPhone(phone); t.setEmail(email);
        trainerDao.save(t); return "redirect:/admin/trainers";
    }

    @PostMapping("/trainers/edit")
    public String editTrainer(@ModelAttribute Trainer trainer, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        trainerDao.update(trainer); return "redirect:/admin/trainers";
    }

    @GetMapping("/trainers/delete/{id}")
    public String deleteTrainer(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        trainerDao.delete(id); return "redirect:/admin/trainers";
    }

    @GetMapping("/equipment")
    public String equipment(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("equipmentList", equipmentDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/equipment";
    }

    @PostMapping("/equipment/add")
    public String addEquipment(@RequestParam String name, @RequestParam(required = false) String category,
                               @RequestParam(required = false, defaultValue = "Active") String status,
                               @RequestParam(required = false) String purchaseDate,
                               @RequestParam(required = false) String lastMaintenance,
                               @RequestParam(required = false) String nextMaintenance,
                               @RequestParam(required = false) String notes,
                               @RequestParam(required = false, defaultValue = "1") int quantity,
                               HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        Equipment e = new Equipment(); e.setName(name); e.setCategory(category); e.setStatus(status);
        e.setPurchaseDate(purchaseDate != null && !purchaseDate.isEmpty() ? LocalDate.parse(purchaseDate) : null);
        e.setLastMaintenance(lastMaintenance != null && !lastMaintenance.isEmpty() ? LocalDate.parse(lastMaintenance) : null);
        e.setNextMaintenance(nextMaintenance != null && !nextMaintenance.isEmpty() ? LocalDate.parse(nextMaintenance) : null);
        e.setNotes(notes); e.setQuantity(quantity);
        equipmentDao.save(e); return "redirect:/admin/equipment";
    }

    @PostMapping("/equipment/edit")
    public String editEquipment(@ModelAttribute Equipment equipment, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        equipmentDao.update(equipment); return "redirect:/admin/equipment";
    }

    @GetMapping("/equipment/delete/{id}")
    public String deleteEquipment(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        equipmentDao.delete(id); return "redirect:/admin/equipment";
    }

    @GetMapping("/attendance")
    public String attendance(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("attendanceList", attendanceDao.findAll());
        model.addAttribute("todayAttendance", attendanceDao.findToday());
        model.addAttribute("members", memberDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/attendance";
    }

    @PostMapping("/attendance/checkin")
    public String checkIn(@RequestParam int memberId, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        attendanceDao.checkIn(memberId); return "redirect:/admin/attendance";
    }

    @GetMapping("/attendance/checkout/{id}")
    public String checkOut(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        attendanceDao.checkOut(id); return "redirect:/admin/attendance";
    }

    @GetMapping("/announcements")
    public String announcements(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("announcements", announcementDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/announcements";
    }

    @PostMapping("/announcements/add")
    public String addAnnouncement(@RequestParam String title, @RequestParam String message,
                                  @RequestParam(required = false, defaultValue = "Normal") String priority, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        Announcement a = new Announcement(); a.setTitle(title); a.setMessage(message); a.setPriority(priority);
        announcementDao.save(a); return "redirect:/admin/announcements";
    }

    @GetMapping("/announcements/delete/{id}")
    public String deleteAnnouncement(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        announcementDao.delete(id); return "redirect:/admin/announcements";
    }

    @GetMapping("/payments")
    public String payments(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("payments", paymentDao.findAll());
        model.addAttribute("pendingPayments", paymentDao.findPending());
        model.addAttribute("overduePayments", paymentDao.findOverdue());
        model.addAttribute("members", memberDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/payments";
    }

    @PostMapping("/payments/add")
    public String addPayment(@RequestParam int memberId, @RequestParam double amount,
                             @RequestParam String paymentType, @RequestParam String description,
                             @RequestParam String dueDate, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        Payment p = new Payment(); p.setMemberId(memberId); p.setAmount(amount); p.setPaymentType(paymentType);
        p.setStatus("Pending"); p.setDescription(description); p.setDueDate(LocalDate.parse(dueDate));
        paymentDao.save(p); return "redirect:/admin/payments";
    }

    @GetMapping("/payments/mark-paid/{id}")
    public String markPaid(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        paymentDao.markPaid(id); return "redirect:/admin/payments";
    }

    @GetMapping("/payments/delete/{id}")
    public String deletePayment(@PathVariable int id, HttpSession session) {
        if (!checkAuth(session)) return "redirect:/";
        paymentDao.delete(id); return "redirect:/admin/payments";
    }

    @GetMapping("/reports")
    public String reports(HttpSession session, Model model) {
        if (!checkAuth(session)) return "redirect:/";
        model.addAttribute("totalMembers", memberDao.countAll());
        model.addAttribute("totalRevenue", paymentDao.getTotalRevenue());
        model.addAttribute("pendingRevenue", paymentDao.getPendingRevenue());
        model.addAttribute("totalEquipment", equipmentDao.countAll());
        model.addAttribute("todayAttendance", attendanceDao.countToday());
        model.addAttribute("members", memberDao.findAll());
        model.addAttribute("payments", paymentDao.findAll());
        model.addAttribute("attendance", attendanceDao.findAll());
        model.addAttribute("adminName", session.getAttribute("adminName"));
        return "admin/reports";
    }
}
