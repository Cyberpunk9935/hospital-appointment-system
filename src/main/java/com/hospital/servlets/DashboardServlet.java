package com.hospital.servlets;

import com.hospital.services.*;
import com.hospital.models.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.html");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        String role = user.getRole();
        
        switch (role) {
            case "admin":
                response.sendRedirect(request.getContextPath() + "/pages/admin-dashboard.html");
                break;
            case "doctor":
                response.sendRedirect(request.getContextPath() + "/pages/doctor-dashboard.html");
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/pages/patient-dashboard.html");
                break;
        }
    }
}
