package com.sample;

import java.io.IOException;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProjectSeven implements Servlet{
	
	

	private ServletConfig config;
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("init is running");
		this.config=config; 
	}

	@Override
	public ServletConfig getServletConfig() {
		
		return this.config;
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
	ServletContext context=config.getServletContext();
	String value=context.getInitParameter("sample_data");
		System.out.println(value);
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return "servlet v 0.1";
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("destroy is running");
		
	}

}
