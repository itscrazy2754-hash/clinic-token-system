package com.clinic.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.SQLException;

import com.clinic.dao.AppointmentDao;

@WebServlet("/my-appointments")

public class MyAppointmentServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException{
        HttpSession session = req.getSession(false);
        if(session == null || session.getAttribute("userEmail")==null){
            res.sendRedirect("login.html");
            return;
        }
        String email=(String) session.getAttribute("userEmail");
        try{
            req.setAttribute("appointments", new AppointmentDao().findByEmail(email));
        }catch(SQLException | ClassNotFoundException e){
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/my-appointments.jsp").forward(req, res);
    }
}
