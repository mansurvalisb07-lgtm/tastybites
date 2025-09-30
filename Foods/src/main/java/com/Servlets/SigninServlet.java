package com.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/server")
public class SigninServlet extends HttpServlet
{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String userna=req.getParameter("username");
		String pass=req.getParameter("password");
		String email=req.getParameter("email");
		String phone=req.getParameter("phone");
		String address=req.getParameter("address");
		String role=req.getParameter("role");
		PrintWriter out=resp.getWriter();
		
		try
		{
			String url="jdbc:mysql://127.0.0.1:3305/foodies";
			String username="root";
			String password="root";
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection(url,username,password);
		String INSERT="INSERT into user(name,username,password,email,phone,address,role) values(?,?,?,?,?,?,?)";
		PreparedStatement pstmt=connection.prepareStatement(INSERT);
		pstmt.setString(1,name);
		pstmt.setString(2,userna);
		pstmt.setString(3,pass);
		pstmt.setString(4,email);
		pstmt.setString(5,phone);
		pstmt.setString(6,address);
		pstmt.setString(7,role);
		int i=pstmt.executeUpdate();
		if(i==1)
		{
		out.println("Registration sucessful");
		
		}
		else
		{
		out.println("Registration failed");
		}
		
		}
		catch(Exception e)
		{
			out.println("Registration failed");
			e.printStackTrace();
		}
}
}