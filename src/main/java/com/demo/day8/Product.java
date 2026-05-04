package com.demo.day8;

public class Product {
	

	private String productId;
    private String name;
    private double price;
    private String category;
	public Product(String productId, String name, double price, String category) {
		super();
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.category = category;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getPrice1() {
		// TODO Auto-generated method stub
		return 0;
	}
    
    
    


}
