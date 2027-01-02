package com.clinic.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns = {"/dashboard","/doctors","/book","/my-appointments","/live-queue","/cancel","/queue"})

public class AuthFilter extends HttpFilter{
    @Override
    protected void doFilter(HttpServletRequest req,HttpServletResponse res,FilterChain chain) throws IOException,ServletException{
        HttpSession session = req.getSession(false);

         if (session == null || session.getAttribute("userEmail") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }
        String path = req.getServletPath();        
        String role = (String) session.getAttribute("role");

        boolean allowed;
        if (path.equals("/dashboard")) {
            allowed = true;                             
        } else if (path.equals("/queue")) {
            allowed = "STAFF".equals(role); 
        } else {
            allowed = "PATIENT".equals(role);     
        }

        if (!allowed) {
            res.sendError(403);                          
            return;
        }

        res.setHeader("Cache-Control", "no-store");  
        chain.doFilter(req, res); 
    }
}
