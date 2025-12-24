package com.products.fashioncart.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private int quantity;
private String category;
private int priceperunit;
private String brandname;
private String description;
private String availablestatus="Available";
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public int getPriceperunit() {
	return priceperunit;
}
public void setPriceperunit(int priceperunit) {
	this.priceperunit = priceperunit;
}
public String getBrandname() {
	return brandname;
}
public void setBrandname(String brandname) {
	this.brandname = brandname;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getAvailablestatus() {
	return availablestatus;
}
public void setAvailablestatus(String availablestatus) {
	this.availablestatus = availablestatus;
}
public Product(int id, String name, int quantity, String category, int priceperunit, String brandname,
		String description, String availablestatus) {
	super();
	this.id = id;
	this.name = name;
	this.quantity = quantity;
	this.category = category;
	this.priceperunit = priceperunit;
	this.brandname = brandname;
	this.description = description;
	this.availablestatus = availablestatus;
}
public Product() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Product [id=" + id + ", name=" + name + ", quantity=" + quantity + ", category=" + category
			+ ", priceperunit=" + priceperunit + ", brandname=" + brandname + ", description=" + description
			+ ", availablestatus=" + availablestatus + "]";
}


}
