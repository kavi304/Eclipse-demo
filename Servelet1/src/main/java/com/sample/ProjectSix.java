package com.sample;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/bye")
public class ProjectSix extends HttpServlet{
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		BufferedReader bfr=req.getReader();
		int x;
		while ((x=bfr.read())!=-1) {
			char ch=(char)x;
			System.out.print(ch);
		}
		PrintWriter out=res.getWriter();
		out.print("done");;
	}

}
