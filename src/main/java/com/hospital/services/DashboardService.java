package com.hospital.services;

import com.hospital.dao.UserDAO;
import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.BillDAO;
import com.hospital.dao.DoctorDAO;
import java.util.HashMap;
import java.util.Map;

public class DashboardService {
    private UserDAO userDAO = new UserDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private BillDAO billDAO = new BillDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
    
    public Map<String, Object> getAdminStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPatients", userDAO.getTotalPatients());
        stats.put("totalDoctors", doctorDAO.getTotalCount());
        stats.put("todayAppointments", appointmentDAO.getTodayCount());
        stats.put("totalAppointments", appointmentDAO.getTotalCount());
        stats.put("totalCollected", billDAO.getTotalCollected());
        stats.put("totalPending", billDAO.getTotalPending());
        stats.put("totalRevenue", billDAO.getTotalCollected() + billDAO.getTotalPending());
        return stats;
    }
    
    public Map<String, Object> getPatientStats(int patientId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("upcomingAppointments", appointmentDAO.findByPatient(patientId).size());
        return stats;
    }
    
    public Map<String, Object> getDoctorStats(int doctorId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("todayAppointments", appointmentDAO.getTodayCount());
        return stats;
    }
}
