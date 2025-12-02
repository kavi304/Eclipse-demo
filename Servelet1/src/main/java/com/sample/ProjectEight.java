package com.sample;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/sayhi")
public class ProjectEight extends HttpServlet {
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
//		RequestDispatcher rd=req.getRequestDispatcher("/sayhelo.");
//		rd.forward(req, res);
		//this.getServletContext().getRequestDispatcher("/ProjectNine);(optional way)
		
		 String name = req.getParameter("username");
		//res.sendRedirect("sayhelo");// will make a new request.
		res.sendRedirect("sayhelo?username=" + name);
		
		
		
		
		
	}

}
