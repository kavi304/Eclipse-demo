package com.sample;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/FeedbackServlet")
public class FeedbackServlet extends HttpServlet {
protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
	String name=req.getParameter("name");
	String mail=req.getParameter("email");
	String mess=req.getParameter("message");
	
	res.setContentType("text/html");
	PrintWriter out=res.getWriter();
	out.println("<html><body>");
	out.println("<h2>Thank you "+ name+"</h2>");
	out.println("<p> we have received your message </p>");
    out.println("<p>Email " + mail + "</p>");

    out.println("</body></html>");
}



}
