package com.gymmanagement.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiService {
    @Autowired(required = false) private RestTemplate restTemplate;
    @Value("${gemini.api.key:YOUR_GEMINI_API_KEY_HERE}") private String apiKey;
    private final ObjectMapper mapper = new ObjectMapper();

    public String chat(String userMessage) {
        String lower = userMessage.toLowerCase();

        // If API key is configured, try Gemini first
        if (apiKey != null && !apiKey.isEmpty() && !apiKey.equals("YOUR_GEMINI_API_KEY_HERE") && restTemplate != null) {
            try {
                String result = chatWithGemini(userMessage);
                if (result != null && !result.startsWith("⚠️")) return result;
            } catch (Exception e) {
                // Fall through to built-in AI
            }
        }

        // Built-in AI — detect topic and respond
        return getBuiltInResponse(lower, userMessage);
    }

    private String chatWithGemini(String userMessage) throws Exception {
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + apiKey;
        ObjectNode requestBody = mapper.createObjectNode();
        ArrayNode contents = mapper.createArrayNode();
        ObjectNode content = mapper.createObjectNode();
        ArrayNode parts = mapper.createArrayNode();
        ObjectNode textPart = mapper.createObjectNode();
        textPart.put("text", "You are Mars AI, a futuristic fitness architect. Keep answers under 80 words, use **bold**, end with 'EXECUTE.' or 'INITIATE.'\nUser: " + userMessage);
        parts.add(textPart); content.set("parts", parts); contents.add(content);
        requestBody.set("contents", contents);
        HttpHeaders headers = new HttpHeaders(); headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(mapper.writeValueAsString(requestBody), headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
        JsonNode root = mapper.readTree(response.getBody());
        return root.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText(null);
    }

    private String getBuiltInResponse(String lower, String original) {
        // ===== WORKOUT PLANS =====
        if (lower.contains("workout") && (lower.contains("plan") || lower.contains("today") || lower.contains("suggest"))) {
            if (lower.contains("chest") || lower.contains("push")) {
                return "**🏋️ CHEST WORKOUT PROTOCOL**\n\n" +
                    "**Warm-up:** 5 min jump rope\n\n" +
                    "**Main Set:**\n" +
                    "1. **Barbell Bench Press** — 4×8 @ 80% 1RM\n" +
                    "2. **Incline Dumbbell Press** — 3×10\n" +
                    "3. **Cable Flyes** — 3×12\n" +
                    "4. **Push-ups** — 3×to failure\n" +
                    "5. **Chest Dips** — 3×12\n\n" +
                    "**Rest:** 60-90s between sets\n" +
                    "**Duration:** ~50 min\n" +
                    "**Estimated Burn:** 400-500 cal\n\n" +
                    "Focus on **mind-muscle connection**. Control the eccentric. **EXECUTE.**";
            }
            if (lower.contains("back") || lower.contains("pull")) {
                return "**🏋️ BACK WORKOUT PROTOCOL**\n\n" +
                    "**Warm-up:** 5 min rowing machine\n\n" +
                    "**Main Set:**\n" +
                    "1. **Deadlifts** — 4×6 @ 80% 1RM\n" +
                    "2. **Pull-ups** — 4×8\n" +
                    "3. **Barbell Rows** — 3×10\n" +
                    "4. **Lat Pulldowns** — 3×12\n" +
                    "5. **Face Pulls** — 3×15\n\n" +
                    "**Rest:** 90s between sets\n" +
                    "**Duration:** ~55 min\n" +
                    "**Estimated Burn:** 450-550 cal\n\n" +
                    "Squeeze your **lats** at the top of every rep. **INITIATE.**";
            }
            if (lower.contains("leg")) {
                return "**🏋️ LEG DAY PROTOCOL**\n\n" +
                    "**Warm-up:** 5 min cycling\n\n" +
                    "**Main Set:**\n" +
                    "1. **Barbell Squats** — 4×8 @ 80% 1RM\n" +
                    "2. **Romanian Deadlifts** — 3×10\n" +
                    "3. **Leg Press** — 3×12\n" +
                    "4. **Walking Lunges** — 3×12 each\n" +
                    "5. **Leg Curls** — 3×12\n" +
                    "6. **Calf Raises** — 4×15\n\n" +
                    "**Rest:** 90-120s between sets\n" +
                    "**Duration:** ~60 min\n" +
                    "**Estimated Burn:** 500-650 cal\n\n" +
                    "Squat **deep**, drive through **heels**. No skipping leg day. **EXECUTE.**";
            }
            if (lower.contains("arm") || lower.contains("bicep") || lower.contains("tricep")) {
                return "**🏋️ ARM WORKOUT PROTOCOL**\n\n" +
                    "**Main Set:**\n" +
                    "1. **Barbell Curls** — 4×10\n" +
                    "2. **Tricep Dips** — 4×12\n" +
                    "3. **Hammer Curls** — 3×12\n" +
                    "4. **Skull Crushers** — 3×10\n" +
                    "5. **Cable Curls** — 3×15\n" +
                    "6. **Tricep Pushdowns** — 3×15\n\n" +
                    "**Rest:** 45-60s between sets\n" +
                    "**Duration:** ~40 min\n" +
                    "**Estimated Burn:** 300-350 cal\n\n" +
                    "Keep **elbows locked** on curls. Full range of motion. **EXECUTE.**";
            }
            if (lower.contains("shoulder")) {
                return "**🏋️ SHOULDER WORKOUT PROTOCOL**\n\n" +
                    "**Main Set:**\n" +
                    "1. **Overhead Press** — 4×8\n" +
                    "2. **Lateral Raises** — 4×12\n" +
                    "3. **Front Raises** — 3×12\n" +
                    "4. **Rear Delt Flyes** — 3×15\n" +
                    "5. **Arnold Press** — 3×10\n" +
                    "6. **Shrugs** — 3×15\n\n" +
                    "**Rest:** 60s between sets\n" +
                    "**Duration:** ~45 min\n" +
                    "**Estimated Burn:** 350-400 cal\n\n" +
                    "Control the weight. **No momentum.** Build those **cannonball delts**. **INITIATE.**";
            }
            if (lower.contains("abs") || lower.contains("core") || lower.contains("stomach")) {
                return "**🏋️ CORE / ABS PROTOCOL**\n\n" +
                    "**Circuit — 3 Rounds:**\n" +
                    "1. **Plank Hold** — 60 sec\n" +
                    "2. **Hanging Leg Raises** — 15 reps\n" +
                    "3. **Cable Crunches** — 20 reps\n" +
                    "4. **Russian Twists** — 20 each side\n" +
                    "5. **Ab Wheel Rollouts** — 12 reps\n" +
                    "6. **Dead Bugs** — 15 each side\n\n" +
                    "**Rest:** 30s between exercises, 90s between rounds\n" +
                    "**Duration:** ~30 min\n" +
                    "**Estimated Burn:** 250-300 cal\n\n" +
                    "**Abs are made in the kitchen.** Control your diet for definition. **EXECUTE.**";
            }
            if (lower.contains("cardio") || lower.contains("fat") || lower.contains("burn")) {
                return "**🔥 FAT BURNING CARDIO PROTOCOL**\n\n" +
                    "**Option A — HIIT (25 min):**\n" +
                    "30 sec sprint / 30 sec rest × 10 rounds\n" +
                    "Then: 5 min cooldown walk\n\n" +
                    "**Option B — Steady State (40 min):**\n" +
                    "Run/cycle at **65-75% max HR**\n\n" +
                    "**Option C — Jump Rope (20 min):**\n" +
                    "1 min on / 30 sec rest × 10 rounds\n\n" +
                    "**Est. Burn:** 300-500 cal\n\n" +
                    "Best done **fasted** in the morning for max fat oxidation. Stay hydrated. **INITIATE.**";
            }
            return "**🏋️ FULL BODY WORKOUT PROTOCOL**\n\n" +
                "**Warm-up:** 5 min dynamic stretching\n\n" +
                "**Main Set (Compound Focus):**\n" +
                "1. **Barbell Squats** — 4×8\n" +
                "2. **Bench Press** — 4×8\n" +
                "3. **Deadlifts** — 3×6\n" +
                "4. **Pull-ups** — 3×10\n" +
                "5. **Overhead Press** — 3×10\n" +
                "6. **Barbell Rows** — 3×10\n\n" +
                "**Finisher:** 3×20 Push-ups\n\n" +
                "**Rest:** 90s between sets\n" +
                "**Duration:** ~60 min\n" +
                "**Estimated Burn:** 500-600 cal\n\n" +
                "Full body hits every major muscle group. Focus on **progressive overload**. **EXECUTE.**";
        }

        // ===== DIET / NUTRITION =====
        if (lower.contains("diet") || lower.contains("eat") || lower.contains("food") || lower.contains("meal") || lower.contains("nutrition")) {
            if (lower.contains("protein") || lower.contains("muscle") || lower.contains("gain")) {
                return "**🥩 HIGH PROTEIN DIET PLAN**\n\n" +
                    "**Target:** 1.6-2.2g protein per kg bodyweight\n\n" +
                    "**Meal 1 (Breakfast):**\n" +
                    "→ 4 egg whites + 1 whole egg + oats + banana\n" +
                    "→ **~30g protein**\n\n" +
                    "**Meal 2 (Mid-Morning):**\n" +
                    "→ Greek yogurt + mixed nuts + whey shake\n" +
                    "→ **~35g protein**\n\n" +
                    "**Meal 3 (Lunch):**\n" +
                    "→ 200g chicken breast + brown rice + vegetables\n" +
                    "→ **~45g protein**\n\n" +
                    "**Meal 4 (Post-Workout):**\n" +
                    "→ Whey protein + banana + peanut butter\n" +
                    "→ **~30g protein**\n\n" +
                    "**Meal 5 (Dinner):**\n" +
                    "→ Fish/paneer + roti + salad\n" +
                    "→ **~35g protein**\n\n" +
                    "**Total: ~175g protein | ~2,200 cal**\n\n" +
                    "**Hydrate:** 3-4 liters water daily. **EXECUTE.**";
            }
            if (lower.contains("veg") || lower.contains("vegetarian")) {
                return "**🟢 VEGETARIAN MUSCLE BUILDING DIET**\n\n" +
                    "**Meal 1:** Oats + milk + almonds + banana → 25g protein\n" +
                    "**Meal 2:** Paneer tikka (100g) + sprouts → 28g protein\n" +
                    "**Meal 3:** Rajma + rice + curd → 20g protein\n" +
                    "**Meal 4:** Whey shake + peanut butter toast → 30g protein\n" +
                    "**Meal 5:** Soya chunks curry + roti + salad → 25g protein\n" +
                    "**Meal 6:** Greek yogurt + walnuts → 15g protein\n\n" +
                    "**Total: ~143g protein | ~2,000 cal**\n\n" +
                    "**Key:** Combine **dal-rice**, **soya**, **paneer**, **whey** for complete amino acids. **INITIATE.**";
            }
            if (lower.contains("cut") || lower.contains("lean") || lower.contains("shred") || lower.contains("lose")) {
                return "**✂️ CUTTING DIET PROTOCOL**\n\n" +
                    "**Calorie Target:** 300-500 cal below maintenance\n" +
                    "**Protein:** 2g per kg (preserve muscle)\n" +
                    "**Carbs:** Cycle high/low days\n" +
                    "**Fats:** 0.8g per kg\n\n" +
                    "**Sample Day (~1,600 cal):**\n" +
                    "→ Breakfast: Egg white omelette + veggies (200 cal)\n" +
                    "→ Lunch: Grilled chicken + salad (350 cal)\n" +
                    "→ Snack: Whey + apple (200 cal)\n" +
                    "→ Dinner: Fish + steamed broccoli (300 cal)\n" +
                    "→ Before bed: Casein protein (120 cal)\n\n" +
                    "**Rules:** No sugar, no processed food, drink **4L water**, add **cardio** 3x/week.\n\n" +
                    "Stay disciplined. The results come from **consistency**. **EXECUTE.**";
            }
            if (lower.contains("breakfast")) {
                return "**🌅 BEST BREAKFAST OPTIONS**\n\n" +
                    "**For Muscle Gain:**\n" +
                    "→ Oats + whey + banana + PB = 450 cal, 35g protein\n" +
                    "→ 4 eggs + toast + avocado = 400 cal, 28g protein\n" +
                    "→ Paneer paratha + curd = 380 cal, 18g protein\n\n" +
                    "**For Fat Loss:**\n" +
                    "→ Egg white omelette + veggies = 180 cal, 22g protein\n" +
                    "→ Greek yogurt + berries = 150 cal, 15g protein\n" +
                    "→ Sprouts chaat = 160 cal, 10g protein\n\n" +
                    "**Never skip breakfast.** It kickstarts your **metabolism**. **EXECUTE.**";
            }
            return "**🍽️ BALANCED DIET GUIDELINES**\n\n" +
                "**Macronutrient Split:**\n" +
                "→ **Protein:** 30% (1.6-2.2g/kg)\n" +
                "→ **Carbs:** 45% (complex carbs preferred)\n" +
                "→ **Fats:** 25% (healthy fats only)\n\n" +
                "**Timing:**\n" +
                "→ Eat protein within **30 min** post-workout\n" +
                "→ Have complex carbs **2-3 hrs** before training\n" +
                "→ Don't eat heavy **2 hrs** before sleep\n\n" +
                "**Foods to Eat:** Chicken, fish, eggs, oats, rice, sweet potato, fruits, vegetables, nuts\n\n" +
                "**Foods to Avoid:** Sugar, fried food, soda, processed snacks, alcohol\n\n" +
                "**Water:** 3-4 liters daily minimum. **INITIATE.**";
        }

        // ===== EXERCISE FORM =====
        if (lower.contains("form") || lower.contains("technique") || lower.contains("correct") || lower.contains("proper")) {
            if (lower.contains("bench") || lower.contains("press")) {
                return "**💪 BENCH PRESS FORM GUIDE**\n\n" +
                    "**Setup:**\n" +
                    "→ Lie flat, eyes under bar\n" +
                    "→ Grip width: **1.5× shoulder width**\n" +
                    "→ Retract **scapula** (pinch shoulder blades)\n" +
                    "→ Arch lower back slightly\n" +
                    "→ Plant **feet firmly** on ground\n\n" +
                    "**Movement:**\n" +
                    "→ Lower bar to **mid-chest** (nipple line)\n" +
                    "→ Elbows at **45° angle** (NOT 90°)\n" +
                    "→ Touch chest gently, **explode up**\n" +
                    "→ Lock out at top\n\n" +
                    "**Common Mistakes:**\n" +
                    "→ Bouncing bar off chest ❌\n" +
                    "→ Flaring elbows to 90° ❌\n" +
                    "→ Lifting hips off bench ❌\n\n" +
                    "**Breathe:** Inhale down, exhale up. **EXECUTE.**";
            }
            if (lower.contains("squat")) {
                return "**💪 SQUAT FORM GUIDE**\n\n" +
                    "**Setup:**\n" +
                    "→ Bar on **upper traps** (high bar) or **rear delts** (low bar)\n" +
                    "→ Feet **shoulder-width** apart\n" +
                    "→ Toes pointed **15-30°** outward\n\n" +
                    "**Movement:**\n" +
                    "→ Brace core (big breath, hold)\n" +
                    "→ Break at hips AND knees simultaneously\n" +
                    "→ Go **ATG** (ass to grass) or at least parallel\n" +
                    "→ Drive through **whole foot** (not just toes)\n" +
                    "→ Keep **chest up**, knees tracking toes\n" +
                    "→ Stand up, squeeze **glutes** at top\n\n" +
                    "**Common Mistakes:**\n" +
                    "→ Knees caving inward ❌\n" +
                    "→ Rising hips first (good-morning squat) ❌\n" +
                    "→ Not going deep enough ❌\n\n" +
                    "**Depth is king.** Squat deep. **INITIATE.**";
            }
            if (lower.contains("deadlift")) {
                return "**💪 DEADLIFT FORM GUIDE**\n\n" +
                    "**Setup:**\n" +
                    "→ Feet **hip-width** apart\n" +
                    "→ Bar over **mid-foot**\n" +
                    "→ Grip just outside knees\n" +
                    "→ **Brace core** hard\n\n" +
                    "**Movement:**\n" +
                    "→ Push floor AWAY (don't pull)\n" +
                    "→ Bar stays **close to body** (shins → thighs)\n" +
                    "→ **Lock hips and knees** at top\n" +
                    "→ Squeeze glutes at top\n" +
                    "→ Lower with control (hip hinge)\n\n" +
                    "**Common Mistakes:**\n" +
                    "→ Rounding lower back ❌\n" +
                    "→ Bar drifting forward ❌\n" +
                    "→ Jerking the weight ❌\n\n" +
                    "**Your back is NOT a crane.** Hinge from hips. **EXECUTE.**";
            }
            return "**💪 GENERAL FORM TIPS**\n\n" +
                "**Universal Rules:**\n" +
                "→ **Brace your core** before every heavy rep\n" +
                "→ **Control the eccentric** (lowering phase)\n" +
                "→ **Full range of motion** > heavy weight\n" +
                "→ **No momentum** — strict form only\n" +
                "→ **Progressive overload** — increase weight gradually\n\n" +
                "**Breathing:**\n" +
                "→ **Inhale** during eccentric (lowering)\n" +
                "→ **Exhale** during concentric (lifting)\n" +
                "→ **Valsalva** for heavy compounds (hold breath, brace)\n\n" +
                "**Rule:** If you can't do it with good form, the weight is too heavy. **INITIATE.**";
        }

        // ===== SLEEP =====
        if (lower.contains("sleep") || lower.contains("rest") || lower.contains("recovery")) {
            return "**😴 SLEEP OPTIMIZATION PROTOCOL**\n\n" +
                "**Target:** 7-9 hours per night\n\n" +
                "**Pre-Sleep Routine:**\n" +
                "→ Stop screens **1 hour** before bed\n" +
                "→ Room temp: **18-20°C** (cool & dark)\n" +
                "→ Take **magnesium** + **zinc** supplements\n" +
                "→ Drink **casein protein** or warm milk\n\n" +
                "**Sleep Hygiene:**\n" +
                "→ Same bedtime **every day** (even weekends)\n" +
                "→ No caffeine after **2 PM**\n" +
                "→ No heavy meals **2 hrs** before sleep\n" +
                "→ **Blackout curtains** + white noise\n\n" +
                "**Why It Matters:**\n" +
                "→ **Growth hormone** peaks during deep sleep\n" +
                "→ Muscles **repair** during REM sleep\n" +
                "→ Poor sleep = **lower testosterone**, higher cortisol\n\n" +
                "Sleep is when you **grow**. Prioritize it. **EXECUTE.**";
        }

        // ===== WATER / HYDRATION =====
        if (lower.contains("water") || lower.contains("hydrate") || lower.contains("drink")) {
            return "**💧 HYDRATION PROTOCOL**\n\n" +
                "**Daily Target:** 3-4 liters (active individuals)\n\n" +
                "**Schedule:**\n" +
                "→ **Morning:** 500ml immediately upon waking\n" +
                "→ **Pre-workout:** 500ml 30 min before\n" +
                "→ **During workout:** Sip every 15 min\n" +
                "→ **Post-workout:** 500ml+ (with electrolytes)\n" +
                "→ **Throughout day:** Keep a bottle visible\n\n" +
                "**Signs of Dehydration:**\n" +
                "→ Dark yellow urine ❌\n" +
                "→ Headaches ❌\n" +
                "→ Fatigue / low energy ❌\n" +
                "→ Muscle cramps ❌\n\n" +
                "**Pro Tip:** Add **lemon + salt** for natural electrolytes. Your muscles are **75% water**. Dehydrate = decrease performance. **INITIATE.**";
        }

        // ===== SUPPLEMENTS =====
        if (lower.contains("supplement") || lower.contains("whey") || lower.contains("creatine") || lower.contains("protein shake")) {
            return "**💊 SUPPLEMENT GUIDE**\n\n" +
                "**Essential (Must Have):**\n" +
                "→ **Whey Protein** — 1-2 scoops/day (post-workout)\n" +
                "→ **Creatine Monohydrate** — 5g daily (timing doesn't matter)\n" +
                "→ **Multivitamin** — fill nutritional gaps\n\n" +
                "**Recommended:**\n" +
                "→ **Omega-3 Fish Oil** — 2-3g EPA/DHA daily\n" +
                "→ **Vitamin D3** — 2000-5000 IU daily (if low sun exposure)\n" +
                "→ **Magnesium** — 400mg before bed (sleep + recovery)\n\n" +
                "**Optional (Performance):**\n" +
                "→ **BCAAs** — only if training fasted\n" +
                "→ **Pre-workout** — caffeine + beta-alanine\n" +
                "→ **Casein** — before bed (slow-release protein)\n\n" +
                "**Note:** Supplements are **10%** of results. Diet and training are **90%**. **EXECUTE.**";
        }

        // ===== MOTIVATION =====
        if (lower.contains("motivat") || lower.contains("inspire") || lower.contains("tired") || lower.contains("lazy") || lower.contains("give up")) {
            return "**🔥 MOTIVATIONAL PROTOCOL ACTIVATED**\n\n" +
                "Listen, warrior. **Discipline** is not optional — it is the **operating system** of success.\n\n" +
                "Every rep you skip, someone else is doing.\n" +
                "Every meal you mess up, someone else is eating clean.\n" +
                "Every day you rest, someone else is **grinding**.\n\n" +
                "**Remember:**\n" +
                "→ The body achieves what the **mind believes**\n" +
                "→ You didn't come this far to **only come this far**\n" +
                "→ **Temporary pain** = **permanent results**\n\n" +
                "You are not tired. You are not lazy. You are **reprogramming**.\n\n" +
                "**Get up. Show up. Execute.** The version of you that you want to be is on the other side of this discomfort. **EXECUTE.** 🚀";
        }

        // ===== BMI / BODY =====
        if (lower.contains("bmi") || lower.contains("body fat") || lower.contains("weight loss") || lower.contains("fat loss")) {
            return "**📊 BODY METRICS GUIDE**\n\n" +
                "**BMI Categories:**\n" +
                "→ Underweight: < 18.5\n" +
                "→ Normal: 18.5 - 24.9\n" +
                "→ Overweight: 25 - 29.9\n" +
                "→ Obese: ≥ 30\n\n" +
                "**For Fat Loss:**\n" +
                "→ **Calorie deficit:** 300-500 cal below maintenance\n" +
                "→ **Protein:** 2g per kg (preserve muscle)\n" +
                "→ **Strength training:** 4x/week minimum\n" +
                "→ **Cardio:** 2-3x HIIT sessions\n" +
                "→ **Sleep:** 7-9 hours\n\n" +
                "**Rate of loss:** 0.5-1 kg per week is sustainable\n" +
                "**Never crash diet.** Slow and steady wins. **INITIATE.**";
        }

        // ===== WARM UP =====
        if (lower.contains("warm") || lower.contains("stretch") || lower.contains("flexib")) {
            return "**🔥 WARM-UP PROTOCOL**\n\n" +
                "**Never skip the warm-up.**\n\n" +
                "**5-Min Dynamic Warm-up:**\n" +
                "1. **Arm Circles** — 20 each direction\n" +
                "2. **Leg Swings** — 15 each leg\n" +
                "3. **Hip Circles** — 10 each direction\n" +
                "4. **Bodyweight Squats** — 15 reps\n" +
                "5. **Push-ups** — 10 reps\n" +
                "6. **Lunges** — 10 each leg\n" +
                "7. **Jumping Jacks** — 30 sec\n\n" +
                "**Why:**\n" +
                "→ Increases **blood flow** to muscles\n" +
                "→ Raises **body temperature**\n" +
                "→ Prepares **joints** for load\n" +
                "→ Reduces **injury risk** by 50%\n\n" +
                "**Cold muscles = weak muscles.** Warm up first. **EXECUTE.**";
        }

        // ===== GREETING =====
        if (lower.contains("hello") || lower.contains("hi") || lower.contains("hey") || lower.contains("how are you")) {
            return "👋 **Greetings, Athlete.** I am **Mars AI**, your personal fitness architect.\n\n" +
                "I can help you with:\n" +
                "→ 🏋️ **Workout plans** (chest, back, legs, arms, cardio)\n" +
                "→ 🍽️ **Diet & nutrition** (protein, cutting, bulking, veg)\n" +
                "→ 💪 **Exercise form** (bench, squat, deadlift)\n" +
                "→ 😴 **Sleep optimization**\n" +
                "→ 💧 **Hydration protocols**\n" +
                "→ 💊 **Supplements**\n" +
                "→ 🔥 **Motivation**\n\n" +
                "What do you need? **ASK.**";
        }

        // ===== HELP =====
        if (lower.contains("help") || lower.contains("what can you") || lower.contains("features")) {
            return "**🤖 MARS AI CAPABILITIES**\n\n" +
                "I am your all-in-one fitness intelligence. Ask me about:\n\n" +
                "**🏋️ Workouts:**\n" +
                "\"Give me a chest workout\" / \"Leg day plan\" / \"Cardio for fat loss\"\n\n" +
                "**🍽️ Diet:**\n" +
                "\"High protein diet plan\" / \"What to eat after workout\" / \"Veg diet for muscle\"\n\n" +
                "**💪 Form:**\n" +
                "\"Correct my bench press\" / \"Squat form tips\"\n\n" +
                "**😴 Recovery:**\n" +
                "\"How to improve sleep\" / \"Supplements for muscle\"\n\n" +
                "**🔥 Motivation:**\n" +
                "\"I feel lazy\" / \"Motivate me\"\n\n" +
                "Just **type your question** and I will respond. **INITIATE.**";
        }

        // ===== DEFAULT / FALLBACK =====
        return "🤖 **Mars AI Processing...**\n\n" +
            "I detected your query about: **\"" + original + "\"**\n\n" +
            "I can provide detailed responses on these topics:\n" +
            "→ 🏋️ **Workout plans** — Ask: \"Give me a chest workout\" or \"Leg day plan\"\n" +
            "→ 🍽️ **Diet & nutrition** — Ask: \"High protein diet\" or \"What to eat after workout\"\n" +
            "→ 💪 **Exercise form** — Ask: \"Correct my bench press form\"\n" +
            "→ 😴 **Sleep** — Ask: \"How to improve sleep quality\"\n" +
            "→ 💧 **Hydration** — Ask: \"How much water should I drink\"\n" +
            "→ 💊 **Supplements** — Ask: \"Best supplements for muscle\"\n" +
            "→ 🔥 **Motivation** — Ask: \"Motivate me\"\n\n" +
            "Try asking about any of these for a **detailed protocol**. **EXECUTE.**";
    }
}
