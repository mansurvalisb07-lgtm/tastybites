package com.foodies.models;

public class Cartitem {

	private int itemId;
	private int resturantId;
	private String itemName;
	private int itemprice;
	private int quantity;

	public Cartitem(int itemId, int resturantId, String itemName, int itemprice, int quantity) {
		super();
		this.itemId = itemId;
		this.resturantId = resturantId;
		this.itemName = itemName;
		this.itemprice = itemprice;
		this.quantity = quantity;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public int getResturantId() {
		return resturantId;
	}

	public void setResturantId(int resturantId) {
		this.resturantId = resturantId;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public int getItemprice() {
		return itemprice;
	}

	public void setItemprice(int itemprice) {
		this.itemprice = itemprice;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Cartitem [itemId=" + itemId + ", itemName=" + itemName + ", itemprice=" + itemprice + ", quantity="
				+ quantity + "]";
	}

}
