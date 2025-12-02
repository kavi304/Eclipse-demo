package com.sample;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/insert")
public class InsertValues extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		String name=req.getParameter("username");
		String mail=req.getParameter("email");
		String pass=req.getParameter("password");
		String role=req.getParameter("role");
		
		
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into users(name,email,password,role) values(?,?,?,?)");
			ps.setString(1, name);
			ps.setString(2, mail);
			ps.setString(3, pass);
			ps.setString(4, role);
			
			int result=ps.executeUpdate();
			System.out.println(result+"row affected");
			 res.getWriter().print(result+"row affected");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   
		
	}
}
