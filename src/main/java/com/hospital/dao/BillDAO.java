package com.hospital.dao;

import com.hospital.models.Bill;
import com.hospital.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {
    
    public boolean create(Bill bill) {
        String sql = "INSERT INTO billing (patient_id, appointment_id, consultation_fee, test_charges, medicine_charges, other_charges, tax, total_amount, discount, final_amount, payment_status, payment_method) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bill.getPatientId());
            stmt.setInt(2, bill.getAppointmentId());
            stmt.setDouble(3, bill.getConsultationFee());
            stmt.setDouble(4, bill.getTestCharges());
            stmt.setDouble(5, bill.getMedicineCharges());
            stmt.setDouble(6, bill.getOtherCharges());
            stmt.setDouble(7, bill.getTax());
            stmt.setDouble(8, bill.getTotalAmount());
            stmt.setDouble(9, bill.getDiscount());
            stmt.setDouble(10, bill.getFinalAmount());
            stmt.setString(11, bill.getPaymentStatus());
            stmt.setString(12, bill.getPaymentMethod());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    
    public List<Bill> findAll() {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT b.*, CONCAT(u.first_name, ' ', u.last_name) as patient_name " +
                     "FROM billing b JOIN users u ON b.patient_id = u.user_id ORDER BY b.bill_date DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapBill(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Bill> findByPatient(int patientId) {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT b.*, CONCAT(u.first_name, ' ', u.last_name) as patient_name " +
                     "FROM billing b JOIN users u ON b.patient_id = u.user_id " +
                     "WHERE b.patient_id = ? ORDER BY b.bill_date DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) list.add(mapBill(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public double getTotalCollected() {
        String sql = "SELECT COALESCE(SUM(final_amount), 0) FROM billing WHERE payment_status = 'paid'";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    public double getTotalPending() {
        String sql = "SELECT COALESCE(SUM(final_amount), 0) FROM billing WHERE payment_status = 'pending'";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    public int getTotalInvoices() {
        String sql = "SELECT COUNT(*) FROM billing";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    private Bill mapBill(ResultSet rs) throws SQLException {
        Bill bill = new Bill();
        bill.setBillId(rs.getInt("bill_id"));
        bill.setPatientId(rs.getInt("patient_id"));
        bill.setAppointmentId(rs.getInt("appointment_id"));
        bill.setConsultationFee(rs.getDouble("consultation_fee"));
        bill.setTestCharges(rs.getDouble("test_charges"));
        bill.setMedicineCharges(rs.getDouble("medicine_charges"));
        bill.setOtherCharges(rs.getDouble("other_charges"));
        bill.setTax(rs.getDouble("tax"));
        bill.setTotalAmount(rs.getDouble("total_amount"));
        bill.setDiscount(rs.getDouble("discount"));
        bill.setFinalAmount(rs.getDouble("final_amount"));
        bill.setPaymentStatus(rs.getString("payment_status"));
        bill.setPaymentMethod(rs.getString("payment_method"));
        bill.setBillDate(rs.getDate("bill_date"));
        try { bill.setPatientName(rs.getString("patient_name")); } catch (SQLException e) {}
        return bill;
    }
}
