package com.clinic.controller;

import com.clinic.dao.QueueDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.SQLException;

@WebServlet("/live-queue")
public class LiveQueueServlet extends HttpServlet {
    public void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
        HttpSession session =req.getSession(false);
        if(session == null || session.getAttribute("userEmail") == null){
            res.sendRedirect("login.html");
            return;
        }
        String email= (String) session.getAttribute("userEmail");
        try{
            req.setAttribute("items", new QueueDao().liveStatus(email));
        }catch(SQLException | ClassNotFoundException e){
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/live-queue.jsp").forward(req, res);
    }

}
