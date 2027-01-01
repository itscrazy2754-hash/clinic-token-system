package com.clinic.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException{
        HttpSession session=req.getSession(false);
        if(session == null || session.getAttribute("userName") == null){
            res.sendRedirect("login.html");
            return;
        }
        res.setHeader("Cache-Control","no-store");
        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, res);
    }
}
