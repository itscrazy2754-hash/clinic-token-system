package com.clinic.controller;

import com.clinic.dao.DoctorDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.SQLException;

@WebServlet("/doctors")
public class DoctorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
        HttpSession session=req.getSession(false);
        if(session ==null || session.getAttribute("userName")==null){
            res.sendRedirect("login.html");
            return;
        }

        try{
            req.setAttribute("doctors",new DoctorDao().findAll());
        }catch(SQLException | ClassNotFoundException e){
            throw new ServletException(e);
        }
         req.getRequestDispatcher("/WEB-INF/views/doctors.jsp").forward(req, res);
    }
}
