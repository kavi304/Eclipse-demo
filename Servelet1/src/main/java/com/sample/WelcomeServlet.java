package com.sample;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet
{
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException 
    {
        res.setContentType("text/html");
        String user = (String) req.getAttribute("username");
        res.getWriter().println("<h2>Welcome, " + user + "!</h2>");
    }

    // also handle GET just in case
//    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException 
//    {
//        doPost(req, res);
//    } 
}
