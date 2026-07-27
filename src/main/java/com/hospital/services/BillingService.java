package com.hospital.services;

import com.hospital.dao.BillDAO;
import com.hospital.models.Bill;
import java.util.List;

public class BillingService {
    private BillDAO billDAO = new BillDAO();
    
    public Bill createBill(Bill bill) {
        double subtotal = bill.getConsultationFee() + bill.getTestCharges() + bill.getMedicineCharges() + bill.getOtherCharges();
        double tax = subtotal * 0.10;
        double total = subtotal + tax;
        double finalAmount = total - bill.getDiscount();
        
        bill.setTotalAmount(total);
        bill.setTax(tax);
        bill.setFinalAmount(finalAmount);
        
        if (billDAO.create(bill)) {
            return bill;
        }
        throw new RuntimeException("Failed to create bill");
    }
    
    public List<Bill> getAllBills() {
        return billDAO.findAll();
    }
    
    public double getTotalCollected() {
        return billDAO.getTotalCollected();
    }
    
    public double getTotalPending() {
        return billDAO.getTotalPending();
    }
    
    public int getTotalInvoices() {
        return billDAO.getTotalInvoices();
    }
}
