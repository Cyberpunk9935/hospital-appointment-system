package com.hospital.services;

import com.hospital.dao.UserDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.BillDAO;
import com.hospital.models.User;
import com.hospital.models.Doctor;
import java.util.List;

public class PatientService {
    private UserDAO userDAO = new UserDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    
    public List<User> getAllPatients() {
        return userDAO.findAllByRole("patient");
    }
    
    public User getPatient(int userId) {
        return userDAO.findById(userId);
    }
    
    public boolean addPatient(User patient) {
        patient.setRole("patient");
        if (userDAO.emailExists(patient.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        return userDAO.register(patient);
    }
    
    public boolean updatePatient(User patient) {
        return userDAO.update(patient);
    }
    
    public boolean deletePatient(int userId) {
        return userDAO.delete(userId);
    }
    
    public int getTotalPatients() {
        return userDAO.getTotalPatients();
    }
    
    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }
    
    public Doctor getDoctor(int doctorId) {
        return doctorDAO.findById(doctorId);
    }
}
