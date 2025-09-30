package com.Servlets;

import java.io.IOException;
import java.util.List;

import com.foodies.models.Menu;
import com.foodies.userImpl.MenuImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
		int id=Integer.parseInt(req.getParameter("resturantId"));
	
		MenuImpl menuimpl=new MenuImpl();
		List<Menu> menus=menuimpl.menuItemsByResturantId(id);
	   System.out.println(id);
		req.setAttribute("menu", menus);
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}
}