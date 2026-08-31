package com.gymmanagement.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FoodLibraryService {

    public Map<String, List<Map<String, String>>> getFoodByMealType() {
        Map<String, List<Map<String, String>>> library = new LinkedHashMap<>();

        // ===================== BREAKFAST (20 items) =====================
        List<Map<String, String>> breakfast = new ArrayList<>();
        breakfast.add(food("Oatmeal with Banana", "300", "10", "54", "8", "Veg", "High fiber, sustained energy"));
        breakfast.add(food("Boiled Eggs (3)", "234", "21", "2", "15", "Egg", "High protein, low carb"));
        breakfast.add(food("Whole Wheat Toast + PB", "350", "12", "35", "18", "Veg", "Good fats and carbs"));
        breakfast.add(food("Greek Yogurt + Berries", "180", "15", "18", "5", "Veg", "Probiotics and protein"));
        breakfast.add(food("Chicken Breast Wrap", "400", "35", "30", "12", "Non-Veg", "Lean protein breakfast"));
        breakfast.add(food("Paneer Paratha", "380", "15", "40", "18", "Veg", "Indian protein breakfast"));
        breakfast.add(food("Masala Omelette", "250", "18", "4", "18", "Egg", "Spicy protein-rich"));
        breakfast.add(food("Aloo Poha", "250", "5", "42", "7", "Veg", "Light Indian breakfast"));
        breakfast.add(food("Sprouts Salad", "180", "12", "28", "3", "Veg", "High fiber, low fat"));
        breakfast.add(food("Bacon & Egg Sandwich", "450", "25", "35", "22", "Non-Veg", "Classic protein breakfast"));
        breakfast.add(food("Idli + Sambar", "200", "6", "38", "3", "Veg", "Light South Indian"));
        breakfast.add(food("Upma", "220", "5", "35", "6", "Veg", "Semolina breakfast"));
        breakfast.add(food("Ragi Dosa + Chutney", "250", "8", "36", "7", "Veg", "Calcium-rich"));
        breakfast.add(food("Egg Bhurji + Toast", "320", "20", "18", "18", "Egg", "Quick protein meal"));
        breakfast.add(food("Moong Dal Chilla", "200", "12", "22", "6", "Veg", "Protein-rich pancake"));
        breakfast.add(food("Chicken Sausage + Eggs", "380", "28", "8", "26", "Non-Veg", "High protein combo"));
        breakfast.add(food("Overnight Chia Pudding", "220", "8", "24", "10", "Veg", "Omega-3 rich"));
        breakfast.add(food("Banana Smoothie + Whey", "300", "28", "40", "4", "Veg", "Post-workout shake"));
        breakfast.add(food("Avocado Toast", "280", "5", "24", "18", "Veg", "Healthy fats"));
        breakfast.add(food("Tofu Scramble", "200", "16", "6", "12", "Veg", "Vegan protein"));
        library.put("Breakfast", breakfast);

        // ===================== LUNCH (20 items) =====================
        List<Map<String, String>> lunch = new ArrayList<>();
        lunch.add(food("Grilled Chicken + Rice", "500", "45", "50", "10", "Non-Veg", "Classic muscle meal"));
        lunch.add(food("Dal Rice (Dal Chawal)", "400", "12", "65", "8", "Veg", "Indian staple, balanced"));
        lunch.add(food("Brown Rice + Broccoli + Tofu", "380", "20", "45", "12", "Veg", "Clean eating meal"));
        lunch.add(food("Fish Curry + Rice", "480", "35", "50", "12", "Non-Veg", "Omega-3 rich"));
        lunch.add(food("Chicken Biryani", "550", "35", "55", "18", "Non-Veg", "High calorie muscle meal"));
        lunch.add(food("Egg Curry + Roti", "420", "22", "40", "18", "Egg", "Protein-rich Indian meal"));
        lunch.add(food("Rajma Chawal", "400", "14", "62", "6", "Veg", "High protein vegetarian"));
        lunch.add(food("Grilled Chicken Salad", "320", "35", "12", "14", "Non-Veg", "Low carb, high protein"));
        lunch.add(food("Paneer Butter Masala + Naan", "550", "20", "45", "30", "Veg", "High calorie Indian"));
        lunch.add(food("Egg Bhurji + Roti", "380", "20", "35", "18", "Egg", "Quick protein meal"));
        lunch.add(food("Chicken Shawarma Plate", "520", "38", "42", "18", "Non-Veg", "Middle Eastern protein"));
        lunch.add(food("Palak Paneer + Rice", "420", "18", "48", "16", "Veg", "Iron-rich vegetarian"));
        lunch.add(food("Soya Chunk Curry + Roti", "380", "24", "45", "8", "Veg", "High protein vegan"));
        lunch.add(food("Mutton Korma + Rice", "580", "38", "48", "25", "Non-Veg", "Rich protein meal"));
        lunch.add(food("Chole Bhature", "500", "12", "60", "22", "Veg", "High calorie Indian"));
        lunch.add(food("Tandoori Chicken + Naan", "450", "42", "30", "14", "Non-Veg", "Low fat protein"));
        lunch.add(food("Pav Bhaji", "400", "8", "55", "16", "Veg", "Mumbai street food"));
        lunch.add(food("Fish Fry + Rice", "480", "38", "45", "14", "Non-Veg", "Crispy protein meal"));
        lunch.add(food("Egg Fried Rice", "400", "16", "50", "14", "Egg", "Quick lunch option"));
        lunch.add(food("Vegetable Pulao + Raita", "380", "10", "58", "10", "Veg", "Light balanced meal"));
        library.put("Lunch", lunch);

        // ===================== DINNER (20 items) =====================
        List<Map<String, String>> dinner = new ArrayList<>();
        dinner.add(food("Grilled Salmon + Veggies", "420", "40", "15", "20", "Non-Veg", "Omega-3, lean protein"));
        dinner.add(food("Chicken Stir Fry + Brown Rice", "450", "38", "45", "12", "Non-Veg", "Balanced dinner"));
        dinner.add(food("Paneer Tikka + Salad", "350", "18", "12", "22", "Veg", "Light protein dinner"));
        dinner.add(food("Egg White Omelette + Veggies", "200", "22", "8", "6", "Egg", "Low calorie protein"));
        dinner.add(food("Dal + Sabzi + Roti", "380", "15", "50", "10", "Veg", "Light Indian dinner"));
        dinner.add(food("Tandoori Chicken + Salad", "380", "40", "8", "16", "Non-Veg", "Low fat protein"));
        dinner.add(food("Mutton Curry + Rice", "550", "35", "45", "25", "Non-Veg", "Heavy protein meal"));
        dinner.add(food("Rajma + Rice", "400", "14", "62", "6", "Veg", "Light veg dinner"));
        dinner.add(food("Boiled Eggs + Sweet Potato", "280", "18", "30", "10", "Egg", "Slow carbs + protein"));
        dinner.add(food("Grilled Fish + Quinoa", "400", "38", "30", "14", "Non-Veg", "Lean clean meal"));
        dinner.add(food("Chicken Tikka Masala", "420", "38", "12", "22", "Non-Veg", "Rich protein curry"));
        dinner.add(food("Lauki (Bottle Gourd) Sabzi + Roti", "250", "6", "38", "6", "Veg", "Low calorie dinner"));
        dinner.add(food("Prawn Masala + Rice", "450", "32", "40", "16", "Non-Veg", "Seafood protein"));
        dinner.add(food("Paneer Bhurji + Roti", "380", "20", "30", "20", "Veg", "Quick protein dinner"));
        dinner.add(food("Chicken Kebab + Salad", "350", "38", "6", "18", "Non-Veg", "Grilled protein"));
        dinner.add(food("Egg Drop Soup + Toast", "220", "14", "18", "8", "Egg", "Light dinner option"));
        dinner.add(food("Mushroom curry + Rice", "320", "8", "50", "8", "Veg", "Low calorie veg"));
        dinner.add(food("Seekh Kebab + Naan", "480", "35", "38", "20", "Non-Veg", "Mughlai protein"));
        dinner.add(food("Mixed Veg Curry + Roti", "300", "8", "42", "8", "Veg", "Light balanced dinner"));
        dinner.add(food("Butter Chicken + Rice", "580", "35", "50", "25", "Non-Veg", "Rich indulgent dinner"));
        library.put("Dinner", dinner);

        // ===================== SNACKS (20 items) =====================
        List<Map<String, String>> snacks = new ArrayList<>();
        snacks.add(food("Protein Shake (Whey)", "120", "25", "3", "2", "Veg", "Post-workout essential"));
        snacks.add(food("Mixed Nuts (30g)", "175", "6", "6", "15", "Veg", "Healthy fats"));
        snacks.add(food("Banana + Peanut Butter", "200", "5", "28", "9", "Veg", "Quick energy boost"));
        snacks.add(food("Greek Yogurt", "100", "10", "6", "4", "Veg", "Protein snack"));
        snacks.add(food("Chicken Breast Strips", "150", "25", "2", "4", "Non-Veg", "Pure protein snack"));
        snacks.add(food("Boiled Eggs (2)", "156", "14", "1", "10", "Egg", "Quick protein"));
        snacks.add(food("Fruit Salad", "120", "2", "28", "1", "Veg", "Vitamins and fiber"));
        snacks.add(food("Chana Chaat", "180", "8", "25", "5", "Veg", "High fiber Indian snack"));
        snacks.add(food("Popcorn (Air-popped)", "93", "3", "18", "1", "Veg", "Low calorie snack"));
        snacks.add(food("Tuna Salad", "150", "25", "3", "3", "Non-Veg", "Lean protein snack"));
        snacks.add(food("Roasted Makhana", "100", "3", "12", "3", "Veg", "Low calorie Indian"));
        snacks.add(food("Peanut Butter Toast", "200", "8", "20", "10", "Veg", "Quick energy"));
        snacks.add(food("Hummus + Carrot Sticks", "150", "5", "15", "8", "Veg", "Healthy dip snack"));
        snacks.add(food("Paneer Tikka Bites", "180", "12", "4", "13", "Veg", "Protein-rich snack"));
        snacks.add(food("Trail Mix (40g)", "200", "6", "16", "14", "Veg", "Energy-dense mix"));
        snacks.add(food("Protein Bar", "220", "20", "22", "8", "Veg", "Convenient protein"));
        snacks.add(food("Corn + Butter", "150", "4", "28", "4", "Veg", "Fiber-rich snack"));
        snacks.add(food("Chicken Momos (6 pcs)", "250", "18", "28", "8", "Non-Veg", "Steamed protein snack"));
        snacks.add(food("Sprout Sandwich", "180", "8", "24", "4", "Veg", "Healthy sandwich"));
        snacks.add(food("Milk + Dates (2)", "180", "6", "30", "4", "Veg", "Natural energy boost"));
        library.put("Snacks", snacks);

        return library;
    }

    public List<Map<String, String>> getFoodsByMealAndDiet(String mealType, String dietType) {
        List<Map<String, String>> allFoods = getFoodByMealType().getOrDefault(mealType, new ArrayList<>());
        if (dietType == null || dietType.isEmpty() || dietType.equalsIgnoreCase("All")) {
            return allFoods;
        }
        List<Map<String, String>> filtered = new ArrayList<>();
        for (Map<String, String> food : allFoods) {
            if (food.get("diet").equalsIgnoreCase(dietType)) {
                filtered.add(food);
            }
        }
        return filtered;
    }

    public List<Map<String, String>> getFoodsByMealType(String mealType) {
        return getFoodByMealType().getOrDefault(mealType, Collections.emptyList());
    }

    public Set<String> getMealTypes() {
        return getFoodByMealType().keySet();
    }

    private Map<String, String> food(String name, String cal, String protein, String carbs, String fat,
                                     String diet, String tip) {
        Map<String, String> f = new LinkedHashMap<>();
        f.put("name", name);
        f.put("calories", cal);
        f.put("protein", protein);
        f.put("carbs", carbs);
        f.put("fat", fat);
        f.put("diet", diet);
        f.put("tip", tip);
        return f;
    }
}
