package com.sample;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/project3")
public class ProjectThree extends HttpServlet {
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
		String name=req.getParameter("name");
		String password=req.getParameter("password");
		
		//String json=String.format("{\"name\":%s,\"password\": %s}" ,name, password);
		
		String xml=String.format("<user><username> %s </username> <password> %s </password> </user>", name,password);
		
		res.setContentType("xml");
		res.getWriter().print(xml);
}
}