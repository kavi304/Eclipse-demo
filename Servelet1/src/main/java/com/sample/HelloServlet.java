package com.sample;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
		String username=req.getParameter("username");
		String password=req.getParameter("password");
		PrintWriter out=res.getWriter();
		res.setContentType("html");
		out.println(username);
		out.println(password);
	}
}
