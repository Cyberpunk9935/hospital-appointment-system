package com.hospital.dao;

import com.hospital.models.Appointment;
import com.hospital.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    
    public boolean create(Appointment apt) {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, department_id, appointment_date, appointment_time, status, reason) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, apt.getPatientId());
            stmt.setInt(2, apt.getDoctorId());
            stmt.setInt(3, apt.getDepartmentId());
            stmt.setDate(4, apt.getAppointmentDate());
            stmt.setString(5, apt.getAppointmentTime());
            stmt.setString(6, apt.getStatus());
            stmt.setString(7, apt.getReason());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    
    public List<Appointment> findByPatient(int patientId) {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.*, CONCAT(u_doc.first_name, ' ', u_doc.last_name) as doctor_name, " +
                     "d.specialization as doctor_specialization, dep.name as department_name " +
                     "FROM appointments a JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "JOIN users u_doc ON d.user_id = u_doc.user_id " +
                     "LEFT JOIN departments dep ON a.department_id = dep.department_id " +
                     "WHERE a.patient_id = ? ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) list.add(mapAppointment(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Appointment> findByDoctor(int doctorId) {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.*, CONCAT(u_pat.first_name, ' ', u_pat.last_name) as patient_name, " +
                     "u_pat.email as patient_email, u_pat.phone as patient_phone, dep.name as department_name " +
                     "FROM appointments a JOIN users u_pat ON a.patient_id = u_pat.user_id " +
                     "LEFT JOIN departments dep ON a.department_id = dep.department_id " +
                     "WHERE a.doctor_id = ? ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) list.add(mapAppointment(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Appointment> findAll() {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.*, CONCAT(u_pat.first_name, ' ', u_pat.last_name) as patient_name, " +
                     "CONCAT(u_doc.first_name, ' ', u_doc.last_name) as doctor_name, " +
                     "dep.name as department_name, d.specialization as doctor_specialization " +
                     "FROM appointments a JOIN users u_pat ON a.patient_id = u_pat.user_id " +
                     "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "JOIN users u_doc ON d.user_id = u_doc.user_id " +
                     "LEFT JOIN departments dep ON a.department_id = dep.department_id " +
                     "ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapAppointment(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public boolean updateStatus(int appointmentId, String status) {
        String sql = "UPDATE appointments SET status = ?, updated_at = NOW() WHERE appointment_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, appointmentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    
    public int getTodayCount() {
        String sql = "SELECT COUNT(*) FROM appointments WHERE appointment_date = CURDATE()";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM appointments";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    private Appointment mapAppointment(ResultSet rs) throws SQLException {
        Appointment apt = new Appointment();
        apt.setAppointmentId(rs.getInt("appointment_id"));
        apt.setPatientId(rs.getInt("patient_id"));
        apt.setDoctorId(rs.getInt("doctor_id"));
        apt.setDepartmentId(rs.getInt("department_id"));
        apt.setAppointmentDate(rs.getDate("appointment_date"));
        apt.setAppointmentTime(rs.getString("appointment_time"));
        apt.setStatus(rs.getString("status"));
        apt.setReason(rs.getString("reason"));
        apt.setCreatedAt(rs.getTimestamp("created_at"));
        try { apt.setPatientName(rs.getString("patient_name")); } catch (SQLException e) {}
        try { apt.setDoctorName(rs.getString("doctor_name")); } catch (SQLException e) {}
        try { apt.setDepartmentName(rs.getString("department_name")); } catch (SQLException e) {}
        try { apt.setDoctorSpecialization(rs.getString("doctor_specialization")); } catch (SQLException e) {}
        return apt;
    }
}
