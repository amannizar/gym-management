package com.gymmanagement.controller;

import com.gymmanagement.dao.AdminDao;
import com.gymmanagement.dao.MemberDao;
import com.gymmanagement.model.Admin;
import com.gymmanagement.model.Member;
import jakarta.servlet.http.HttpSession;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.Period;

@Controller
public class AuthController {
    @Autowired private AdminDao adminDao;
    @Autowired private MemberDao memberDao;

    @GetMapping("/")
    public String loginPage() { return "login"; }

    @PostMapping("/login/admin")
    public String adminLogin(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        Admin admin = adminDao.findByUsername(username);
        if (admin != null && BCrypt.checkpw(password, admin.getPassword())) {
            session.setAttribute("adminId", admin.getId());
            session.setAttribute("adminName", admin.getUsername());
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", "Invalid admin credentials");
        return "login";
    }

    @PostMapping("/login/member")
    public String memberLogin(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        Member member = memberDao.findByEmail(email);
        if (member != null && BCrypt.checkpw(password, member.getPassword())) {
            session.setAttribute("memberId", member.getId());
            session.setAttribute("memberName", member.getName());
            return "redirect:/member/dashboard";
        }
        model.addAttribute("error", "Invalid member credentials");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String registerMember(@RequestParam String name, @RequestParam String email, @RequestParam String password,
                                  @RequestParam(required = false) String phone, @RequestParam(required = false) String emergencyContact,
                                  @RequestParam(required = false, defaultValue = "Male") String gender,
                                  @RequestParam(required = false) String dob, @RequestParam(required = false) String bloodGroup,
                                  @RequestParam(required = false) String address,
                                  @RequestParam(required = false, defaultValue = "Monthly") String membershipType,
                                  @RequestParam(required = false, defaultValue = "170") double heightCm,
                                  @RequestParam(required = false, defaultValue = "70") double weightKg,
                                  @RequestParam(required = false, defaultValue = "70") double goalWeightKg,
                                  Model model) {
        if (memberDao.findByEmail(email) != null) {
            model.addAttribute("error", "Email already registered");
            return "register";
        }
        Member m = new Member();
        m.setName(name); m.setEmail(email); m.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
        m.setPhone(phone); m.setEmergencyContact(emergencyContact); m.setGender(gender);
        if (dob != null && !dob.isEmpty()) {
            m.setDob(LocalDate.parse(dob));
            m.setAge(Period.between(m.getDob(), LocalDate.now()).getYears());
        }
        m.setBloodGroup(bloodGroup); m.setAddress(address); m.setMembershipType(membershipType);
        m.setStartDate(LocalDate.now());
        int months = membershipType.equals("Yearly") ? 12 : (membershipType.equals("Quarterly") ? 3 : 1);
        m.setEndDate(LocalDate.now().plusMonths(months));
        m.setHeightCm(heightCm); m.setWeightKg(weightKg); m.setGoalWeightKg(goalWeightKg);
        double bmi = Math.round(weightKg / Math.pow(heightCm / 100, 2) * 10) / 10.0;
        m.setBmi(bmi); m.setAge(m.getAge() > 0 ? m.getAge() : 25);
        memberDao.save(m);
        model.addAttribute("success", "Member registered successfully! Please login.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) { session.invalidate(); return "redirect:/"; }
}
