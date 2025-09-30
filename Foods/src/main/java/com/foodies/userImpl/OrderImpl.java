package com.foodies.userImpl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodies.Dao.OrderDetails;
import com.foodies.Utility.DBconnection;
import com.foodies.models.Order;

public class OrderImpl implements OrderDetails
{

	@Override
	// In your OrderImpl.addOrder method
	public int addOrder(Order order) {
	    int orderId = 0;
	    try {
	    	String sql = "INSERT INTO `order` (resturantId, userId, totalAmount, status, paymentMode) VALUES (?, ?, ?, ?, ?)";

	        try (Connection connection=DBconnection.getConnection();
	             PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        	 pstmt.setInt(1, order.getResturantId());
	            pstmt.setInt(2, order.getUserId());
	            pstmt.setInt(3, order.getTotalAmount());
	            pstmt.setString(4, order.getStatus());
	            pstmt.setString(5, order.getPaymentMode());

	            int affectedRows = pstmt.executeUpdate();
	            if (affectedRows > 0) {
	                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
	                    if (generatedKeys.next()) {
	                        orderId = generatedKeys.getInt(1); // Get the generated orderId
	                    }
	                }
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return orderId;
	}


	@Override
	public Order getOrder(int orderId) {
		// TODO Auto-generated method stub
		Order order=null;
		try
		{
		Connection connection=DBconnection.getConnection();
		String GET="SELECT * from `order` where orderid=?";
		PreparedStatement stmt=connection.prepareStatement(GET);
		stmt.setInt(1,orderId);
		ResultSet res=stmt.executeQuery();
		int orderid=res.getInt("orderId");
		int resturantid=res.getInt("resturantId");
		int userid=res.getInt("userId");
		int totalamount=res.getInt("totalAmount");
		String status=res.getString("status");
		String paymentmode=res.getString("paymentMode");
		
	     order=new Order(orderid,resturantid,userid,totalamount,status,paymentmode,null);
	
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return order;
	}

	@Override
	public void updateOrder(Order order) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String GET="UPDATE `order` SET resturantId=? userId=? status=? paymentMode=?";
			PreparedStatement stmt=connection.prepareStatement(GET);	
			stmt.setInt(1,order.getResturantId());
			stmt.setInt(2,order.getUserId());
			stmt.setString(3, order.getStatus());
			stmt.setString(4,order.getPaymentMode());
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

		
	}

	@Override
	public void deleteOrder(int orderId) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String DELETE="DELETE from order where orderid=?";
			PreparedStatement stmt=connection.prepareStatement(DELETE);	
			stmt.setInt(1, orderId);
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

		
	}

	@Override
	public List<Order> getAllOrder() {
		// TODO Auto-generated method stub
			Order order=null;
			ArrayList<Order> orderlist=new ArrayList<Order>();
			try
			{
		  Connection connection=DBconnection.getConnection();
		  String ListUsers="SELECT * from order";
		  Statement stmt=connection.createStatement();
		  ResultSet res=stmt.executeQuery(ListUsers);
		  
		  while(res.next())
		  {
			int orderId=res.getInt("orderId");
			int resturantId=res.getInt("resturantId");
			int userid=res.getInt("userId");
			int totalamount=res.getInt("totalAmount");
			String status=res.getString("status");
			String paymentmode=res.getString("paymentMode");
			Date orderdate=res.getDate("orderdate");
			
		  
		  order=new Order(orderId,resturantId,userid,totalamount,status,paymentmode,orderdate);
		  orderlist.add(order);
		  }
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
		  return orderlist;

	}
	
}
	
	


