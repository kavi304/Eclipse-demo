package com.sample;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Hello")
public class Projecttwwo extends HttpServlet {
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
		String name=req.getParameter("name");
		String password=req.getParameter("password");
		//javascript object notation-----JSON
		String json=String.format("{\"name\":%s,\"password\": %s}" ,name, password);
		
		res.setContentType("application/json");
		res.getWriter().print(json);
		
	}

}
