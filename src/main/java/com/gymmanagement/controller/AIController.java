package com.gymmanagement.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> body, HttpSession session) {
        try {
            if (session.getAttribute("memberId") == null) {
                return Map.of("reply", "\u26a0\ufe0f Session expired. Please log in again.");
            }
            String message = body.get("message");
            if (message == null || message.isBlank()) {
                return Map.of("reply", "Please type a message and I'll help you!");
            }
            String reply = getBuiltInResponse(message.toLowerCase(), message);
            return Map.of("reply", reply);
        } catch (Exception e) {
            return Map.of("reply", "Something went wrong: " + e.getMessage() + ". Try again.");
        }
    }

    private String getBuiltInResponse(String lower, String original) {
        if (lower.contains("workout") || lower.contains("exercise")) {
            if (lower.contains("chest") || lower.contains("push"))
                return "**CHEST WORKOUT**\n\n1. **Barbell Bench Press** - 4x8\n2. **Incline DB Press** - 3x10\n3. **Cable Flyes** - 3x12\n4. **Push-ups** - 3x failure\n5. **Chest Dips** - 3x12\n\n**Rest:** 60-90s | **Duration:** ~50 min | **Burn:** 400-500 cal\n\nFocus on **mind-muscle connection**. **EXECUTE.**";
            if (lower.contains("back") || lower.contains("pull"))
                return "**BACK WORKOUT**\n\n1. **Deadlifts** - 4x6\n2. **Pull-ups** - 4x8\n3. **Barbell Rows** - 3x10\n4. **Lat Pulldowns** - 3x12\n5. **Face Pulls** - 3x15\n\n**Rest:** 90s | **Duration:** ~55 min | **Burn:** 450-550 cal\n\nSqueeze your **lats** at the top. **INITIATE.**";
            if (lower.contains("leg"))
                return "**LEG DAY**\n\n1. **Barbell Squats** - 4x8\n2. **Romanian Deadlifts** - 3x10\n3. **Leg Press** - 3x12\n4. **Walking Lunges** - 3x12 each\n5. **Leg Curls** - 3x12\n6. **Calf Raises** - 4x15\n\n**Rest:** 90-120s | **Duration:** ~60 min | **Burn:** 500-650 cal\n\nSquat **deep**, drive through **heels**. **EXECUTE.**";
            if (lower.contains("arm") || lower.contains("bicep"))
                return "**ARM WORKOUT**\n\n1. **Barbell Curls** - 4x10\n2. **Tricep Dips** - 4x12\n3. **Hammer Curls** - 3x12\n4. **Skull Crushers** - 3x10\n5. **Cable Curls** - 3x15\n6. **Tricep Pushdowns** - 3x15\n\n**Rest:** 45-60s | **Duration:** ~40 min | **Burn:** 300-350 cal\n\nKeep **elbows locked** on curls. **EXECUTE.**";
            if (lower.contains("shoulder"))
                return "**SHOULDER WORKOUT**\n\n1. **Overhead Press** - 4x8\n2. **Lateral Raises** - 4x12\n3. **Front Raises** - 3x12\n4. **Rear Delt Flyes** - 3x15\n5. **Arnold Press** - 3x10\n6. **Shrugs** - 3x15\n\n**Rest:** 60s | **Duration:** ~45 min | **Burn:** 350-400 cal\n\nNo momentum. Build those **cannonball delts**. **INITIATE.**";
            if (lower.contains("abs") || lower.contains("core"))
                return "**CORE / ABS**\n\n**Circuit - 3 Rounds:**\n1. **Plank Hold** - 60 sec\n2. **Hanging Leg Raises** - 15 reps\n3. **Cable Crunches** - 20 reps\n4. **Russian Twists** - 20 each side\n5. **Ab Wheel** - 12 reps\n6. **Dead Bugs** - 15 each side\n\n**Rest:** 30s between exercises | **Duration:** ~30 min\n\n**Abs are made in the kitchen.** **EXECUTE.**";
            if (lower.contains("cardio") || lower.contains("fat") || lower.contains("burn"))
                return "**FAT BURNING CARDIO**\n\n**Option A - HIIT (25 min):**\n30 sec sprint / 30 sec rest x 10 rounds\n\n**Option B - Steady State (40 min):**\nRun/cycle at **65-75% max HR**\n\n**Option C - Jump Rope (20 min):**\n1 min on / 30 sec rest x 10 rounds\n\n**Burn:** 300-500 cal\n\nBest done **fasted** in the morning. **INITIATE.**";
            return "**FULL BODY WORKOUT**\n\n1. **Barbell Squats** - 4x8\n2. **Bench Press** - 4x8\n3. **Deadlifts** - 3x6\n4. **Pull-ups** - 3x10\n5. **Overhead Press** - 3x10\n6. **Barbell Rows** - 3x10\n\n**Finisher:** 3x20 Push-ups\n\n**Rest:** 90s | **Duration:** ~60 min | **Burn:** 500-600 cal\n\nFocus on **progressive overload**. **EXECUTE.**";
        }

        if (lower.contains("diet") || lower.contains("eat") || lower.contains("food") || lower.contains("meal")) {
            if (lower.contains("protein") || lower.contains("muscle") || lower.contains("gain"))
                return "**HIGH PROTEIN DIET**\n\n**Target:** 1.6-2g protein per kg\n\n**Meal 1 (Breakfast):** 4 egg whites + oats + banana = **30g protein**\n**Meal 2 (Snack):** Greek yogurt + nuts + whey = **35g protein**\n**Meal 3 (Lunch):** 200g chicken + rice + veg = **45g protein**\n**Meal 4 (Post-Workout):** Whey + banana + PB = **30g protein**\n**Meal 5 (Dinner):** Fish/paneer + roti = **35g protein**\n\n**Total: ~175g protein | ~2,200 cal**\n\n**Hydrate:** 3-4L water daily. **EXECUTE.**";
            if (lower.contains("veg") || lower.contains("vegetarian"))
                return "**VEGETARIAN MUSCLE DIET**\n\n**Meal 1:** Oats + milk + almonds = 25g protein\n**Meal 2:** Paneer tikka + sprouts = 28g protein\n**Meal 3:** Rajma + rice + curd = 20g protein\n**Meal 4:** Whey shake + PB toast = 30g protein\n**Meal 5:** Soya chunks curry + roti = 25g protein\n**Meal 6:** Greek yogurt + walnuts = 15g protein\n\n**Total: ~143g protein | ~2,000 cal**\n\nCombine **dal-rice, soya, paneer, whey** for complete amino acids. **INITIATE.**";
            if (lower.contains("cut") || lower.contains("lean") || lower.contains("shred") || lower.contains("lose"))
                return "**CUTTING DIET**\n\n**Calories:** 300-500 below maintenance\n**Protein:** 2g per kg\n**Carbs:** Cycle high/low days\n\n**Sample Day (~1,600 cal):**\nBreakfast: Egg white omelette (200 cal)\nLunch: Grilled chicken + salad (350 cal)\nSnack: Whey + apple (200 cal)\nDinner: Fish + broccoli (300 cal)\n\n**Rules:** No sugar, no processed food, 4L water, cardio 3x/week.\n\n**Consistency** is key. **EXECUTE.**";
            return "**BALANCED DIET**\n\n**Macros:** Protein 30% | Carbs 45% | Fats 25%\n\n**Timing:**\n- Protein within **30 min** post-workout\n- Carbs **2-3 hrs** before training\n- No heavy food **2 hrs** before sleep\n\n**Eat:** Chicken, fish, eggs, oats, rice, sweet potato, fruits, veg, nuts\n**Avoid:** Sugar, fried food, soda, processed snacks, alcohol\n\n**Water:** 3-4L daily. **INITIATE.**";
        }

        if (lower.contains("form") || lower.contains("technique") || lower.contains("correct")) {
            if (lower.contains("bench") || lower.contains("press"))
                return "**BENCH PRESS FORM**\n\n**Setup:**\n- Eyes under bar, grip **1.5x shoulder width**\n- Retract **scapula** (pinch shoulder blades)\n- Arch lower back, plant **feet firmly**\n\n**Movement:**\n- Lower to **mid-chest** (nipple line)\n- Elbows at **45 degrees** (NOT 90)\n- Touch chest, **explode up**\n\n**Mistakes:**\n- Bouncing off chest\n- Flaring elbows to 90\n- Lifting hips off bench\n\n**Inhale down, exhale up.** **EXECUTE.**";
            if (lower.contains("squat"))
                return "**SQUAT FORM**\n\n**Setup:**\n- Bar on **upper traps** or **rear delts**\n- Feet **shoulder-width**, toes **15-30 deg** out\n\n**Movement:**\n- Brace core, break at hips AND knees\n- Go **ATG** (ass to grass) or parallel\n- Drive through **whole foot**, keep **chest up**\n- Squeeze **glutes** at top\n\n**Mistakes:**\n- Knees caving inward\n- Rising hips first\n- Not going deep enough\n\n**Depth is king.** **INITIATE.**";
            if (lower.contains("deadlift"))
                return "**DEADLIFT FORM**\n\n**Setup:**\n- Feet **hip-width**, bar over **mid-foot**\n- Grip just outside knees, **brace core**\n\n**Movement:**\n- Push floor AWAY (don't pull)\n- Bar stays **close to body**\n- **Lock hips and knees** at top\n- Lower with control (hip hinge)\n\n**Mistakes:**\n- Rounding lower back\n- Bar drifting forward\n- Jerking the weight\n\n**Your back is NOT a crane.** **EXECUTE.**";
            return "**GENERAL FORM TIPS**\n\n- **Brace core** before every heavy rep\n- **Control the eccentric** (lowering phase)\n- **Full ROM** > heavy weight\n- **No momentum** - strict form only\n- **Progressive overload** - increase weight gradually\n\n**Breathing:**\n- Inhale during eccentric\n- Exhale during concentric\n- Valsalva for heavy compounds\n\nIf you can't do it with good form, the weight is too heavy. **INITIATE.**";
        }

        if (lower.contains("sleep") || lower.contains("rest") || lower.contains("recovery"))
            return "**SLEEP OPTIMIZATION**\n\n**Target:** 7-9 hours per night\n\n**Pre-Sleep:**\n- Stop screens **1 hour** before bed\n- Room temp: **18-20C** (cool & dark)\n- Take **magnesium + zinc**\n\n**Sleep Hygiene:**\n- Same bedtime **every day**\n- No caffeine after **2 PM**\n- No heavy meals **2 hrs** before sleep\n- **Blackout curtains**\n\n**Why:**\n- **Growth hormone** peaks during deep sleep\n- Muscles **repair** during REM sleep\n- Poor sleep = **lower testosterone**\n\nSleep is when you **grow**. **EXECUTE.**";

        if (lower.contains("water") || lower.contains("hydrate") || lower.contains("drink"))
            return "**HYDRATION PROTOCOL**\n\n**Target:** 3-4 liters daily\n\n**Schedule:**\n- **Morning:** 500ml upon waking\n- **Pre-workout:** 500ml 30 min before\n- **During workout:** Sip every 15 min\n- **Post-workout:** 500ml+ with electrolytes\n- **Throughout day:** Keep bottle visible\n\n**Dehydration signs:**\n- Dark urine, headaches, fatigue, cramps\n\n**Pro Tip:** Add **lemon + salt** for natural electrolytes. Muscles are **75% water**. **INITIATE.**";

        if (lower.contains("supplement") || lower.contains("whey") || lower.contains("creatine"))
            return "**SUPPLEMENT GUIDE**\n\n**Essential:**\n- **Whey Protein** - 1-2 scoops/day\n- **Creatine** - 5g daily\n- **Multivitamin** - daily\n\n**Recommended:**\n- **Omega-3 Fish Oil** - 2-3g daily\n- **Vitamin D3** - 2000-5000 IU daily\n- **Magnesium** - 400mg before bed\n\n**Optional:**\n- **BCAAs** - only if training fasted\n- **Pre-workout** - caffeine + beta-alanine\n\nSupplements are **10%** of results. Diet + training = **90%**. **EXECUTE.**";

        if (lower.contains("motivat") || lower.contains("inspire") || lower.contains("tired") || lower.contains("lazy") || lower.contains("give up"))
            return "**MOTIVATIONAL PROTOCOL ACTIVATED**\n\nEvery rep you skip, someone else is doing.\nEvery meal you mess up, someone else is eating clean.\nEvery day you rest, someone else is **grinding**.\n\n**Remember:**\n- Body achieves what **mind believes**\n- You didn't come this far to **only come this far**\n- **Temporary pain** = **permanent results**\n\nGet up. Show up. **Execute.** **EXECUTE.**";

        if (lower.contains("bmi") || lower.contains("body fat") || lower.contains("weight loss"))
            return "**BODY METRICS**\n\n**BMI:** Underweight < 18.5 | Normal 18.5-24.9 | Overweight 25-29.9 | Obese 30+\n\n**For Fat Loss:**\n- **Calorie deficit:** 300-500 below maintenance\n- **Protein:** 2g per kg\n- **Strength training:** 4x/week\n- **Cardio:** 2-3x HIIT\n- **Sleep:** 7-9 hours\n\n**Rate:** 0.5-1 kg/week is sustainable. Never crash diet. **INITIATE.**";

        if (lower.contains("warm") || lower.contains("stretch"))
            return "**WARM-UP PROTOCOL**\n\n**5-Min Dynamic Warm-up:**\n1. Arm Circles - 20 each direction\n2. Leg Swings - 15 each leg\n3. Hip Circles - 10 each direction\n4. Bodyweight Squats - 15 reps\n5. Push-ups - 10 reps\n6. Lunges - 10 each leg\n7. Jumping Jacks - 30 sec\n\n**Why:** Increases blood flow, raises body temp, prepares joints, reduces injury risk by 50%.\n\n**Cold muscles = weak muscles.** **EXECUTE.**";

        if (lower.contains("hello") || lower.contains("hi") || lower.contains("hey") || lower.contains("how are you"))
            return "**Greetings, Athlete.** I am **Mars AI**, your fitness architect.\n\nI can help with:\n- **Workout plans** (chest, back, legs, arms, cardio)\n- **Diet & nutrition** (protein, cutting, bulking, veg)\n- **Exercise form** (bench, squat, deadlift)\n- **Sleep optimization**\n- **Hydration protocols**\n- **Supplements**\n- **Motivation**\n\nWhat do you need? **ASK.**";

        if (lower.contains("help") || lower.contains("what can you"))
            return "**MARS AI CAPABILITIES**\n\nAsk me about:\n\n**Workouts:** \"Give me a chest workout\" or \"Leg day plan\"\n**Diet:** \"High protein diet\" or \"What to eat after workout\"\n**Form:** \"Correct my bench press\" or \"Squat form tips\"\n**Sleep:** \"How to improve sleep quality\"\n**Hydration:** \"How much water should I drink\"\n**Supplements:** \"Best supplements for muscle\"\n**Motivation:** \"Motivate me\"\n\nJust **type your question**. **INITIATE.**";

        return "**Mars AI Processing...**\n\nI detected your query about: **\"" + original + "\"**\n\nAsk me about:\n- **Workouts** - \"Give me a chest workout\"\n- **Diet** - \"High protein diet plan\"\n- **Form** - \"Correct my bench press form\"\n- **Sleep** - \"How to improve sleep quality\"\n- **Hydration** - \"How much water should I drink\"\n- **Supplements** - \"Best supplements for muscle\"\n- **Motivation** - \"Motivate me\"\n\n**INITIATE.**";
    }
}
