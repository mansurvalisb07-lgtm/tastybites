package com.foodies.userImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodies.Dao.MenuDetails;
import com.foodies.Utility.DBconnection;
import com.foodies.models.Menu;

public class MenuImpl implements MenuDetails {

	@Override
	public void addMenu(Menu menu) {
		// TODO Auto-generated method stub
		try
		{
		Connection connection=DBconnection.getConnection();
		String INSERT="INSERT into menu(resturantId,itemName,description,price,isAvailable,ratings,imagePath)values(?,?,?,?,?,?,?)";
		PreparedStatement pstmt=connection.prepareStatement(INSERT);
		pstmt.setInt(1,menu.getResturantId());
		pstmt.setString(2,menu.getItemName());
		pstmt.setString(3,menu.getDescription());
		pstmt.setInt(4,menu.getPrice());
		pstmt.setString(5,menu.getIsAvailable());
		pstmt.setFloat(6,menu.getRatings());
		pstmt.setString(7,menu.getImagePath());
		
        int i=pstmt.executeUpdate();
        System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public Menu getMenu(int menuId) {
		// TODO Auto-generated method stub
		Menu men=null;
		try
		{
		Connection connection=DBconnection.getConnection();
		String GET="Select * from menu where menuId=?";
		PreparedStatement pstmt=connection.prepareStatement(GET);
		pstmt.setInt(1, menuId);
		ResultSet res=pstmt.executeQuery();
		while(res.next())
		{
		int menuid=res.getInt("menuId");
		int resturantid=res.getInt("resturantId");
		String itemName=res.getString("itemName");
		String description=res.getString("description");
		int price=res.getInt("price");
		String isAvailable=res.getString("isAvailable");
		Float rating=res.getFloat("ratings");
		String imagepath=res.getString("ImagePath");
		men=new Menu(menuid,resturantid,itemName,description,price,isAvailable,rating,imagepath);
		}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		System.out.println(men);
		return men;
	}

	@Override
	public void updateMenu(Menu menu) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String UPDATE="UPDATE menu SET itemName=? description=? price=? isAvailable=? rating=?";
			PreparedStatement pstmt=connection.prepareStatement(UPDATE);
			pstmt.setString(1,menu.getItemName());
			pstmt.setString(2,menu.getDescription());
			pstmt.setInt(3,menu.getPrice());
			pstmt.setString(4,menu.getIsAvailable());
			pstmt.setFloat(5,menu.getRatings());
			int i=pstmt.executeUpdate();
			System.out.println(i);
			
		}
		catch(SQLException e)
		{
		  e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(int menuId) {
		// TODO Auto-generated method stub
		try
		{
			Connection connection=DBconnection.getConnection();
			String DELETE="DELETE from menu where  menuId=?";
			PreparedStatement stmt=connection.prepareStatement(DELETE);	
			stmt.setInt(1, menuId);
			int i=stmt.executeUpdate();
			System.out.println(i);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Menu> getAllMenu() {
		// TODO Auto-generated method stub
		Menu men=null;
		ArrayList<Menu> menulist=new ArrayList<Menu>();
		try
		{
		Connection connection=DBconnection.getConnection();
		String GETLIST="Select * from menu ";
		Statement pstmt=connection.createStatement();
	
		ResultSet res=pstmt.executeQuery(GETLIST);
		
		while(res.next())
		{
		int menuid=res.getInt("menuId");
		int resturantid=res.getInt("resturantId");
		String itemname=res.getString("itemName");
		String description=res.getString("description");
		int price=res.getInt("price");
		String isAvailable=res.getString("isAvailable");
		Float rating=res.getFloat("ratings");
		String imagepath=res.getString("imagepath");
		 men=new Menu(menuid,resturantid,itemname,description,price,isAvailable,rating,imagepath);
		 menulist.add(men);
		}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		return menulist;
	}

	@Override
	public List<Menu> menuItemsByResturantId(int resturantId) {
		List<Menu> menulist=new ArrayList();
		String query="SELECT * from menu where resturantId=?";
		try
		{
			Connection connection=DBconnection.getConnection();
			PreparedStatement pstmt=connection.prepareStatement(query);
			pstmt.setInt(1, resturantId);
			ResultSet res=pstmt.executeQuery();
			while(res.next())
			{
				Menu menu=new Menu();
				menu.setMenuId(res.getInt("menuId"));
				menu.setResturantId(res.getInt("resturantId"));
				menu.setItemName(res.getString("itemName"));
				menu.setDescription(res.getString("description"));
				menu.setPrice(res.getInt("price"));
				menu.setIsAvailable(res.getString("isAvailable"));
				menu.setRatings(res.getFloat("ratings"));
				menu.setImagePath(res.getString("imagePath"));
				menulist.add(menu);
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		return menulist;
	}
	
	

}
