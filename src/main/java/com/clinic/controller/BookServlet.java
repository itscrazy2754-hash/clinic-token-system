package com.clinic.controller;

import com.clinic.dao.AppointmentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.time.*;

@WebServlet("/book")

public class BookServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
        String doctorId = req.getParameter("doctorId");
        String date = req.getParameter("date");   
        if (doctorId != null && date != null) {
            try {
                req.setAttribute("slots", new AppointmentDao().freeSlots(
                    Integer.parseInt(doctorId), LocalDate.parse(date)));
                }catch (SQLException | ClassNotFoundException e) {
                        throw new ServletException(e);
                } catch (RuntimeException e) {
             req.setAttribute("message", "Invalid input");
    }
}
        
        req.getRequestDispatcher("/WEB-INF/views/book.jsp").forward(req,res);
    }

    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        HttpSession session= req.getSession(false);
        if(session == null || session.getAttribute("userEmail") == null){
            res.sendRedirect("login.html");
            return;
        }
        try{
            int doctorId=Integer.parseInt(req.getParameter("doctorId"));
            LocalDate date= LocalDate.parse(req.getParameter("date"));
            LocalTime time= LocalTime.parse(req.getParameter("time"));

            int token=-1;
            if(LocalDateTime.of(date,time).isAfter(LocalDateTime.now())){
                token = new AppointmentDao().book(doctorId, (String) session.getAttribute("userEmail"), date, time);
            }

            if(token != -1){
                res.sendRedirect("book?token="+token);
                return;
            }
            req.setAttribute("message", "Choose a future time that matches the doctor's slots");
        }catch(SQLIntegrityConstraintViolationException e){
            req.setAttribute("message", "The slot is already booked");
        }catch(SQLException | ClassNotFoundException e){
            throw new ServletException();
        }catch(RuntimeException e){
            req.setAttribute("message", "Invalid Input");
        }
        req.getRequestDispatcher("/WEB-INF/views/book.jsp").forward(req, res);
    }
    
}
