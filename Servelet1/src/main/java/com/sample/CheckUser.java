package com.sample;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/checkuser")
public class CheckUser extends HttpServlet {
	 static class User 
    {
        String name;
        String email;
        String password;
        String role;
        
        User(String n, String e, String p, String r) 
        {
            name = n; 
            email = e; 
            password = p;
            role=r;
        }
    }

    static ArrayList<User> users = new ArrayList<>(); 
    public void init() throws ServletException {
        try {
			Connection con=DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT name, email, password, role FROM users");
            ResultSet rs = ps.executeQuery();

            while (rs.next())
            {
                users.add(new User(rs.getString("name"),rs.getString("email"),rs.getString("password"),rs.getString("role")));
            }
            rs.close();
            ps.close();
            con.close();
            System.out.println("Users loaded: " + users.size());
		} 
        catch (Exception e) 
        {
			e.printStackTrace();
	    	
		}
//    {
//        users.add(new User("kavi", "kavi@gmail.com", "123"));
//        users.add(new User("arun", "arun@gmail.com", "456"));
//        users.add(new User("divya", "divya@gmail.com", "789"));
//        users.add(new User("mohan", "mohan@gmail.com","1011"));
//    }
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        String uname = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        boolean found = false;

        for (User u : users) 
        {
            if (u.name.equals(uname) && u.email.equals(email) && u.password.equals(password))
            {
                found = true;

                // Role Based Redirection
                if (u.role.equals("admin")) {
                    res.sendRedirect("admin.html");
                }
                else if (u.role.equals("user")) {
                    res.sendRedirect("user.html");
//                    req.setAttribute("username", uname);
//                    RequestDispatcher rd = req.getRequestDispatcher("welcome");
//                    rd.forward(req, res);  
                }
                  return;  // STOP execution after redirect
            }
        }

        // If not found
        if (!found) {
            res.sendRedirect("error.html");
        }
    }
}
