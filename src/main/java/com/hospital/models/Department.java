package com.hospital.models;

public class Department {
    private int departmentId;
    private String name;
    private String description;
    private String icon;
    private int headDoctorId;
    private boolean active;
    
    public Department() {}
    
    // Getters and Setters
    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    
    public int getHeadDoctorId() { return headDoctorId; }
    public void setHeadDoctorId(int headDoctorId) { this.headDoctorId = headDoctorId; }
    
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
