package com.foodies.userImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.foodies.Dao.OrderitemDetails;
import com.foodies.Utility.DBconnection;
import com.foodies.models.Order;
import com.foodies.models.Orderitem;

public class OrderitemImpl implements OrderitemDetails {

	@Override
	public void addOrderitem(Orderitem orderitem) {
		// TODO Auto-generated method stub
		try
		{
		Connection connection=DBconnection.getConnection();
		String INSERT="INSERT into orderitem(orderId,menuId,quantity,totalAmount)values(?,?,?,?)";
		PreparedStatement pstmt=connection.prepareStatement(INSERT,Statement.RETURN_GENERATED_KEYS);
		pstmt.setInt(1,orderitem.getOrderId());
		pstmt.setInt(2,orderitem.getMenuId());
		pstmt.setInt(3,orderitem.getQuantity());
		pstmt.setInt(4,orderitem.getTotalAmount());
        int i=pstmt.executeUpdate();
        if(i==0)
        {
        	throw new SQLException("Creating order item failed,no rows affected");
        }
         ResultSet generatedKeys = pstmt.getGeneratedKeys();
        	if(generatedKeys.next()){
        	 orderitem.setOrderitemId(generatedKeys.getInt(1));
        		 }
        	else
        	{
        		throw new SQLException("Creating order item failed,no rows affected");
        	}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		
	}

	@Override
	public Orderitem getOrderitem(int orderitemId) {
		// TODO Auto-generated method stub
		Orderitem orderitem=null;
		try
		{
		Connection connection=DBconnection.getConnection();
		String GET="SELECT * from orderitem where orderitemid=?";
		PreparedStatement stmt=connection.prepareStatement(GET);
		stmt.setInt(1,orderitemId);
		ResultSet res=stmt.executeQuery();
		int orderitemid=res.getInt("orderitemId");
		int orderid=res.getInt("orderId");
		int menuid=res.getInt("menuId");
		int quantity=res.getInt("quantity");
		int totalamount=res.getInt("totalAmount");
		
	     orderitem=new Orderitem(orderid,menuid,quantity,totalamount);
	
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return orderitem;
	}

	@Override
	public void updateOrderitem(Orderitem orderitem) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String GET="UPDATE orderitem SET orderId=? menuId=? quantity=? totalAmount=?";
			PreparedStatement stmt=connection.prepareStatement(GET);	
			stmt.setInt(1,orderitem.getOrderId());
			stmt.setInt(2,orderitem.getMenuId());
			stmt.setInt(3, orderitem.getQuantity());
			stmt.setInt(4,orderitem.getTotalAmount());
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrderitem(int orderitemId) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String DELETE="DELETE from orderitem where orderitemid=?";
			PreparedStatement stmt=connection.prepareStatement(DELETE);	
			stmt.setInt(1, orderitemId);
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Orderitem> getAllOrderitem() {
		// TODO Auto-generated method stub
		Orderitem orderitem=null;
		ArrayList<Orderitem> orderitemlist=new ArrayList<Orderitem>();
		try
		{
	  Connection connection=DBconnection.getConnection();
	  String ListUsers="SELECT * from orderitem";
	  Statement stmt=connection.createStatement();
	  ResultSet res=stmt.executeQuery(ListUsers);
	  
	  while(res.next())
	  {
		int orderitemId=res.getInt("orderitemId");
		int orderId=res.getInt("orderId");
		int menuid=res.getInt("menuId");
		int quantity=res.getInt("quantity");
		int totalamount=res.getInt("totalAmount");
		
	  
	  orderitem=new Orderitem(orderId,menuid,quantity,totalamount);
	  orderitemlist.add(orderitem);
	  }
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	  return orderitemlist;
	}
	
	

}
