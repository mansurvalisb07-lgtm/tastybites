package com.foodies.models;


public class Resturant {
	private int resturantId;
	private String name;
	private String address;
	private long phone;
	private String cusinieType;
	private int deliveryTime;
	private int adminUserId;
	private float rating;
	private String isActive;
	private String imagePath;
	
	public Resturant()
	{
		
	}

	public Resturant(int resturantId, String name, String address, long phone, String cusinieType, int deliveryTime,
			int adminUserId, float rating, String isActive, String imagePath) {
		super();
		this.resturantId = resturantId;
		this.name = name;
		this.address = address;
		this.phone = phone;
		this.cusinieType = cusinieType;
		this.deliveryTime = deliveryTime;
		this.adminUserId = adminUserId;
		this.rating = rating;
		this.isActive = isActive;
		this.imagePath = imagePath;
	}

	public int getResturantId() {
		return resturantId;
	}

	public void setResturantId(int resturantId) {
		this.resturantId = resturantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getCusinieType() {
		return cusinieType;
	}

	public void setCusinieType(String cusinieType) {
		this.cusinieType = cusinieType;
	}

	public int getDeliveryTime() {
		return deliveryTime;
	}

	public void setDeliveryTime(int deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public int getAdminUserId() {
		return adminUserId;
	}

	public void setAdminUserId(int adminUserId) {
		this.adminUserId = adminUserId;
	}

	public float getRating() {
		return rating;
	}

	public void setRating(float rating) {
		this.rating = rating;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	@Override
	public String toString() {
		return  resturantId + "," + name + "," + address + "," + phone
				+ "," + cusinieType + "," + deliveryTime + "," + adminUserId
				+ "," + rating + "," + isActive + "," + imagePath ;
	}

	
	

}
