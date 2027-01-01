package com.clinic.controller;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.clinic.dao.UserDao;
import java.sql.*;

@WebServlet("/register")

public class RegisterServlet extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
        req.setCharacterEncoding("UTF-8");
        String name=req.getParameter("name");
        String email=req.getParameter("email");
        String phone=req.getParameter("phone");
        String password=req.getParameter("password");

        if(name == null || name.isBlank()
            || email == null || email.isBlank()
            || phone == null || !phone.matches("[0-9]{10}")
            || password ==null || password.length()<8){
                res.sendError(400,"Invalid input");
                return;
            } 
        
        res.setContentType("text/plain;charset=UTF-8");
        try {
            new UserDao().save(name, email, phone, password);
            res.getWriter().println("Registration successful: " + name);
        } catch (SQLIntegrityConstraintViolationException e) {
            res.getWriter().println("This email is already registered");
        } catch (SQLException | ClassNotFoundException e) {
            log("Registration failed", e);
            res.getWriter().println("Something went wrong. Try again.");
        }
    }
}

