package com.sample;
import java.io.BufferedReader;
import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/helo")
public class ProjectFive extends HttpServlet{
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
		BufferedReader reader=req.getReader();
		StringBuilder jsonBuilder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }
        String jsonData = jsonBuilder.toString();
        System.out.println("Received JSON: " + jsonData); // printed in console
        // 2️⃣ Send response to client
        res.setContentType("application/json");
        res.getWriter().write("{\"message\":\"JSON received successfully!\"}");   
}
}
