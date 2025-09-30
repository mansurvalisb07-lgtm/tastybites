package com.foodies.models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	
	Map<Integer,Cartitem> items;
	
	public Cart()
	{
		items=new HashMap<Integer,Cartitem>();
	}
	
	public void addCartItem(Cartitem item)
	{
		int itemId=item.getItemId();
		if(items.containsKey(itemId))
		{
			Cartitem existingCartItem=items.get(itemId);
			existingCartItem.setQuantity(existingCartItem.getQuantity()+item.getQuantity());
		}
		else
		{
			items.put(itemId, item);
		}
	}
	
	public void updateItem(int itemId,int quantity)
	{
		if(items.containsKey(itemId))
		{
		if(quantity<=0)
		{
			items.remove(itemId);
		}
		else
		{
			Cartitem existingCartItem=items.get(itemId);
			existingCartItem.setQuantity(quantity);
		}
		}
	}
	
	public void removeItem(int itemId)
	{
		items.remove(itemId);
	}
	
	public Map<Integer,Cartitem> getItems()
	{
		return items;
	}
	
	public double getTotalPrice()
	{
		return items.values().stream().mapToDouble(item->item.getItemprice()*item.getQuantity()).sum();
	}
   
    
}
