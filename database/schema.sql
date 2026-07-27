-- Hospital Appointment System Database Schema
-- MySQL Database

CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

-- Users Table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('admin', 'doctor', 'patient') DEFAULT 'patient',
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    date_of_birth DATE,
    gender ENUM('male', 'female', 'other'),
    blood_group ENUM('A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-'),
    profile_image VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

-- Departments Table
CREATE TABLE departments (
    department_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    icon VARCHAR(50),
    head_doctor_id INT,
    is_active BOOLEAN DEFAULT TRUE
);

-- Doctors Table
CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT UNIQUE NOT NULL,
    department_id INT,
    specialization VARCHAR(100),
    qualification VARCHAR(255),
    experience_years INT DEFAULT 0,
    consultation_fee DECIMAL(10,2) DEFAULT 0.00,
    rating DECIMAL(3,2) DEFAULT 0.00,
    bio TEXT,
    available_days VARCHAR(100),
    available_time_start TIME,
    available_time_end TIME,
    is_available BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- Appointments Table
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    department_id INT,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status ENUM('pending', 'confirmed', 'completed', 'cancelled', 'no_show') DEFAULT 'pending',
    reason TEXT,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- Medical Records Table
CREATE TABLE medical_records (
    record_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_id INT,
    diagnosis TEXT,
    symptoms TEXT,
    treatment TEXT,
    prescription TEXT,
    lab_reports TEXT,
    notes TEXT,
    record_date DATE DEFAULT (CURRENT_DATE),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id)
);

-- Prescriptions Table
CREATE TABLE prescriptions (
    prescription_id INT PRIMARY KEY AUTO_INCREMENT,
    record_id INT NOT NULL,
    medicine_name VARCHAR(200) NOT NULL,
    dosage VARCHAR(100),
    frequency VARCHAR(100),
    duration VARCHAR(100),
    instructions TEXT,
    FOREIGN KEY (record_id) REFERENCES medical_records(record_id) ON DELETE CASCADE
);

-- Billing Table
CREATE TABLE billing (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    appointment_id INT,
    consultation_fee DECIMAL(10,2) DEFAULT 0.00,
    test_charges DECIMAL(10,2) DEFAULT 0.00,
    medicine_charges DECIMAL(10,2) DEFAULT 0.00,
    other_charges DECIMAL(10,2) DEFAULT 0.00,
    tax DECIMAL(10,2) DEFAULT 0.00,
    total_amount DECIMAL(10,2) DEFAULT 0.00,
    discount DECIMAL(10,2) DEFAULT 0.00,
    final_amount DECIMAL(10,2) DEFAULT 0.00,
    payment_status ENUM('pending', 'paid', 'partial', 'cancelled') DEFAULT 'pending',
    payment_method ENUM('cash', 'card', 'insurance', 'online') DEFAULT 'cash',
    bill_date DATE DEFAULT (CURRENT_DATE),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id)
);

-- Notifications Table
CREATE TABLE notifications (
    notification_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    title VARCHAR(200) NOT NULL,
    message TEXT,
    type ENUM('appointment', 'reminder', 'general', 'alert') DEFAULT 'general',
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Settings Table
CREATE TABLE settings (
    setting_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    dark_mode BOOLEAN DEFAULT FALSE,
    language VARCHAR(20) DEFAULT 'en',
    email_notifications BOOLEAN DEFAULT TRUE,
    sms_notifications BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Insert Sample Data
INSERT INTO departments (name, description, icon) VALUES
('Cardiology', 'Heart and cardiovascular system', 'fa-heartbeat'),
('Neurology', 'Brain and nervous system', 'fa-brain'),
('Orthopedics', 'Bones, joints, and muscles', 'fa-bone'),
('Pediatrics', 'Children and adolescents', 'fa-child'),
('Dermatology', 'Skin, hair, and nails', 'fa-allergies'),
('Ophthalmology', 'Eye care and vision', 'fa-eye'),
('General Medicine', 'General health and wellness', 'fa-stethoscope'),
('Emergency', 'Critical and emergency care', 'fa-ambulance');

-- Insert Admin User (password: admin123)
INSERT INTO users (email, password, role, first_name, last_name, phone) VALUES
('admin@hospital.com', 'admin123', 'admin', 'Admin', 'User', '1234567890');

-- Insert Sample Doctors
INSERT INTO users (email, password, role, first_name, last_name, phone, gender) VALUES
('dr.smith@hospital.com', 'doctor123', 'doctor', 'John', 'Smith', '9876543210', 'male'),
('dr.johnson@hospital.com', 'doctor123', 'doctor', 'Sarah', 'Johnson', '9876543211', 'female'),
('dr.williams@hospital.com', 'doctor123', 'doctor', 'Michael', 'Williams', '9876543212', 'male'),
('dr.brown@hospital.com', 'doctor123', 'doctor', 'Emily', 'Brown', '9876543213', 'female'),
('dr.davis@hospital.com', 'doctor123', 'doctor', 'David', 'Davis', '9876543214', 'male');

INSERT INTO doctors (user_id, department_id, specialization, qualification, experience_years, consultation_fee, rating, available_days, available_time_start, available_time_end) VALUES
(2, 1, 'Cardiologist', 'MD Cardiology', 15, 500.00, 4.8, 'Mon,Tue,Wed,Thu,Fri', '09:00:00', '17:00:00'),
(3, 2, 'Neurologist', 'MD Neurology', 12, 600.00, 4.7, 'Mon,Wed,Fri', '10:00:00', '16:00:00'),
(4, 3, 'Orthopedic Surgeon', 'MS Orthopedics', 10, 550.00, 4.6, 'Tue,Thu,Sat', '08:00:00', '14:00:00'),
(5, 4, 'Pediatrician', 'MD Pediatrics', 8, 400.00, 4.9, 'Mon,Tue,Wed,Thu,Fri', '09:00:00', '18:00:00'),
(6, 7, 'General Physician', 'MBBS, MD', 20, 300.00, 4.5, 'Mon,Tue,Wed,Thu,Fri,Sat', '07:00:00', '19:00:00');

-- Insert Sample Patients
INSERT INTO users (email, password, role, first_name, last_name, phone, gender, blood_group, date_of_birth) VALUES
('patient1@email.com', 'patient123', 'patient', 'Alice', 'Anderson', '8765432100', 'female', 'A+', '1990-05-15'),
('patient2@email.com', 'patient123', 'patient', 'Bob', 'Martinez', '8765432101', 'male', 'O+', '1985-08-22'),
('patient3@email.com', 'patient123', 'patient', 'Carol', 'Taylor', '8765432102', 'female', 'B+', '1992-11-30');

-- Insert Sample Appointments
INSERT INTO appointments (patient_id, doctor_id, department_id, appointment_date, appointment_time, status, reason) VALUES
(7, 1, 1, CURDATE(), '10:00:00', 'confirmed', 'Annual heart checkup'),
(8, 2, 2, CURDATE(), '11:30:00', 'pending', 'Headache consultation'),
(9, 4, 4, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '09:00:00', 'confirmed', 'Child vaccination'),
(7, 5, 7, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '14:00:00', 'pending', 'General health check');

-- Insert Sample Billing
INSERT INTO billing (patient_id, appointment_id, consultation_fee, test_charges, medicine_charges, tax, total_amount, final_amount, payment_status) VALUES
(7, 1, 500.00, 1200.00, 350.00, 189.00, 2239.00, 2239.00, 'paid'),
(8, 2, 600.00, 0.00, 0.00, 60.00, 660.00, 660.00, 'pending');

-- Insert Sample Notifications
INSERT INTO notifications (user_id, title, message, type) VALUES
(7, 'Appointment Confirmed', 'Your appointment with Dr. Smith has been confirmed for tomorrow at 10:00 AM', 'appointment'),
(7, 'Health Tip', 'Stay hydrated! Drink at least 8 glasses of water daily.', 'general'),
(8, 'Payment Reminder', 'Please complete the payment for your recent visit.', 'alert');
