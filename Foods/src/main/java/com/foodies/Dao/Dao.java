package com.foodies.Dao;

import java.util.List;

import com.foodies.models.User;

public interface Dao {
	
	 void addUser(User user);
	 User getUser(int userId);
	 void updateUser(User user);
     void deleteUser(int userId);
    List<User> getAllUser();
	
	

}
