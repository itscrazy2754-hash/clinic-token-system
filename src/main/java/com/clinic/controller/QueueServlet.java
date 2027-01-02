package com.clinic.controller;
import com.clinic.dao.QueueDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/queue")

public class QueueServlet extends HttpServlet {
    
    private boolean isStaff(HttpServletRequest req){
        HttpSession session = req.getSession(false);
        return session != null && "STAFF".equals(session.getAttribute("role"));
    }

    @Override

    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        if(!isStaff(req)){
            res.sendError(403);
            return;
        }
        try{
            req.setAttribute("queue", new QueueDao().today());
        }catch(SQLException | ClassNotFoundException e){
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/queue.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        if(!isStaff(req)){
            res.sendError(403);
            return;
        }
        try{
            new QueueDao().advance(Integer.parseInt(req.getParameter("id")), req.getParameter("status"));
        }catch(SQLException | ClassNotFoundException e){
            throw new ServletException(e);
        }

        res.sendRedirect("queue");

    }
}
