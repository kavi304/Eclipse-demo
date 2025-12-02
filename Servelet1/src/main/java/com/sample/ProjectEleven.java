package com.sample;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/user")
public class ProjectEleven extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		String name=req.getParameter("username");
		String pass=req.getParameter("password");
		
		res.sendRedirect("user2?username=" + name);
		
//		RequestDispatcher rd=req.getRequestDispatcher("user2");
//		rd.forward(req, res);

}
}
