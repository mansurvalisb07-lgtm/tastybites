package com.foodies.userImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.foodies.Dao.Dao;
import com.foodies.Utility.DBconnection;
import com.foodies.models.User;

public class Userimpl implements Dao {
	
	@Override
	public void addUser(User user)
	{
		try
		{
	   Connection connection=DBconnection.getConnection();
	   String INSERT="INSERT into user(name,username,password,email,phone,address,role)values(?,?,?,?,?,?,?)";
	   PreparedStatement stmt=connection.prepareStatement(INSERT);
	   stmt.setString(1,user.getName());
	   stmt.setString(2,user.getUsername());
	   stmt.setString(3,user.getPassword());
	   stmt.setString(4,user.getEmail());
	   stmt.setLong(5,user.getPhone());
	   stmt.setString(6,user.getAddress());
	   stmt.setString(7,user.getRole());
	         int i=stmt.executeUpdate();
	         System.out.println(i);
	        		 
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}
	@Override
	public User getUser(int userId)
	{
		User user=null;
		try
		{
		Connection connection=DBconnection.getConnection();
		String GET="SELECT * from user where userid=?";
		PreparedStatement stmt=connection.prepareStatement(GET);
		stmt.setInt(1,userId);
		ResultSet res=stmt.executeQuery();
		int id=res.getInt("userid");
		String name=res.getString("name");
		String username=res.getString("username");
		String password=res.getString("password");
		String email=res.getString("email");
		long phone=res.getLong("phone");
		String address=res.getString("address");
		String role=res.getString("role");
		
	     user=new User(userId,name,username,password,email,phone,address,role,null,null);
	
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return user;
	}
	@Override
	public void updateUser(User user)
	{
		try
		{
			Connection connection=DBconnection.getConnection();
			String GET="UPDATE user SET name=? password=? phone=? address=?";
			PreparedStatement stmt=connection.prepareStatement(GET);	
			stmt.setString(1,user.getName());
			stmt.setString(2,user.getPassword());
			stmt.setLong(3, user.getPhone());
			stmt.setString(4,user.getAddress());
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}
	@Override
	public void deleteUser(int userId)
	{
		try
		{
			Connection connection=DBconnection.getConnection();
			String DELETE="DELETE from user where userid=?";
			PreparedStatement stmt=connection.prepareStatement(DELETE);	
			stmt.setInt(1, userId);
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	@Override
     public List<User> getAllUser()
	{
		User user=null;
		ArrayList<User> userlist=new ArrayList<User>();
		try
		{
	  Connection connection=DBconnection.getConnection();
	  String ListUsers="SELECT * from user";
	  Statement stmt=connection.createStatement();
	  ResultSet res=stmt.executeQuery(ListUsers);
	  
	  while(res.next())
	  {
		int userId=res.getInt("userId");
		String name=res.getString("name");
		String username=res.getString("username");
		String password=res.getString("password");
		String email=res.getString("email");
		long phone=res.getLong("phone");
		String address=res.getString("address");
		String role=res.getString("role");
		Date createDate=res.getDate("createDate");
		Date loginlastDate=res.getDate("createDate");
	  
	  user=new User(userId,name,username,password,email,phone,address,role,createDate,loginlastDate);
	  userlist.add(user);
	  }
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	  return userlist;
	}

}
