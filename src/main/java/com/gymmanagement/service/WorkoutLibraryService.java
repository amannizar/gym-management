package com.gymmanagement.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class WorkoutLibraryService {

    // Flat list of ALL exercises for the SELECT dropdown
    public List<Map<String, String>> getAllExercises() {
        List<Map<String, String>> all = new ArrayList<>();
        for (Map.Entry<String, List<Map<String, String>>> entry : getExercisesByMuscleGroup().entrySet()) {
            for (Map<String, String> ex : entry.getValue()) {
                all.add(ex);
            }
        }
        return all;
    }

    public Map<String, List<Map<String, String>>> getExercisesByMuscleGroup() {
        Map<String, List<Map<String, String>>> library = new LinkedHashMap<>();

        List<Map<String, String>> chest = new ArrayList<>();
        chest.add(exercise("Barbell Bench Press", "Chest", "3-4", "8-12", "7", "Classic compound chest exercise"));
        chest.add(exercise("Incline Dumbbell Press", "Chest", "3-4", "10-12", "6", "Upper chest focus"));
        chest.add(exercise("Cable Flyes", "Chest", "3", "12-15", "5", "Isolation chest fly"));
        chest.add(exercise("Push-Ups", "Chest", "3-4", "15-20", "5", "Bodyweight chest exercise"));
        chest.add(exercise("Dips (Chest)", "Chest", "3-4", "10-15", "6", "Bodyweight dips leaning forward"));
        chest.add(exercise("Pec Deck Machine", "Chest", "3", "12-15", "5", "Machine isolation"));
        chest.add(exercise("Dumbbell Pullover", "Chest", "3", "10-12", "5", "Chest and serratus stretch"));
        library.put("Chest", chest);

        List<Map<String, String>> back = new ArrayList<>();
        back.add(exercise("Deadlift", "Back", "3-4", "5-8", "8", "King of back exercises"));
        back.add(exercise("Barbell Bent-Over Row", "Back", "3-4", "8-12", "7", "Compound back thickness"));
        back.add(exercise("Pull-Ups", "Back", "3-4", "8-12", "7", "Bodyweight back builder"));
        back.add(exercise("Lat Pulldown", "Back", "3-4", "10-12", "6", "Lat width exercise"));
        back.add(exercise("Seated Cable Row", "Back", "3-4", "10-12", "6", "Mid-back thickness"));
        back.add(exercise("T-Bar Row", "Back", "3-4", "8-12", "7", "Heavy back builder"));
        back.add(exercise("Single Arm Dumbbell Row", "Back", "3", "10-12", "6", "Unilateral back work"));
        back.add(exercise("Face Pulls", "Back", "3", "15-20", "4", "Rear delt and upper back"));
        library.put("Back", back);

        List<Map<String, String>> legs = new ArrayList<>();
        legs.add(exercise("Barbell Squat", "Legs", "3-4", "6-10", "8", "King of leg exercises"));
        legs.add(exercise("Romanian Deadlift", "Legs", "3-4", "8-12", "7", "Hamstring focused"));
        legs.add(exercise("Leg Press", "Legs", "3-4", "10-15", "6", "Quad builder"));
        legs.add(exercise("Walking Lunges", "Legs", "3", "12-15 each", "6", "Functional leg work"));
        legs.add(exercise("Leg Curl", "Legs", "3-4", "12-15", "5", "Hamstring isolation"));
        legs.add(exercise("Leg Extension", "Legs", "3-4", "12-15", "5", "Quad isolation"));
        legs.add(exercise("Calf Raises", "Legs", "4", "15-20", "5", "Calf builder"));
        legs.add(exercise("Bulgarian Split Squat", "Legs", "3", "10-12 each", "6", "Unilateral leg strength"));
        library.put("Legs", legs);

        List<Map<String, String>> shoulders = new ArrayList<>();
        shoulders.add(exercise("Overhead Press", "Shoulders", "3-4", "8-12", "6", "Compound shoulder builder"));
        shoulders.add(exercise("Dumbbell Lateral Raise", "Shoulders", "3-4", "12-15", "4", "Side delt isolation"));
        shoulders.add(exercise("Front Raise", "Shoulders", "3", "12-15", "4", "Front delt focus"));
        shoulders.add(exercise("Reverse Pec Deck", "Shoulders", "3", "12-15", "5", "Rear delt focus"));
        shoulders.add(exercise("Arnold Press", "Shoulders", "3-4", "10-12", "5", "All delt heads"));
        shoulders.add(exercise("Upright Row", "Shoulders", "3", "10-12", "5", "Trap and side delt"));
        shoulders.add(exercise("Shrugs", "Shoulders", "3-4", "12-15", "5", "Trapezius builder"));
        library.put("Shoulders", shoulders);

        List<Map<String, String>> arms = new ArrayList<>();
        arms.add(exercise("Barbell Curl", "Arms", "3-4", "8-12", "4", "Classic bicep builder"));
        arms.add(exercise("Hammer Curl", "Arms", "3", "10-12", "4", "Brachialis and forearm"));
        arms.add(exercise("Preacher Curl", "Arms", "3", "10-12", "4", "Bicep isolation"));
        arms.add(exercise("Tricep Pushdown", "Arms", "3-4", "10-12", "4", "Tricep isolation"));
        arms.add(exercise("Skull Crushers", "Arms", "3-4", "8-12", "5", "Tricep compound"));
        arms.add(exercise("Overhead Tricep Extension", "Arms", "3", "10-12", "4", "Long head tricep"));
        arms.add(exercise("Concentration Curl", "Arms", "3", "12-15", "3", "Peak bicep contraction"));
        library.put("Arms", arms);

        List<Map<String, String>> core = new ArrayList<>();
        core.add(exercise("Plank", "Core", "3", "30-60 sec", "3", "Core stability"));
        core.add(exercise("Crunches", "Core", "3-4", "15-20", "4", "Ab isolation"));
        core.add(exercise("Hanging Leg Raise", "Core", "3-4", "10-15", "5", "Lower ab focus"));
        core.add(exercise("Russian Twist", "Core", "3", "20-30", "4", "Oblique work"));
        core.add(exercise("Cable Woodchop", "Core", "3", "12-15 each", "4", "Rotational core"));
        core.add(exercise("Ab Rollout", "Core", "3", "10-15", "5", "Core extension"));
        core.add(exercise("Mountain Climbers", "Core", "3", "20-30", "6", "Core cardio"));
        library.put("Core", core);

        List<Map<String, String>> cardio = new ArrayList<>();
        cardio.add(exercise("Treadmill Running", "Cardio", "1", "20-40 min", "10", "Steady state cardio"));
        cardio.add(exercise("Jump Rope", "Cardio", "3-5", "1-3 min", "12", "HIIT cardio"));
        cardio.add(exercise("Burpees", "Cardio", "3-4", "10-15", "10", "Full body cardio"));
        cardio.add(exercise("Cycling", "Cardio", "1", "30-45 min", "8", "Low impact cardio"));
        cardio.add(exercise("Rowing Machine", "Cardio", "1", "15-25 min", "9", "Full body cardio"));
        cardio.add(exercise("Stair Climber", "Cardio", "1", "15-20 min", "9", "Lower body cardio"));
        cardio.add(exercise("Jumping Jacks", "Cardio", "3-4", "30-50", "8", "Warm-up cardio"));
        library.put("Cardio", cardio);

        return library;
    }

    public List<Map<String, String>> getExercisesByGroup(String muscleGroup) {
        return getExercisesByMuscleGroup().getOrDefault(muscleGroup, Collections.emptyList());
    }

    public Set<String> getMuscleGroups() {
        return getExercisesByMuscleGroup().keySet();
    }

    private Map<String, String> exercise(String name, String muscle, String sets, String reps, String calPerMin, String tip) {
        Map<String, String> e = new LinkedHashMap<>();
        e.put("name", name);
        e.put("muscleGroup", muscle);
        e.put("sets", sets);
        e.put("reps", reps);
        e.put("caloriesPerMin", calPerMin);
        e.put("tip", tip);
        return e;
    }
}
