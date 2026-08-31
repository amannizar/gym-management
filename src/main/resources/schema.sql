-- Gym Management System - Database Schema
-- Auto-executed by Spring Boot on startup

-- Admins
CREATE TABLE IF NOT EXISTS admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Members
CREATE TABLE IF NOT EXISTS members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    emergency_contact VARCHAR(100),
    gender VARCHAR(10),
    dob DATE,
    blood_group VARCHAR(5),
    address TEXT,
    membership_type VARCHAR(20),
    start_date DATE,
    end_date DATE,
    height_cm DOUBLE DEFAULT 0,
    weight_kg DOUBLE DEFAULT 0,
    goal_weight_kg DOUBLE DEFAULT 0,
    age INT DEFAULT 0,
    bmi DOUBLE DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Trainers
CREATE TABLE IF NOT EXISTS trainers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    specialty VARCHAR(100),
    bio TEXT,
    phone VARCHAR(20),
    email VARCHAR(150),
    photo_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Equipment
CREATE TABLE IF NOT EXISTS equipment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category VARCHAR(100),
    status VARCHAR(30) DEFAULT 'Active',
    purchase_date DATE,
    last_maintenance DATE,
    next_maintenance DATE,
    notes TEXT,
    quantity INT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Attendance
CREATE TABLE IF NOT EXISTS attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    check_in_time DATETIME,
    check_out_time DATETIME,
    status VARCHAR(20),
    date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Announcements
CREATE TABLE IF NOT EXISTS announcements (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    priority VARCHAR(20) DEFAULT 'Normal',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Payments
CREATE TABLE IF NOT EXISTS payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    amount DOUBLE NOT NULL,
    payment_type VARCHAR(50),
    status VARCHAR(20) DEFAULT 'Pending',
    description TEXT,
    due_date DATE,
    paid_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Diet Logs
CREATE TABLE IF NOT EXISTS diet_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    meal_type VARCHAR(30),
    food_name VARCHAR(200),
    calories INT DEFAULT 0,
    protein_g DOUBLE DEFAULT 0,
    carbs_g DOUBLE DEFAULT 0,
    fat_g DOUBLE DEFAULT 0,
    log_date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Workout Logs
CREATE TABLE IF NOT EXISTS workout_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    exercise_name VARCHAR(200),
    muscle_group VARCHAR(50),
    sets INT DEFAULT 0,
    reps INT DEFAULT 0,
    weight_kg DOUBLE DEFAULT 0,
    duration_min INT DEFAULT 0,
    calories_burned INT DEFAULT 0,
    log_date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Water Intake
CREATE TABLE IF NOT EXISTS water_intake (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    glasses INT DEFAULT 0,
    target_glasses INT DEFAULT 8,
    log_date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Sleep Records
CREATE TABLE IF NOT EXISTS sleep_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    sleep_hours DOUBLE DEFAULT 0,
    quality VARCHAR(20),
    bed_time TIME,
    wake_time TIME,
    log_date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Health Declarations
CREATE TABLE IF NOT EXISTS health_declarations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL UNIQUE,
    has_heart_condition BOOLEAN DEFAULT FALSE,
    has_diabetes BOOLEAN DEFAULT FALSE,
    has_asthma BOOLEAN DEFAULT FALSE,
    has_joint_problems BOOLEAN DEFAULT FALSE,
    medications TEXT,
    allergies TEXT,
    fitness_goal VARCHAR(200),
    activity_level VARCHAR(30) DEFAULT 'Moderate',
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Progress Logs
CREATE TABLE IF NOT EXISTS progress_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    weight_kg DOUBLE DEFAULT 0,
    height_cm DOUBLE DEFAULT 0,
    bmi DOUBLE DEFAULT 0,
    body_fat_percent DOUBLE DEFAULT 0,
    muscle_mass_kg DOUBLE DEFAULT 0,
    log_date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Member Plans
CREATE TABLE IF NOT EXISTS member_plans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    plan_name VARCHAR(200),
    plan_content TEXT,
    plan_type VARCHAR(30),
    calories INT DEFAULT 0,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);
