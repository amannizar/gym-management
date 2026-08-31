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
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/member")
public class MemberController {
    @Autowired private MemberDao memberDao;
    @Autowired private MemberPlanDao planDao;
    @Autowired private DietLogDao dietLogDao;
    @Autowired private WorkoutLogDao workoutLogDao;
    @Autowired private WaterIntakeDao waterIntakeDao;
    @Autowired private SleepRecordDao sleepRecordDao;
    @Autowired private HealthDeclarationDao healthDao;
    @Autowired private ProgressLogDao progressDao;
    @Autowired private PaymentDao paymentDao;
    @Autowired private AnnouncementDao announcementDao;

    private boolean checkAuth(HttpSession session) { return session.getAttribute("memberId") != null; }
    private int getMemberId(HttpSession session) { return (int) session.getAttribute("memberId"); }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            Member member = memberDao.findById(memberId);
            if (member == null) return "redirect:/";
            long daysLeft = member.getEndDate() != null ? ChronoUnit.DAYS.between(LocalDate.now(), member.getEndDate()) : 0;
            model.addAttribute("member", member);
            model.addAttribute("daysLeft", daysLeft);
            model.addAttribute("caloriesConsumed", safeInt(() -> dietLogDao.getTotalCaloriesToday(memberId)));
            model.addAttribute("caloriesBurned", safeInt(() -> workoutLogDao.getTotalCaloriesBurnedToday(memberId)));
            model.addAttribute("netCalories", 0);
            model.addAttribute("water", safeObj(() -> waterIntakeDao.findToday(memberId)));
            model.addAttribute("sleep", safeObj(() -> sleepRecordDao.findLatest(memberId)));
            model.addAttribute("latestAnnouncement", safeObj(() -> announcementDao.findLatest(1).stream().findFirst().orElse(null)));
            return "member/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading dashboard");
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            return "member/dashboard";
        }
    }

    @GetMapping("/diet")
    public String diet(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("dietLogs", safeList(() -> dietLogDao.findByMember(memberId)));
            model.addAttribute("plans", safeList(() -> planDao.findByMemberAndType(memberId, "diet")));
            model.addAttribute("totalCaloriesToday", safeInt(() -> dietLogDao.getTotalCaloriesToday(memberId)));
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            return "member/diet";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading diet page");
            model.addAttribute("dietLogs", Collections.emptyList());
            model.addAttribute("plans", Collections.emptyList());
            model.addAttribute("totalCaloriesToday", 0);
            return "member/diet";
        }
    }

    @PostMapping("/diet/add")
    public String addDiet(@RequestParam String mealType, @RequestParam String foodName,
                          @RequestParam int calories, @RequestParam(required = false, defaultValue = "0") double proteinG,
                          @RequestParam(required = false, defaultValue = "0") double carbsG,
                          @RequestParam(required = false, defaultValue = "0") double fatG,
                          @RequestParam(required = false) String logDate, HttpSession session) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            DietLog d = new DietLog(); d.setMemberId(getMemberId(session)); d.setMealType(mealType); d.setFoodName(foodName);
            d.setCalories(calories); d.setProteinG(proteinG); d.setCarbsG(carbsG); d.setFatG(fatG);
            d.setLogDate(logDate != null && !logDate.isEmpty() ? LocalDate.parse(logDate) : LocalDate.now());
            dietLogDao.save(d);
        } catch (Exception e) { /* ignore */ }
        return "redirect:/member/diet";
    }

    @GetMapping("/diet/delete/{id}")
    public String deleteDiet(@PathVariable int id, HttpSession session) {
        try { if (checkAuth(session)) dietLogDao.delete(id); } catch (Exception e) { /* ignore */ }
        return "redirect:/member/diet";
    }

    @GetMapping("/workout")
    public String workout(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("workoutLogs", safeList(() -> workoutLogDao.findByMember(memberId)));
            model.addAttribute("plans", safeList(() -> planDao.findByMemberAndType(memberId, "workout")));
            model.addAttribute("totalCaloriesBurned", safeInt(() -> workoutLogDao.getTotalCaloriesBurnedToday(memberId)));
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            return "member/workout";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading workout page");
            model.addAttribute("workoutLogs", Collections.emptyList());
            model.addAttribute("plans", Collections.emptyList());
            model.addAttribute("totalCaloriesBurned", 0);
            return "member/workout";
        }
    }

    @PostMapping("/workout/add")
    public String addWorkout(@RequestParam String exerciseName, @RequestParam(required = false) String muscleGroup,
                             @RequestParam(required = false, defaultValue = "0") int sets,
                             @RequestParam(required = false, defaultValue = "0") int reps,
                             @RequestParam(required = false, defaultValue = "0") double weightKg,
                             @RequestParam(required = false, defaultValue = "0") int durationMin,
                             @RequestParam(required = false, defaultValue = "0") int caloriesBurned,
                             @RequestParam(required = false) String logDate, HttpSession session) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            WorkoutLog w = new WorkoutLog(); w.setMemberId(getMemberId(session)); w.setExerciseName(exerciseName);
            w.setMuscleGroup(muscleGroup); w.setSets(sets); w.setReps(reps); w.setWeightKg(weightKg);
            w.setDurationMin(durationMin); w.setCaloriesBurned(caloriesBurned);
            w.setLogDate(logDate != null && !logDate.isEmpty() ? LocalDate.parse(logDate) : LocalDate.now());
            workoutLogDao.save(w);
        } catch (Exception e) { /* ignore */ }
        return "redirect:/member/workout";
    }

    @GetMapping("/workout/delete/{id}")
    public String deleteWorkout(@PathVariable int id, HttpSession session) {
        try { if (checkAuth(session)) workoutLogDao.delete(id); } catch (Exception e) { /* ignore */ }
        return "redirect:/member/workout";
    }

    @GetMapping("/ai-coach")
    public String aiCoach(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            model.addAttribute("recentWorkouts", safeList(() -> workoutLogDao.findByMember(memberId)));
            model.addAttribute("recentDiet", safeList(() -> dietLogDao.findByMember(memberId)));
            model.addAttribute("sleep", safeObj(() -> sleepRecordDao.findLatest(memberId)));
            model.addAttribute("water", safeObj(() -> waterIntakeDao.findToday(memberId)));
            return "member/ai-coach";
        } catch (Exception e) {
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            model.addAttribute("recentWorkouts", Collections.emptyList());
            model.addAttribute("recentDiet", Collections.emptyList());
            model.addAttribute("sleep", null);
            model.addAttribute("water", null);
            return "member/ai-coach";
        }
    }

    @GetMapping("/iot")
    public String iot(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            model.addAttribute("recentWorkouts", safeList(() -> workoutLogDao.findByMember(memberId)));
            model.addAttribute("recentSleep", safeList(() -> sleepRecordDao.findByMember(memberId)));
            model.addAttribute("water", safeObj(() -> waterIntakeDao.findToday(memberId)));
            model.addAttribute("progress", safeList(() -> progressDao.findByMember(memberId)));
            return "member/iot";
        } catch (Exception e) {
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            model.addAttribute("recentWorkouts", Collections.emptyList());
            model.addAttribute("recentSleep", Collections.emptyList());
            model.addAttribute("water", null);
            model.addAttribute("progress", Collections.emptyList());
            return "member/iot";
        }
    }

    @GetMapping("/sleep")
    public String sleep(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("sleepRecords", safeList(() -> sleepRecordDao.findByMember(memberId)));
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            return "member/sleep";
        } catch (Exception e) {
            model.addAttribute("sleepRecords", Collections.emptyList());
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            return "member/sleep";
        }
    }

    @PostMapping("/sleep/add")
    public String addSleep(@RequestParam(required = false, defaultValue = "0") double sleepHours, @RequestParam(required = false, defaultValue = "Good") String quality,
                           @RequestParam(required = false) String bedTime,
                           @RequestParam(required = false) String wakeTime,
                           @RequestParam(required = false) String logDate, HttpSession session) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            SleepRecord s = new SleepRecord(); s.setMemberId(getMemberId(session)); s.setSleepHours(sleepHours); s.setQuality(quality);
            s.setBedTime(bedTime != null && !bedTime.isEmpty() ? java.time.LocalTime.parse(bedTime) : null);
            s.setWakeTime(wakeTime != null && !wakeTime.isEmpty() ? java.time.LocalTime.parse(wakeTime) : null);
            s.setLogDate(logDate != null && !logDate.isEmpty() ? LocalDate.parse(logDate) : LocalDate.now());
            sleepRecordDao.save(s);
        } catch (Exception e) { /* ignore */ }
        return "redirect:/member/sleep";
    }

    @GetMapping("/sleep/delete/{id}")
    public String deleteSleep(@PathVariable int id, HttpSession session) {
        try { if (checkAuth(session)) sleepRecordDao.delete(id); } catch (Exception e) { /* ignore */ }
        return "redirect:/member/sleep";
    }

    @GetMapping("/water")
    public String water(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("water", safeObj(() -> waterIntakeDao.findToday(memberId)));
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            return "member/water";
        } catch (Exception e) {
            model.addAttribute("water", null);
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            return "member/water";
        }
    }

    @PostMapping("/water/add")
    public String addWater(HttpSession session) {
        try { if (checkAuth(session)) waterIntakeDao.addGlass(getMemberId(session)); } catch (Exception e) { /* ignore */ }
        return "redirect:/member/water";
    }

    @PostMapping("/water/reset")
    public String resetWater(HttpSession session) {
        try { if (checkAuth(session)) waterIntakeDao.reset(getMemberId(session)); } catch (Exception e) { /* ignore */ }
        return "redirect:/member/water";
    }

    @GetMapping("/health-declaration")
    public String healthDeclaration(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("declaration", safeObj(() -> healthDao.findByMember(memberId)));
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            return "member/health-declaration";
        } catch (Exception e) {
            model.addAttribute("declaration", null);
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            return "member/health-declaration";
        }
    }

    @PostMapping("/health-declaration/save")
    public String saveHealthDeclaration(@RequestParam(required = false, defaultValue = "false") boolean hasHeartCondition,
                                        @RequestParam(required = false, defaultValue = "false") boolean hasDiabetes,
                                        @RequestParam(required = false, defaultValue = "false") boolean hasAsthma,
                                        @RequestParam(required = false, defaultValue = "false") boolean hasJointProblems,
                                        @RequestParam(required = false) String medications,
                                        @RequestParam(required = false) String allergies,
                                        @RequestParam(required = false) String fitnessGoal,
                                        @RequestParam(required = false, defaultValue = "Moderate") String activityLevel,
                                        HttpSession session) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            HealthDeclaration h = new HealthDeclaration(); h.setMemberId(memberId);
            h.setHasHeartCondition(hasHeartCondition); h.setHasDiabetes(hasDiabetes);
            h.setHasAsthma(hasAsthma); h.setHasJointProblems(hasJointProblems);
            h.setMedications(medications); h.setAllergies(allergies);
            h.setFitnessGoal(fitnessGoal); h.setActivityLevel(activityLevel);
            HealthDeclaration existing = healthDao.findByMember(memberId);
            if (existing != null) healthDao.update(h); else healthDao.save(h);
        } catch (Exception e) { /* ignore */ }
        return "redirect:/member/health-declaration";
    }

    @GetMapping("/progress")
    public String progress(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            List<ProgressLog> logs = safeList(() -> progressDao.findByMember(memberId));
            model.addAttribute("progressLogs", logs);
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            model.addAttribute("latestProgress", logs.isEmpty() ? null : logs.get(0));
            return "member/progress";
        } catch (Exception e) {
            model.addAttribute("progressLogs", Collections.emptyList());
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            model.addAttribute("latestProgress", null);
            return "member/progress";
        }
    }

    @PostMapping("/progress/add")
    public String addProgress(@RequestParam(required = false, defaultValue = "0") double weightKg, @RequestParam(required = false, defaultValue = "0") double heightCm,
                              @RequestParam(required = false, defaultValue = "0") double bodyFatPercent,
                              @RequestParam(required = false, defaultValue = "0") double muscleMassKg,
                              HttpSession session) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            double bmi = heightCm > 0 ? Math.round(weightKg / Math.pow(heightCm / 100, 2) * 10) / 10.0 : 0;
            ProgressLog p = new ProgressLog(); p.setMemberId(memberId); p.setWeightKg(weightKg); p.setHeightCm(heightCm);
            p.setBmi(bmi); p.setBodyFatPercent(bodyFatPercent); p.setMuscleMassKg(muscleMassKg); p.setLogDate(LocalDate.now());
            progressDao.save(p);
            Member m = memberDao.findById(memberId);
            if (m != null) { m.setWeightKg(weightKg); m.setHeightCm(heightCm); m.setBmi(bmi); memberDao.update(m); }
        } catch (Exception e) { /* ignore */ }
        return "redirect:/member/progress";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            return "member/profile";
        } catch (Exception e) {
            model.addAttribute("member", null);
            return "member/profile";
        }
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute Member member, HttpSession session) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            Member existing = memberDao.findById(member.getId());
            if (existing != null) {
                member.setPassword(existing.getPassword());
                double bmi = member.getHeightCm() > 0 ? Math.round(member.getWeightKg() / Math.pow(member.getHeightCm() / 100, 2) * 10) / 10.0 : 0;
                member.setBmi(bmi);
                memberDao.update(member);
            }
        } catch (Exception e) { /* ignore */ }
        return "redirect:/member/profile";
    }

    @GetMapping("/membership")
    public String membership(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            model.addAttribute("payments", safeList(() -> paymentDao.findByMember(memberId)));
            return "member/membership";
        } catch (Exception e) {
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            model.addAttribute("payments", Collections.emptyList());
            return "member/membership";
        }
    }

    @GetMapping("/payments")
    public String payments(HttpSession session, Model model) {
        try {
            if (!checkAuth(session)) return "redirect:/";
            int memberId = getMemberId(session);
            model.addAttribute("payments", safeList(() -> paymentDao.findByMember(memberId)));
            model.addAttribute("member", safeObj(() -> memberDao.findById(memberId)));
            return "member/payments";
        } catch (Exception e) {
            model.addAttribute("payments", Collections.emptyList());
            model.addAttribute("member", safeObj(() -> memberDao.findById(getMemberId(session))));
            return "member/payments";
        }
    }

    // Safe helpers - catch any DAO exception and return default values
    @FunctionalInterface interface Supplier<T> { T get() throws Exception; }
    private <T> T safeObj(Supplier<T> supplier) { try { return supplier.get(); } catch (Exception e) { return null; } }
    private <T> List<T> safeList(Supplier<List<T>> supplier) { try { List<T> r = supplier.get(); return r != null ? r : Collections.emptyList(); } catch (Exception e) { return Collections.emptyList(); } }
    private int safeInt(Supplier<Integer> supplier) { try { Integer r = supplier.get(); return r != null ? r : 0; } catch (Exception e) { return 0; } }
}
