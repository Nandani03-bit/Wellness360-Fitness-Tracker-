DROP DATABASE IF EXISTS wellness360;

CREATE DATABASE wellness360;
USE wellness360;

CREATE TABLE users (
	id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    age INT,
    weight DOUBLE,
    height DOUBLE,
    gender VARCHAR(10),
    health_issue VARCHAR(200),
    fitness_goal VARCHAR(200)
    );
    
    select * from users;
    
    USE wellness360;
    
    CREATE TABLE IF NOT EXISTS diet_plans(
    id INT AUTO_INCREMENT PRIMARY KEY,
    health_goal VARCHAR(100),
    meal_type VARCHAR(50),
    food_item VARCHAR(200),
    calories INT);
    
    CREATE TABLE IF NOT EXISTS user_calorie_log(
    id INT AUTO_INCREMENT PRIMARY KEY, 
    user_id INT,
    date DATE,
    food_item VARCHAR(200),
    calories INT);
    
    CREATE TABLE IF NOT EXISTS yoga_poses(
    id INT AUTO_INCREMENT PRIMARY KEY,
    pose_name VARCHAR(100),
    target_issues VARCHAR(100),
    instructions TEXT,
    duration_minutes INT);
    
    CREATE TABLE IF NOT EXISTS remedies(
    id INT AUTO_INCREMENT PRIMARY KEY,
    issue VARCHAR(100),
    remedy_name VARCHAR(200),
    description INT);
    
    CREATE TABLE IF NOT EXISTS activty_log(
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    date DATE,
    steps INT,
    workout_minutes INT,
    heart_rate INT,
    weight DOUBLE);
    
    CREATE TABLE IF NOT EXISTS sleep_log(
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    date DATE,
    sleep_time VARCHAR(10),
    wake_time VARCHAR(10),
    duration_hours DOUBLE,
    quality VARCHAR(20));
    
    -- DIET PLANS DATA
    
    INSERT INTO diet_plans(health_goal, meal_type, food_items, calories) VALUES
    ('Weight Loss', 'Breakfast', 'Oats with fruits', 250),
    ('Weight Loss', 'Lunch', 'Grilled Chicken salad', 350),
	('Weight Loss', 'Dinner', 'Vegetable soup + roti', 300),
	('Muscle Gain', 'Breakfast', 'Eggs + whole wheat toast', 450),
	('Muscle Gain', 'Lunch', 'Rice + dal + paneer', 650),
	('Muscle Gain', 'Dinner', 'Chicken breast + quinoa', 550),
	('Balanced Lifestyle', 'Breakfast', 'Poha + green tea', 300),
	('Balanced Lifestyle', 'Lunch', 'Dal + rice + sabzi', 500),
	('Balanced Lifestyle', 'Dinner', 'Chapati + curd + sabzi', 400),
	('Stress Relief', 'Breakfast', 'Banana smoothie + almonds', 350),
	('Stress Relief', 'Lunch', 'Brown rice + rajma', 480),
	('Stress Relief', 'Dinner', 'Warm milk + light khichdi', 320);
    
    -- YOGA POSES DATA
    
    INSERT INTO yoga_poses(pose_name, target_issues, instructions, duration_minutes)VALUES
    ('Child Pose', 'Stress Relief', 'Kneel on floor, sit back on heels, extend arms forward and rest forehead on mat.', 5),
	('Downward Dog', 'Stress Relief', 'Start on hands and knees, lift hips up forming an inverted V shape.', 3),
	('Cat-Cow Pose', 'Back Pain', 'On all fours, alternate between arching and rounding your back slowly.', 5),
	('Bridge Pose', 'Back Pain', 'Lie on back, bend knees, lift hips while pressing feet into floor.', 4),
	('Butterfly Pose', 'PCOD', 'Sit with soles of feet together, gently flap knees up and down.', 5),
	('Cobra Pose', 'PCOD', 'Lie face down, place hands under shoulders, slowly lift chest up.', 3),
	('Anulom Vilom', 'Migraine', 'Alternate nostril breathing - close right nostril, inhale left, close left, exhale right.', 10),
	('Shavasana', 'Migraine', 'Lie flat on back, arms at sides, close eyes and breathe deeply.', 10),
	('Mountain Pose', 'General Fitness', 'Stand straight, feet together, arms at sides, breathe deeply.', 3),
	('Warrior Pose', 'General Fitness', 'Step one foot forward, bend knee, extend arms overhead.', 4);
    
    -- REMEDIES DATA
    
    INSERT INTO remedies (issue, remedy_name, description) VALUES
    ('Migraine', 'Peppermint Oil', 'Apply diluted peppermint oil on temples and forehead for instant relief.'),
	('Migraine', 'Ginger Tea', 'Boil ginger in water, add honey and lemon. Drink warm to reduce inflammation.'),
	('Migraine', 'Cold Compress', 'Apply a cold pack on forehead for 15 minutes to numb the area.'),
	('PCOD', 'Cinnamon Tea', 'Add 1 tsp cinnamon powder to warm water. Drink daily to regulate insulin.'),
	('PCOD', 'Spearmint Tea', 'Drink 2 cups of spearmint tea daily to reduce androgen levels naturally.'),
	('Acne', 'Turmeric Face Pack', 'Mix turmeric with honey and apply on face for 15 minutes. Rinse with warm water.'),
	('Acne', 'Aloe Vera Gel', 'Apply fresh aloe vera gel on affected areas overnight for healing.'),
	('Hair Fall', 'Onion Juice', 'Apply onion juice on scalp, leave for 30 mins, wash. Promotes hair growth.'),
	('Hair Fall', 'Coconut Oil Massage', 'Warm coconut oil massage on scalp twice a week strengthens hair roots.'),
	('Digestion', 'Jeera Water', 'Boil cumin seeds in water, drink warm every morning on empty stomach.'),
	('Digestion', 'Ajwain with Warm Water', 'Take half tsp ajwain with warm water after meals for better digestion.');
    
    
    