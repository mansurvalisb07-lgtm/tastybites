package com.foodies.userImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodies.Dao.ResturantDetails;
import com.foodies.Utility.DBconnection;
import com.foodies.models.Resturant;

public class ResturantImpl implements ResturantDetails {

	@Override
	public void addResturant(Resturant rest) {
		// TODO Auto-generated method stub
		try
		{
		Connection connection=DBconnection.getConnection();
		String INSERT="INSERT into resturant(name,address,phone,cusinieType,adminUserId,rating,isActive,imagePath)values(?,?,?,?,?,?,?,?)";
		PreparedStatement pstmt=connection.prepareStatement(INSERT);
		pstmt.setString(1,rest.getName());
		pstmt.setString(2,rest.getAddress());
		pstmt.setLong(3,rest.getPhone());
        pstmt.setString(4,rest.getCusinieType());
        pstmt.setInt(5,rest.getAdminUserId());
        pstmt.setFloat(6,rest.getRating());
        pstmt.setString(7,rest.getIsActive());
        pstmt.setString(8,rest.getImagePath());
        int i=pstmt.executeUpdate();
        System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public Resturant getResturant(int resturantId) {
		// TODO Auto-generated method stub
		Resturant rest=null;
		try
		{
		Connection connection=DBconnection.getConnection();
		String GET="Select * from resturant where resturantId=?";
		PreparedStatement pstmt=connection.prepareStatement(GET);
		pstmt.setInt(1, resturantId);
		ResultSet res=pstmt.executeQuery();
		while(res.next())
		{
		int id=res.getInt("resturantId");
		String name=res.getString("name");
		String address=res.getString("address");
		long phone=res.getLong("phone");
		String cusinieType=res.getString("cusinieType");
		int deliveryTime=res.getInt("deliveryTime");
		int adminuserid=res.getInt("adminUserId");
		float rating=res.getFloat("rating");
		String isActive=res.getString("isActive");
		String imagepath=res.getString("imagepath");
		rest=new Resturant(id,name,address,phone,cusinieType,deliveryTime,adminuserid,rating,isActive,imagepath);
		}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return rest;
	}

	@Override
	public void updateResturant(Resturant rest) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String UPDATE="UPDATE resturant SET name=? address=? phone=? cusinieType=? rating=? isActive=?";
			PreparedStatement pstmt=connection.prepareStatement(UPDATE);
			pstmt.setString(1,rest.getName());
			pstmt.setString(2,rest.getAddress());
			pstmt.setLong(3,rest.getPhone());
			pstmt.setString(4,rest.getCusinieType());
			pstmt.setFloat(5,rest.getRating());
			pstmt.setString(6,rest.getIsActive());
			int i=pstmt.executeUpdate();
			System.out.println(i);
			
		}
		catch(SQLException e)
		{
		  e.printStackTrace();
		}
		
	}

	@Override
	public void deleteResturant(int resturantId) {
		// TODO Auto-generated method stub

		try
		{
			Connection connection=DBconnection.getConnection();
			String DELETE="DELETE from user where  resturantId=?";
			PreparedStatement stmt=connection.prepareStatement(DELETE);	
			stmt.setInt(1, resturantId);
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Resturant> getAllResturant() {
		// TODO Auto-generated method stub
		Resturant rest=null;
		ArrayList<Resturant> restlist=new ArrayList<Resturant>();
		try
		{
		Connection connection=DBconnection.getConnection();
		String GETLIST="Select * from resturant ";
		Statement pstmt=connection.createStatement();
	
		ResultSet res=pstmt.executeQuery(GETLIST);
		
		while(res.next())
		{
		int id=res.getInt("resturantId");
		String name=res.getString("name");
		String address=res.getString("address");
		long phone=res.getLong("phone");
		String cusinieType=res.getString("cusinieType");
		int deliveryTime=res.getInt("deliveryTime");
		int adminuserid=res.getInt("adminUserId");
		float rating=res.getFloat("rating");
		String isActive=res.getString("isActive");
		String imagepath=res.getString("imagepath");
		rest=new Resturant(id,name,address,phone,cusinieType,deliveryTime,adminuserid,rating,isActive,imagepath);
		 
		 restlist.add(rest);
		}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return restlist;
	}
	

}
