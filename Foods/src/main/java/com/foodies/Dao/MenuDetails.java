package com.foodies.Dao;
import java.util.List;

import com.foodies.models.Menu;

public interface MenuDetails {

		 void addMenu(Menu menu);
		 Menu getMenu(int menuId);
		 void updateMenu(Menu menu);
	     void deleteMenu(int menuId);
	    List<Menu> getAllMenu();
	    List<Menu> menuItemsByResturantId(int resturantId);
	}



