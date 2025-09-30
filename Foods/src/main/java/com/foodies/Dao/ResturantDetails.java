package com.foodies.Dao;

import java.util.List;

import com.foodies.models.Resturant;



public interface ResturantDetails {
	 void addResturant(Resturant rest);
	 Resturant getResturant(int resturantId);
	 void updateResturant(Resturant rest);
     void deleteResturant(int resturantId);
    List<Resturant> getAllResturant();

}
