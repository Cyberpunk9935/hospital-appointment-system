package com.hospital.services;

import com.hospital.dao.DoctorDAO;
import com.hospital.dao.DepartmentDAO;
import com.hospital.models.Doctor;
import com.hospital.models.Department;
import java.util.List;

public class DoctorService {
    private DoctorDAO doctorDAO = new DoctorDAO();
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    
    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }
    
    public Doctor getDoctor(int doctorId) {
        return doctorDAO.findById(doctorId);
    }
    
    public List<Doctor> getDoctorsByDepartment(int departmentId) {
        return doctorDAO.findByDepartment(departmentId);
    }
    
    public boolean addDoctor(Doctor doctor) {
        return doctorDAO.create(doctor);
    }
    
    public boolean updateDoctor(Doctor doctor) {
        return doctorDAO.update(doctor);
    }
    
    public int getTotalDoctors() {
        return doctorDAO.getTotalCount();
    }
    
    public List<Department> getAllDepartments() {
        return departmentDAO.findAll();
    }
}
