package com.gymmanagement.controller;

import com.gymmanagement.service.WorkoutLibraryService;
import com.gymmanagement.service.FoodLibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    @Autowired private WorkoutLibraryService workoutLibrary;
    @Autowired private FoodLibraryService foodLibrary;

    // === WORKOUT LIBRARY ===

    @GetMapping("/muscle-groups")
    public Set<String> getMuscleGroups() {
        return workoutLibrary.getMuscleGroups();
    }

    @GetMapping("/exercises")
    public List<Map<String, String>> getAllExercises() {
        return workoutLibrary.getAllExercises();
    }

    @GetMapping("/exercises/{muscleGroup}")
    public List<Map<String, String>> getExercises(@PathVariable String muscleGroup) {
        return workoutLibrary.getExercisesByGroup(muscleGroup);
    }

    // === FOOD LIBRARY ===

    @GetMapping("/meal-types")
    public Set<String> getMealTypes() {
        return foodLibrary.getMealTypes();
    }

    @GetMapping("/foods/{mealType}")
    public List<Map<String, String>> getFoods(@PathVariable String mealType,
                                               @RequestParam(required = false) String diet) {
        return foodLibrary.getFoodsByMealAndDiet(mealType, diet);
    }

    // === FOOD ORDERING (Swiggy / Zomato) ===

    @GetMapping("/order-links")
    public Map<String, String> getOrderLinks(@RequestParam String foodName,
                                              @RequestParam(defaultValue = "") String city) {
        Map<String, String> links = new LinkedHashMap<>();
        String query = foodName.replace(" ", "%20");
        String location = city.isEmpty() ? "" : city.replace(" ", "%20");

        // Swiggy search link
        String swiggyUrl = "https://www.swiggy.com/search?query=" + query;
        if (!location.isEmpty()) {
            swiggyUrl += "&geo=true";
        }
        links.put("swiggy", swiggyUrl);
        links.put("swiggyLabel", "Order on Swiggy");

        // Zomato search link
        String zomatoUrl = "https://www.zomato.com/search?query=" + query;
        if (!location.isEmpty()) {
            zomatoUrl = "https://www.zomato.com/" + location.toLowerCase().replace(" ", "-") + "/restaurants?q=" + query;
        }
        links.put("zomato", zomatoUrl);
        links.put("zomatoLabel", "Order on Zomato");

        return links;
    }
}
