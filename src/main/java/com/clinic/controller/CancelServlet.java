package com.clinic.controller;
import com.clinic.dao.AppointmentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.SQLException;

@WebServlet("/cancel")

public class CancelServlet extends HttpServlet {
        @Override
        protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
            HttpSession session = req.getSession(false);
            if(session == null || session.getAttribute("userEmail") == null){
                res.sendRedirect("login.html");
                return;
            }
            try{
                new AppointmentDao().cancel(Integer.parseInt(req.getParameter("id")),(String) session.getAttribute("userEmail"));
            }catch(SQLException | ClassNotFoundException e){
                throw new ServletException(e);
            }
            res.sendRedirect("my-appointments");
        }
}
