package com.hospital.services;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.DepartmentDAO;
import com.hospital.models.Appointment;
import com.hospital.models.Doctor;
import com.hospital.models.Department;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class AppointmentService {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    
    public Appointment bookAppointment(Appointment appointment) {
        if (appointment.getDoctorId() <= 0) throw new IllegalArgumentException("Please select a doctor");
        if (appointment.getAppointmentDate() == null) throw new IllegalArgumentException("Please select a date");
        if (appointment.getAppointmentTime() == null || appointment.getAppointmentTime().isEmpty()) {
            throw new IllegalArgumentException("Please select a time slot");
        }
        
        LocalDate appointmentDate = appointment.getAppointmentDate().toLocalDate();
        LocalDate today = LocalDate.now();
        if (appointmentDate.isBefore(today)) {
            throw new IllegalArgumentException("Cannot book appointments for past dates");
        }
        if (appointmentDate.isAfter(today.plusDays(30))) {
            throw new IllegalArgumentException("Cannot book more than 30 days in advance");
        }
        
        appointment.setStatus("pending");
        boolean success = appointmentDAO.create(appointment);
        if (!success) {
            throw new RuntimeException("Failed to book appointment. Please try again.");
        }
        return appointment;
    }
    
    public List<Appointment> getPatientAppointments(int patientId) {
        return appointmentDAO.findByPatient(patientId);
    }
    
    public List<Appointment> getDoctorAppointments(int doctorId) {
        return appointmentDAO.findByDoctor(doctorId);
    }
    
    public List<Appointment> getAllAppointments() {
        return appointmentDAO.findAll();
    }
    
    public boolean cancelAppointment(int appointmentId) {
        return appointmentDAO.updateStatus(appointmentId, "cancelled");
    }
    
    public boolean confirmAppointment(int appointmentId) {
        return appointmentDAO.updateStatus(appointmentId, "confirmed");
    }
    
    public boolean completeAppointment(int appointmentId) {
        return appointmentDAO.updateStatus(appointmentId, "completed");
    }
    
    public int getTodayCount() {
        return appointmentDAO.getTodayCount();
    }
    
    public int getTotalCount() {
        return appointmentDAO.getTotalCount();
    }
    
    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }
    
    public Doctor getDoctor(int doctorId) {
        return doctorDAO.findById(doctorId);
    }
    
    public List<Department> getAllDepartments() {
        return departmentDAO.findAll();
    }
    
    public Department getDepartment(int departmentId) {
        return departmentDAO.findById(departmentId);
    }
}
