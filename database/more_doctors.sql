USE hospital_db;

-- Insert more doctors
INSERT INTO users (email, password, role, first_name, last_name, phone, gender) VALUES
('dr.martinez@hospital.com', 'doctor123', 'doctor', 'Carlos', 'Martinez', '9876543215', 'male'),
('dr.lee@hospital.com', 'doctor123', 'doctor', 'Jennifer', 'Lee', '9876543216', 'female'),
('dr.patel@hospital.com', 'doctor123', 'doctor', 'Raj', 'Patel', '9876543217', 'male'),
('dr.garcia@hospital.com', 'doctor123', 'doctor', 'Maria', 'Garcia', '9876543218', 'female'),
('dr.kim@hospital.com', 'doctor123', 'doctor', 'James', 'Kim', '9876543219', 'male'),
('dr.chen@hospital.com', 'doctor123', 'doctor', 'Lisa', 'Chen', '9876543220', 'female'),
('dr.thompson@hospital.com', 'doctor123', 'doctor', 'Robert', 'Thompson', '9876543221', 'male'),
('dr.wilson@hospital.com', 'doctor123', 'doctor', 'Amanda', 'Wilson', '9876543222', 'female'),
('dr.kumar@hospital.com', 'doctor123', 'doctor', 'Amit', 'Kumar', '9876543223', 'male'),
('dr.moore@hospital.com', 'doctor123', 'doctor', 'Sarah', 'Moore', '9876543224', 'female');

INSERT INTO doctors (user_id, department_id, specialization, qualification, experience_years, consultation_fee, rating, available_days, available_time_start, available_time_end) VALUES
(10, 5, 'Dermatologist', 'MD Dermatology', 11, 450.00, 4.7, 'Mon,Wed,Fri', '09:00:00', '17:00:00'),
(11, 6, 'Ophthalmologist', 'MD Ophthalmology', 14, 500.00, 4.8, 'Tue,Thu,Sat', '10:00:00', '16:00:00'),
(12, 7, 'General Physician', 'MBBS, MD', 9, 350.00, 4.6, 'Mon,Tue,Wed,Thu,Fri', '08:00:00', '20:00:00'),
(13, 1, 'Cardiologist', 'MD Cardiology, Fellowship', 18, 700.00, 4.9, 'Mon,Wed,Fri', '10:00:00', '14:00:00'),
(14, 2, 'Neurologist', 'MD Neurology', 7, 500.00, 4.5, 'Tue,Thu', '09:00:00', '17:00:00'),
(15, 3, 'Orthopedic Surgeon', 'MS Orthopedics', 13, 600.00, 4.7, 'Mon,Tue,Wed', '08:00:00', '15:00:00'),
(16, 4, 'Pediatrician', 'MD Pediatrics', 6, 400.00, 4.8, 'Mon,Tue,Wed,Thu,Fri', '09:00:00', '18:00:00'),
(17, 7, 'General Physician', 'MBBS, MD Internal Medicine', 25, 400.00, 4.9, 'Mon,Tue,Wed,Thu,Fri,Sat', '07:00:00', '19:00:00'),
(18, 1, 'Cardiologist', 'MD Cardiology', 22, 800.00, 4.9, 'Mon,Wed', '09:00:00', '13:00:00'),
(19, 2, 'Neurologist', 'MD Neurology, PhD', 16, 650.00, 4.8, 'Thu,Fri', '10:00:00', '18:00:00');

-- Update ratings
UPDATE doctors SET rating = 4.8 WHERE doctor_id = 10;
UPDATE doctors SET rating = 4.7 WHERE doctor_id = 11;
UPDATE doctors SET rating = 4.6 WHERE doctor_id = 12;
UPDATE doctors SET rating = 4.9 WHERE doctor_id = 13;
UPDATE doctors SET rating = 4.5 WHERE doctor_id = 14;
UPDATE doctors SET rating = 4.7 WHERE doctor_id = 15;
UPDATE doctors SET rating = 4.8 WHERE doctor_id = 16;
UPDATE doctors SET rating = 4.9 WHERE doctor_id = 17;
UPDATE doctors SET rating = 4.9 WHERE doctor_id = 18;
UPDATE doctors SET rating = 4.8 WHERE doctor_id = 19;
