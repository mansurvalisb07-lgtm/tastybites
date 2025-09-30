package com.foodies.Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

	 public static Connection getConnection()
	{
		Connection connection=null;
		try
		{
		//String url="jdbc:mysql://localhost:3306/foodies";
			
		//String url="jdbc:mysql://127.0.0.1:3305/foodies";	
		String url="jdbc:mysql://127.0.0.1:3305/foodies";
		//String url="jdbc:mysql://localhost:3306/foodies";
		String username="root";
		String password="root";
		Class.forName("com.mysql.cj.jdbc.Driver");
	    connection=DriverManager.getConnection(url,username,password);
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return connection;
	}
}
