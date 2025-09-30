package com.foodies.Dao;

import java.util.List;

import com.foodies.models.Orderitem;

public interface OrderitemDetails {
	
	 void addOrderitem(Orderitem orderitem);
	 Orderitem getOrderitem(int orderitemId);
	 void updateOrderitem(Orderitem orderitem);
     void deleteOrderitem(int orderitemId);
    List<Orderitem> getAllOrderitem();

}
