package com.clinic.controller;

import com.clinic.dao.UserDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
        res.setContentType("text/plain;charset=UTF-8");
        String email=req.getParameter("email");
        String password=req.getParameter("password");
        if(email == null || password == null){
            res.sendError(400,"Invalid input");
            return;
        }
        try{
            String name=new UserDao().checkLogin(email, password);
            if (name == null) {
            res.sendRedirect("login.html#error");  // back to login, showing the error
            return;
        }
            req.getSession().setAttribute("userName", name);
            req.getSession().setAttribute("userEmail", email);
            req.getSession().setAttribute("role", new UserDao().findRole(email));
            req.changeSessionId();
            res.sendRedirect("dashboard");
        }catch(SQLException | ClassNotFoundException e){
            log("Login failed",e);
            res.getWriter().println("Something went wrong.Try again");
        }
    }
}
