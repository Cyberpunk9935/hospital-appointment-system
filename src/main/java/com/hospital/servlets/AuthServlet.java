package com.hospital.servlets;

import com.hospital.services.AuthService;
import com.hospital.models.User;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/auth/*")
public class AuthServlet extends HttpServlet {
    private AuthService authService = new AuthService();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        if (action == null) action = "/";
        
        switch (action) {
            case "/login":
                handleLogin(request, response);
                break;
            case "/register":
                handleRegister(request, response);
                break;
            case "/logout":
                handleLogout(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/pages/login.html");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        if (action == null) action = "/";
        
        switch (action) {
            case "/logout":
                handleLogout(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/");
        }
    }
    
    private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        try {
            User user = authService.login(email, password);
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("role", user.getRole());
            session.setAttribute("userName", user.getFullName());
            
            switch (user.getRole()) {
                case "admin":
                    response.sendRedirect(request.getContextPath() + "/dashboard");
                    break;
                case "doctor":
                    response.sendRedirect(request.getContextPath() + "/dashboard");
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/dashboard");
            }
        } catch (Exception e) {
            HttpSession session = request.getSession();
            session.setAttribute("error", e.getMessage());
            session.setAttribute("email", email);
            response.sendRedirect(request.getContextPath() + "/pages/login.html?error=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }
    
    private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = new User();
        user.setFirstName(request.getParameter("firstName"));
        user.setLastName(request.getParameter("lastName"));
        user.setEmail(request.getParameter("email"));
        user.setPassword(request.getParameter("password"));
        user.setPhone(request.getParameter("phone"));
        user.setGender(request.getParameter("gender"));
        user.setBloodGroup(request.getParameter("bloodGroup"));
        user.setDateOfBirth(request.getParameter("dateOfBirth"));
        
        try {
            authService.register(user);
            response.sendRedirect(request.getContextPath() + "/pages/login.html?success=" + java.net.URLEncoder.encode("Registration successful! Please login.", "UTF-8"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/pages/register.html?error=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }
    
    private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/pages/login.html");
    }
}
