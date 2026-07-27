# Hospital Appointment & Patient Management System

A full-stack web application for managing hospital appointments, patients, doctors, billing, and medical records. Built with **Java Servlets**, **JDBC**, **MySQL**, and a premium **Bootstrap 5** healthcare UI.

---

## Live Demo

> Deploy locally in under 5 minutes (see [Quick Start](#quick-start))

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Quick Start](#quick-start)
- [Default Credentials](#default-credentials)
- [Pages](#pages)
- [API Endpoints](#api-endpoints)
- [Validation Rules](#validation-rules)
- [Screenshots](#screenshots)
- [Future Improvements](#future-improvements)
- [License](#license)

---

## Features

### Authentication & Authorization
- Login / Register with form validation
- Role-based access: **Patient**, **Doctor**, **Admin**
- Session management with automatic redirects
- Logout with session invalidation

### Patient Module
- Book appointments with doctor selection (15 doctors across 8 departments)
- 4-step appointment wizard (Select Doctor > Date & Time > Details > Confirm)
- View appointment history and status
- Access medical records and prescriptions

### Doctor Module
- View today's appointments and schedule
- Patient queue management
- Confirm / cancel appointments
- Access patient medical history

### Admin Module
- Dashboard with real-time statistics (total patients, doctors, appointments, revenue)
- Manage all appointments with status filters
- Full CRUD for patients, doctors, departments
- Billing management and revenue reports
- System settings

### UI/UX
- Premium healthcare SaaS design with **Poppins** + **Inter** fonts
- Font Awesome 6.4 icons
- Responsive layout (mobile, tablet, desktop)
- Toast notifications, modals, loading spinners
- Dark mode support
- Shake animations for validation errors
- Password strength meter with visual feedback
- Animated stats counters on dashboards

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **Frontend** | HTML5, CSS3, JavaScript, Bootstrap 5, Font Awesome 6.4 |
| **Backend** | Java (Servlets 4.0.1, JSTL) |
| **Database** | MySQL 8.0 |
| **Connectivity** | JDBC (MySQL Connector 8.0.33) |
| **Build Tool** | Apache Maven 3.9.16 |
| **Server** | Apache Tomcat 9.0.120 |
| **Java Version** | JDK 26 (compatible with 11+) |

---

## Architecture

```
┌──────────────────────────────────────────────────┐
│                   CLIENT (Browser)                │
│            HTML5 / CSS3 / JavaScript / Bootstrap  │
└──────────────────────┬───────────────────────────┘
                       │ HTTP Requests
┌──────────────────────▼───────────────────────────┐
│                SERVLET LAYER                      │
│    AuthServlet  DashboardServlet  AppointmentServlet│
│         /auth/*        /dashboard      /appointment/*│
└──────────────────────┬───────────────────────────┘
                       │
┌──────────────────────▼───────────────────────────┐
│                SERVICE LAYER                      │
│  AuthService  AppointmentService  DoctorService   │
│  PatientService  BillingService  DashboardService  │
└──────────────────────┬───────────────────────────┘
                       │
┌──────────────────────▼───────────────────────────┐
│                  DAO LAYER                        │
│    UserDAO  DoctorDAO  AppointmentDAO  BillDAO    │
│                  DepartmentDAO                    │
└──────────────────────┬───────────────────────────┘
                       │ JDBC
┌──────────────────────▼───────────────────────────┐
│              MySQL Database (hospital_db)          │
│    9 tables with sample data and foreign keys     │
└──────────────────────────────────────────────────┘
```

**Design Pattern:** Layered Architecture (Presentation → Controller → Service → Data Access → Database)

---

## Project Structure

```
hospital-appointment-system/
├── database/
│   ├── schema.sql              # Full DB schema + seed data
│   └── more_doctors.sql        # 10 additional doctors
├── src/
│   └── main/
│       ├── java/com/hospital/
│       │   ├── dao/            # Data Access Objects (5 files)
│       │   │   ├── AppointmentDAO.java
│       │   │   ├── BillDAO.java
│       │   │   ├── DepartmentDAO.java
│       │   │   ├── DoctorDAO.java
│       │   │   └── UserDAO.java
│       │   ├── models/         # POJOs (6 files)
│       │   │   ├── User.java
│       │   │   ├── Doctor.java
│       │   │   ├── Appointment.java
│       │   │   ├── MedicalRecord.java
│       │   │   ├── Bill.java
│       │   │   └── Department.java
│       │   ├── services/       # Business Logic (6 files)
│       │   │   ├── AuthService.java
│       │   │   ├── AppointmentService.java
│       │   │   ├── PatientService.java
│       │   │   ├── DoctorService.java
│       │   │   ├── BillingService.java
│       │   │   └── DashboardService.java
│       │   ├── servlets/       # Controllers (3 files)
│       │   │   ├── AuthServlet.java
│       │   │   ├── DashboardServlet.java
│       │   │   └── AppointmentServlet.java
│       │   └── util/
│       │       └── DatabaseUtil.java
│       └── webapp/
│           ├── css/styles.css  # 1500+ lines of premium CSS
│           ├── js/main.js      # Wizard, toasts, modals, dark mode
│           ├── index.html      # Landing page
│           ├── images/
│           ├── pages/          # 17 HTML pages
│           │   ├── login.html
│           │   ├── register.html
│           │   ├── forgot-password.html
│           │   ├── admin-dashboard.html
│           │   ├── patient-dashboard.html
│           │   ├── doctor-dashboard.html
│           │   ├── doctors.html
│           │   ├── departments.html
│           │   ├── book-appointment.html
│           │   ├── patients.html
│           │   ├── medical-records.html
│           │   ├── billing.html
│           │   ├── reports.html
│           │   ├── settings.html
│           │   ├── 404.html
│           │   └── 500.html
│           └── WEB-INF/
│               └── web.xml
├── pom.xml                     # Maven configuration
└── .gitignore
```

---

## Database Schema

### Tables (9 total)

| Table | Description | Key Columns |
|-------|------------|-------------|
| `users` | All users (patients, doctors, admin) | user_id, email, password, role, first_name, last_name |
| `doctors` | Doctor profiles with specializations | doctor_id, user_id, department_id, specialization, qualification |
| `departments` | Hospital departments | department_id, name, description, head_doctor_id |
| `appointments` | All appointments | appointment_id, patient_id, doctor_id, date, time, status |
| `billing` | Payment records | bill_id, appointment_id, patient_id, amount, payment_status |
| `medical_records` | Patient diagnoses & notes | record_id, patient_id, doctor_id, diagnosis, treatment |
| `prescriptions` | Medication records | prescription_id, record_id, medication, dosage, frequency |
| `notifications` | System notifications | notification_id, user_id, title, message, is_read |
| `settings` | System configuration | setting_key, setting_value |

### Sample Data
- **1 Admin** user
- **15 Doctors** across 8 departments
- **5 Patient** users
- Sample appointments, billing records, and medical records

---

## Quick Start

### Prerequisites

1. **Java JDK 11+** (tested with JDK 26)
2. **Apache Maven 3.6+**
3. **MySQL 8.0+**
4. **Apache Tomcat 9.0+**

### Step 1: Clone the Repository

```bash
git clone https://github.com/Cyberpunk9935/hospital-appointment-system.git
cd hospital-appointment-system
```

### Step 2: Set Up the Database

Open MySQL and run:

```sql
CREATE DATABASE hospital_db;
USE hospital_db;
SOURCE database/schema.sql;
SOURCE database/more_doctors.sql;
```

Or paste the contents of both SQL files directly into MySQL Workbench / CLI.

### Step 3: Configure Database Credentials

Edit `src/main/java/com/hospital/util/DatabaseUtil.java` and update:

```java
private static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";
```

### Step 4: Build the Project

```bash
mvn clean package
```

### Step 5: Deploy to Tomcat

Copy the WAR file to Tomcat's `webapps/` directory:

```bash
copy target\hospital-system.war C:\apache-tomcat-9.0.120\webapps\
```

### Step 6: Start Tomcat

```bash
# Windows
C:\apache-tomcat-9.0.120\bin\startup.bat

# Linux/Mac
./apache-tomcat-9.0.120/bin/startup.sh
```

### Step 7: Open in Browser

```
http://localhost:8080/hospital-system/
```

---

## Default Credentials

| Role | Email | Password |
|------|-------|----------|
| **Admin** | `admin@hospital.com` | `admin123` |
| **Patient** | `patient@hospital.com` | `patient123` |
| **Doctor** | `doctor@hospital.com` | `doctor123` |

> Register new patients through the `/register` page.

---

## Pages

| Page | URL | Description |
|------|-----|-------------|
| Landing Page | `/` | Marketing homepage with features & CTA |
| Login | `/pages/login.html` | Email + password login with validation |
| Register | `/pages/register.html` | New patient registration with full validation |
| Forgot Password | `/pages/forgot-password.html` | Password recovery page |
| Admin Dashboard | `/pages/admin-dashboard.html` | Stats cards, charts, recent activity |
| Patient Dashboard | `/pages/patient-dashboard.html` | Upcoming appointments, quick actions |
| Doctor Dashboard | `/pages/doctor-dashboard.html` | Today's schedule, patient queue |
| Doctors | `/pages/doctors.html` | 15 clickable doctor cards → book appointment |
| Departments | `/pages/departments.html` | 8 department cards with stats |
| Book Appointment | `/pages/book-appointment.html` | 4-step wizard booking flow |
| Patients | `/pages/patients.html` | Patient list management |
| Medical Records | `/pages/medical-records.html` | View / add medical records |
| Billing | `/pages/billing.html` | Invoice list and payment tracking |
| Reports | `/pages/reports.html` | Analytics and reports dashboard |
| Settings | `/pages/settings.html` | System configuration |
| 404 Error | `/pages/404.html` | Page not found |
| 500 Error | `/pages/500.html` | Server error |

---

## API Endpoints

### Authentication (`/auth/*`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/auth/login` | Login with email + password |
| `POST` | `/auth/register` | Register new patient |
| `GET` | `/auth/logout` | Logout and invalidate session |

### Dashboard (`/dashboard`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/dashboard` | Redirects to role-based dashboard |

### Appointments (`/appointment/*`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/appointment/list` | List all appointments |
| `GET` | `/appointment/book` | Show booking form |
| `POST` | `/appointment/book` | Submit new appointment |
| `GET` | `/appointment/cancel?id=X` | Cancel appointment |
| `GET` | `/appointment/confirm?id=X` | Confirm appointment |

---

## Validation Rules

### Registration
- First name, last name, email — **required**
- Email must match format: `user@domain.com`
- Password — **minimum 6 characters** with strength indicator
- Confirm password — must match
- Date of birth — **cannot be in the future**
- Phone — **required**

### Login
- Email — **required**, valid format
- Password — **required**

### Book Appointment
- Doctor — **required** (pre-selected from doctor cards)
- Department — **required** (auto-filled from doctor selection)
- Date — **must be today or later**, max 30 days ahead
- Time — **required** (slot selection)
- Reason — **optional**

### UI Feedback
- Shake animation on invalid fields
- Real-time password strength meter
- Toast notifications for success/error
- Loading spinners on form submission

---

## Screenshots

> Open `http://localhost:8080/hospital-system/` to see the full UI.

**Landing Page** — Premium hero section with gradient background
**Login** — Clean form with validation and error shake
**Dashboard** — Animated stat cards, recent activity, charts
**Doctors** — 15 clickable cards with specialties
**Book Appointment** — 4-step wizard with progress indicator

---

## Future Improvements

- [ ] Convert static HTML to JSP for dynamic server-side rendering
- [ ] Add REST API with JSON responses (Gson already included)
- [ ] Implement real-time notifications with WebSocket
- [ ] Add PDF report generation for billing
- [ ] Email notifications for appointment confirmations
- [ ] Doctor availability scheduling (time slots per day)
- [ ] Search and filter across all listing pages
- [ ] Pagination for large datasets
- [ ] Profile upload with image storage
- [ ] Unit and integration tests (JUnit + Mockito)
- [ ] Docker containerization for MySQL + Tomcat
- [ ] CI/CD pipeline with GitHub Actions

---

## License

This project is for educational purposes. Feel free to use and modify.

---

**Built with care for healthcare management.**
