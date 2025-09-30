package com.foodies.Dao;

import java.util.List;

import com.foodies.models.Order;

public interface OrderDetails {
	 int addOrder(Order order);
	 Order getOrder(int orderId);
	 void updateOrder(Order order);
     void deleteOrder(int orderId);
    List<Order> getAllOrder();

}
