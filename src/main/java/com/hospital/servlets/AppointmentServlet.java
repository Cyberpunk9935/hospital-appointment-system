package com.hospital.servlets;

import com.hospital.services.AppointmentService;
import com.hospital.services.DoctorService;
import com.hospital.models.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/appointment/*")
public class AppointmentServlet extends HttpServlet {
    private AppointmentService appointmentService = new AppointmentService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.html");
            return;
        }
        
        String action = request.getPathInfo();
        if (action == null) action = "/list";
        
        switch (action) {
            case "/list":
                response.sendRedirect(request.getContextPath() + "/pages/patients.html");
                break;
            case "/book":
                response.sendRedirect(request.getContextPath() + "/pages/book-appointment.html");
                break;
            case "/cancel":
                cancelAppointment(request, response);
                break;
            case "/confirm":
                confirmAppointment(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/pages/patients.html");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.html");
            return;
        }
        
        String action = request.getPathInfo();
        if (action == null) action = "/";
        
        switch (action) {
            case "/book":
                bookAppointment(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/pages/book-appointment.html");
        }
    }
    
    private void bookAppointment(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = (User) request.getSession().getAttribute("user");
        
        Appointment apt = new Appointment();
        apt.setPatientId(user.getUserId());
        apt.setDoctorId(Integer.parseInt(request.getParameter("doctorId")));
        apt.setDepartmentId(Integer.parseInt(request.getParameter("departmentId")));
        apt.setAppointmentDate(java.sql.Date.valueOf(request.getParameter("appointmentDate")));
        apt.setAppointmentTime(request.getParameter("appointmentTime"));
        apt.setReason(request.getParameter("reason"));
        
        try {
            appointmentService.bookAppointment(apt);
            response.sendRedirect(request.getContextPath() + "/pages/book-appointment.html?success=" + java.net.URLEncoder.encode("Appointment booked successfully!", "UTF-8"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/pages/book-appointment.html?error=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }
    
    private void cancelAppointment(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int appointmentId = Integer.parseInt(request.getParameter("id"));
        appointmentService.cancelAppointment(appointmentId);
        response.sendRedirect(request.getContextPath() + "/pages/patients.html");
    }
    
    private void confirmAppointment(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int appointmentId = Integer.parseInt(request.getParameter("id"));
        appointmentService.confirmAppointment(appointmentId);
        response.sendRedirect(request.getContextPath() + "/pages/patients.html");
    }
}
