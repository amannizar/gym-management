# 🏋️ GYM PRO - Premium Gym Management System

A full-featured gym management system built with **Spring Boot**, **Thymeleaf**, and **MySQL**. Includes an admin dashboard, member portal with AI fitness coach, IoT device simulation, food ordering integration, and UPI membership payments.

---

## 📸 Screenshots

> **To capture screenshots:** Start the app (`mvn spring-boot:run`), then run `capture-screenshots.ps1` in PowerShell, or take screenshots manually and place them in `docs/screenshots/`.

| Page | Preview |
|------|---------|
| **Login Page** | ![Login](docs/screenshots/login.png) |
| **Register Page** | ![Register](docs/screenshots/register.png) |
| **Admin Dashboard** | ![Admin Dashboard](docs/screenshots/admin-dashboard.png) |
| **Admin Members** | ![Admin Members](docs/screenshots/admin-members.png) |
| **Admin Trainers** | ![Trainers](docs/screenshots/admin-trainers.png) |
| **Admin Equipment** | ![Equipment](docs/screenshots/admin-equipment.png) |
| **Admin Announcements** | ![Announcements](docs/screenshots/admin-announcements.png) |
| **Admin Reports** | ![Member Details](docs/screenshots/admin-reports.png) |
| **Admin Payments** | ![Payments](docs/screenshots/admin-payments.png) |
| **Member Dashboard** | ![Member Dashboard](docs/screenshots/member-dashboard.png) |
| **Diet Page** | ![Diet](docs/screenshots/diet.png) |
| **Workout Page** | ![Workout](docs/screenshots/workout.png) |
| **AI Coach** | ![AI Coach](docs/screenshots/ai-coach.png) |
| **Sleep Tracker** | ![Sleep](docs/screenshots/sleep.png) |
| **Water Tracker** | ![Water](docs/screenshots/water.png) |
| **IoT Devices** | ![IoT](docs/screenshots/iot.png) |
| **Health Declaration** | ![Health](docs/screenshots/health.png) |
| **Progress Tracker** | ![Progress](docs/screenshots/progress.png) |
| **Membership & UPI Payment** | ![Membership](docs/screenshots/membership.png) |
| **Profile** | ![Profile](docs/screenshots/profile.png) |

---

## ✨ Features

### 👨‍💼 Admin Panel
- **Dashboard** — Overview of total members, revenue, attendance, announcements
- **Member Management** — View, add, edit, delete members with full profile details
- **Trainer Management** — Add trainers with specialties, bio, photos
- **Equipment Tracking** — Track gym equipment, maintenance schedules, quantity
- **Announcements** — Post gym-wide announcements with priority levels
- **Payment Tracking** — Monitor member payments, due dates, statuses

### 🏃 Member Portal
- **Dashboard** — Personal stats (calories, water, BMI), membership info, announcements
- **Diet Tracker** — Log meals from a built-in food library (80+ foods), auto-calorie calculation, order from Swiggy/Zomato
- **Workout Tracker** — Log exercises from a built-in exercise library (50+ exercises across 7 muscle groups), auto-calorie burn calculation
- **🤖 AI Fitness Coach** — Built-in AI chatbot that answers questions about workouts, diet, form, sleep, supplements, motivation
- **Sleep Tracker** — Auto-calculate sleep hours from bedtime/waketime
- **Water Tracker** — Track daily water intake with glass counter
- **⌚ IoT Devices** — Simulate connecting smartwatches, fitness bands, smart scales with scanning animation
- **Health Declaration** — Declare medical conditions, allergies, fitness goals
- **Progress Tracker** — Log weight, height, BMI, body fat with +/- buttons and live BMI preview
- **💳 Membership** — Buy memberships via UPI QR code (Monthly ₹1,499 / Quarterly ₹3,999 / Yearly ₹14,999)
- **Profile** — Update personal details

### 🤖 AI Coach Capabilities
| Topic | Example Question |
|-------|-----------------|
| Workouts | "Give me a chest workout" |
| Diet Plans | "High protein diet plan" |
| Veg Diet | "Veg diet for muscle building" |
| Cutting | "Fat loss diet plan" |
| Exercise Form | "Correct my bench press form" |
| Squat Tips | "Squat form tips" |
| Sleep | "How to improve sleep quality" |
| Hydration | "How much water should I drink" |
| Supplements | "Best supplements for muscle" |
| Motivation | "Motivate me" |
| Warm-up | "Warm up before workout" |
| BMI | "How to calculate BMI" |

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| **Backend** | Java 17+, Spring Boot 3.2.5 |
| **Frontend** | Thymeleaf, HTML5, CSS3, JavaScript |
| **Database** | MySQL 8.x |
| **Build Tool** | Maven |
| **Auth** | BCrypt password hashing, HTTP Sessions |
| **Fonts** | Google Fonts (Inter) |
| **Icons** | Font Awesome 6.4 |
| **QR Code** | Client-side QR generator (qrcode-generator.js) |

---

## 📁 Project Structure

```
gym-management-premium/
├── src/main/java/com/gymmanagement/
│   ├── GymManagementApplication.java
│   ├── config/
│   │   ├── GlobalExceptionHandler.java
│   │   └── WebConfig.java
│   ├── controller/
│   │   ├── AdminController.java
│   │   ├── AIController.java
│   │   ├── AuthController.java
│   │   ├── LibraryController.java
│   │   └── MemberController.java
│   ├── dao/
│   │   ├── AdminDao.java
│   │   ├── AnnouncementDao.java
│   │   ├── DietLogDao.java
│   │   ├── HealthDeclarationDao.java
│   │   ├── MemberDao.java
│   │   ├── MemberPlanDao.java
│   │   ├── PaymentDao.java
│   │   ├── ProgressLogDao.java
│   │   ├── SleepRecordDao.java
│   │   ├── WaterIntakeDao.java
│   │   └── WorkoutLogDao.java
│   ├── model/
│   │   ├── Admin.java
│   │   ├── Announcement.java
│   │   ├── DietLog.java
│   │   ├── HealthDeclaration.java
│   │   ├── Member.java
│   │   ├── MemberPlan.java
│   │   ├── Payment.java
│   │   ├── ProgressLog.java
│   │   ├── SleepRecord.java
│   │   ├── WaterIntake.java
│   │   └── WorkoutLog.java
│   └── service/
│       ├── FoodLibraryService.java
│       └── WorkoutLibraryService.java
├── src/main/resources/
│   ├── application.properties
│   ├── schema.sql
│   ├── data.sql
│   ├── static/css/style.css
│   └── templates/
│       ├── login.html
│       ├── register.html
│       ├── fragments/header.html
│       ├── fragments/footer.html
│       ├── fragments/topbar.html
│       ├── admin/ (dashboard, members, trainers, equipment, etc.)
│       └── member/ (dashboard, diet, workout, ai-coach, iot, etc.)
├── pom.xml
├── .gitignore
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites
- **Java 17** or higher
- **MySQL 8.x** installed and running
- **Maven 3.8+**
- A modern web browser

### Database Setup

Open MySQL command line or MySQL Workbench and run:

```sql
CREATE DATABASE gym_db;
```

If your MySQL root password is different from ``, update it in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gym_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

> The app automatically creates all tables and inserts the default admin user on first run.

### Run the App

```bash
# Navigate to project folder
cd gym-management-premium

# Clean build and run
mvn clean spring-boot:run
```

Open your browser and go to: **http://localhost:8181**

### Login Credentials

| Role | Username / Email | Password |
|------|-----------------|----------|
| **Admin** | `admin` | `admin123` |
| **Member** | Register at `/register` | Your choice |

---

## 🗄️ Database Schema

The app auto-creates these tables:

| Table | Description |
|-------|------------|
| `admins` | Admin accounts |
| `members` | Member profiles with physical stats |
| `trainers` | Trainer info and specialties |
| `equipment` | Gym equipment inventory |
| `attendance` | Check-in/check-out records |
| `announcements` | Gym-wide announcements |
| `payments` | Payment tracking |
| `diet_logs` | Daily meal logs with nutrition |
| `workout_logs` | Exercise logs with sets/reps/calories |
| `water_intake` | Daily water tracking |
| `sleep_records` | Sleep hours and quality |
| `health_declarations` | Medical conditions and goals |
| `progress_logs` | Weight/BMI/body fat over time |
| `member_plans` | Diet and workout plans |

---

## 🔧 Configuration

Key settings in `application.properties`:

```properties
# Server port
server.port=8181

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/gym_db
spring.datasource.username=root
spring.datasource.password=aman@root

# Thymeleaf (disable cache in development)
spring.thymeleaf.cache=false
```

---

## 💳 Membership Plans & UPI Payment

| Plan | Price | Per Month |
|------|-------|-----------|
| Monthly | ₹1,499 | ₹1,499/mo |
| Quarterly | ₹3,999 | ₹1,333/mo |
| Yearly | ₹14,999 | ₹1,250/mo |

UPI ID: `9946949650@upi`

Payments can be made via Google Pay, PhonePe, or Paytm using the QR code generated on the membership page.

---

## 📋 License

This project is for educational purposes.

---

## 👨‍💻 Built with ❤️

Spring Boot • Thymeleaf • MySQL • Font Awesome • Google Fonts
