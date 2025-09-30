package com.Servlets;

import java.io.IOException;
import java.util.List;

import com.foodies.models.Resturant;
import com.foodies.userImpl.ResturantImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet
{
	
@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	
             ResturantImpl restimpl=new ResturantImpl();
             List<Resturant> resturants=restimpl.getAllResturant();
             
             req.setAttribute("resturant", resturants);
             RequestDispatcher rd=req.getRequestDispatcher("home.jsp");
             rd.forward(req, resp);
             
	}
}