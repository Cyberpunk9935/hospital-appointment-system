package com.hospital.services;

import com.hospital.dao.UserDAO;
import com.hospital.models.User;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class AuthService {
    private UserDAO userDAO = new UserDAO();
    
    public User login(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }
        User user = userDAO.findByEmail(email.trim().toLowerCase());
        if (user == null) {
            throw new IllegalArgumentException("No account found with this email");
        }
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Incorrect password");
        }
        if (!user.isActive()) {
            throw new IllegalArgumentException("Account is deactivated. Contact admin.");
        }
        return user;
    }
    
    public User register(User user) {
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("Last name is required");
        }
        if (userDAO.emailExists(user.getEmail().trim().toLowerCase())) {
            throw new IllegalArgumentException("Email already registered");
        }
        user.setEmail(user.getEmail().trim().toLowerCase());
        user.setRole("patient");
        boolean success = userDAO.register(user);
        if (!success) {
            throw new RuntimeException("Registration failed. Please try again.");
        }
        return userDAO.findByEmail(user.getEmail());
    }
    
    public boolean updateProfile(User user) {
        return userDAO.update(user);
    }
    
    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        User user = userDAO.findById(userId);
        if (user == null) throw new IllegalArgumentException("User not found");
        if (!user.getPassword().equals(oldPassword)) throw new IllegalArgumentException("Current password is incorrect");
        if (newPassword == null || newPassword.length() < 6) throw new IllegalArgumentException("New password must be at least 6 characters");
        return userDAO.updatePassword(userId, newPassword);
    }
    
    public User findById(int userId) {
        return userDAO.findById(userId);
    }
}
