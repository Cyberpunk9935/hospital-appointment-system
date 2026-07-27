package com.hospital.dao;

import com.hospital.models.Doctor;
import com.hospital.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    
    public List<Doctor> findAll() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT d.*, CONCAT(u.first_name, ' ', u.last_name) as doctor_name, " +
                     "u.email, u.phone, u.profile_image, dep.name as department_name " +
                     "FROM doctors d JOIN users u ON d.user_id = u.user_id " +
                     "LEFT JOIN departments dep ON d.department_id = dep.department_id " +
                     "WHERE u.is_active = TRUE ORDER BY d.rating DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapDoctor(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public Doctor findById(int doctorId) {
        String sql = "SELECT d.*, CONCAT(u.first_name, ' ', u.last_name) as doctor_name, " +
                     "u.email, u.phone, u.profile_image, dep.name as department_name " +
                     "FROM doctors d JOIN users u ON d.user_id = u.user_id " +
                     "LEFT JOIN departments dep ON d.department_id = dep.department_id " +
                     "WHERE d.doctor_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapDoctor(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    
    public Doctor findByUserId(int userId) {
        String sql = "SELECT d.*, CONCAT(u.first_name, ' ', u.last_name) as doctor_name, " +
                     "u.email, u.phone, dep.name as department_name " +
                     "FROM doctors d JOIN users u ON d.user_id = u.user_id " +
                     "LEFT JOIN departments dep ON d.department_id = dep.department_id " +
                     "WHERE d.user_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapDoctor(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    
    public List<Doctor> findByDepartment(int departmentId) {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT d.*, CONCAT(u.first_name, ' ', u.last_name) as doctor_name, " +
                     "u.email, u.phone, dep.name as department_name " +
                     "FROM doctors d JOIN users u ON d.user_id = u.user_id " +
                     "LEFT JOIN departments dep ON d.department_id = dep.department_id " +
                     "WHERE d.department_id = ? AND d.is_available = TRUE";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, departmentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) list.add(mapDoctor(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public boolean create(Doctor doctor) {
        String sql = "INSERT INTO doctors (user_id, department_id, specialization, qualification, experience_years, consultation_fee, available_days, available_time_start, available_time_end) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, doctor.getUserId());
            stmt.setInt(2, doctor.getDepartmentId());
            stmt.setString(3, doctor.getSpecialization());
            stmt.setString(4, doctor.getQualification());
            stmt.setInt(5, doctor.getExperienceYears());
            stmt.setDouble(6, doctor.getConsultationFee());
            stmt.setString(7, doctor.getAvailableDays());
            stmt.setString(8, doctor.getAvailableTimeStart());
            stmt.setString(9, doctor.getAvailableTimeEnd());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    
    public boolean update(Doctor doctor) {
        String sql = "UPDATE doctors SET department_id=?, specialization=?, qualification=?, experience_years=?, consultation_fee=?, available_days=?, available_time_start=?, available_time_end=?, is_available=? WHERE doctor_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, doctor.getDepartmentId());
            stmt.setString(2, doctor.getSpecialization());
            stmt.setString(3, doctor.getQualification());
            stmt.setInt(4, doctor.getExperienceYears());
            stmt.setDouble(5, doctor.getConsultationFee());
            stmt.setString(6, doctor.getAvailableDays());
            stmt.setString(7, doctor.getAvailableTimeStart());
            stmt.setString(8, doctor.getAvailableTimeEnd());
            stmt.setBoolean(9, doctor.isAvailable());
            stmt.setInt(10, doctor.getDoctorId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM doctors d JOIN users u ON d.user_id = u.user_id WHERE u.is_active = TRUE";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    private Doctor mapDoctor(ResultSet rs) throws SQLException {
        Doctor doc = new Doctor();
        doc.setDoctorId(rs.getInt("doctor_id"));
        doc.setUserId(rs.getInt("user_id"));
        doc.setDepartmentId(rs.getInt("department_id"));
        doc.setSpecialization(rs.getString("specialization"));
        doc.setQualification(rs.getString("qualification"));
        doc.setExperienceYears(rs.getInt("experience_years"));
        doc.setConsultationFee(rs.getDouble("consultation_fee"));
        doc.setRating(rs.getDouble("rating"));
        doc.setAvailableDays(rs.getString("available_days"));
        doc.setAvailableTimeStart(rs.getString("available_time_start"));
        doc.setAvailableTimeEnd(rs.getString("available_time_end"));
        doc.setAvailable(rs.getBoolean("is_available"));
        try { doc.setDoctorName(rs.getString("doctor_name")); } catch (SQLException e) {}
        try { doc.setEmail(rs.getString("email")); } catch (SQLException e) {}
        try { doc.setPhone(rs.getString("phone")); } catch (SQLException e) {}
        try { doc.setDepartmentName(rs.getString("department_name")); } catch (SQLException e) {}
        try { doc.setProfileImage(rs.getString("profile_image")); } catch (SQLException e) {}
        return doc;
    }
}
