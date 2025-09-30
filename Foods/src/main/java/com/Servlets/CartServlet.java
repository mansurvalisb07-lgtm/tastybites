package com.Servlets;

import java.io.IOException;
import java.sql.SQLException;

import com.foodies.models.Cart;
import com.foodies.models.Cartitem;
import com.foodies.models.Menu;
import com.foodies.userImpl.MenuImpl;
import com.mysql.cj.protocol.x.SyncFlushDeflaterOutputStream;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession session=request.getSession();
		Cart  cart =(Cart)session.getAttribute("cart");
		
		
		String resturantIdparam =request.getParameter("resturantId");
		Integer currentResturantId=(Integer)session.getAttribute("resturantId");
		
		
		
         if(resturantIdparam !=null)
         {
        	 int newResturantId=Integer.parseInt(resturantIdparam);
		if(cart== null || ! currentResturantId.equals(newResturantId) )
		{
			cart=new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("resturantId",newResturantId);
		}
         }
		
		String action=request.getParameter("action");
		if(action.equals("add"))
		{
			try {
				addItemToCart(request,cart);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else if(action.equals("update"))
		{
			updateCartItem(request,cart);
		}
		else if(action.equals("remove"))
		{
			removeItemFromCart(request,cart);
		}
		
      RequestDispatcher rd=request.getRequestDispatcher("cart.jsp");
      rd.forward(request, response);
		
	}
	private void  addItemToCart(HttpServletRequest request,Cart cart) throws ClassNotFoundException,SQLException
	{
		int itemId=Integer.parseInt(request.getParameter("itemId"));
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		
		
		MenuImpl menuimpl=new MenuImpl();
		
		Menu menuItem=menuimpl.getMenu(itemId);
		
		System.out.println("The menu in cart servlet"+menuItem);
		
		if(menuItem !=null)
		{
			Cartitem item =new Cartitem(
			menuItem.getMenuId(),
			menuItem.getResturantId(),
			menuItem.getItemName(),
			menuItem.getPrice(),
			quantity
			
			);
			
			cart.addCartItem(item);
		}	
		
	}
	private void updateCartItem(HttpServletRequest request,Cart cart)
	{
		int itemId=Integer.parseInt(request.getParameter("itemId"));
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		
		
		cart.updateItem(itemId, quantity);
		
	}
	
	private void removeItemFromCart(HttpServletRequest request,Cart cart)
	{
		int itemId=Integer.parseInt(request.getParameter("itemId"));
		cart.removeItem(itemId);
	}
}