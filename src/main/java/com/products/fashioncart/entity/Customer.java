package com.products.fashioncart.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;
@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private long mobileno;
@OneToMany
@JoinTable(
    name = "customer_address",
    joinColumns = @JoinColumn(name = "customer_id"),
    inverseJoinColumns = @JoinColumn(name = "address_id")
)


private List<Address> addresslist;
@OneToMany
private List<Orders> orderlist;
@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
private List<CartItem> cartItems = new ArrayList<>();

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
public long getMobileno() {
	return mobileno;
}
public void setMobileno(long mobileno) {
	this.mobileno = mobileno;
}
public List<Address> getAddresslist() {
	return addresslist;
}
public void setAddresslist(List<Address> addresslist) {
	this.addresslist = addresslist;
}
public List<Orders> getOrderlist() {
	return orderlist;
}
public void setOrderlist(List<Orders> orderlist) {
	this.orderlist = orderlist;
}

public List<CartItem> getCartItems() {
	return cartItems;
}
public void setCartItems(List<CartItem> cartItems) {
	this.cartItems = cartItems;
}
public Customer(int id, String name, long mobileno, List<Address> addresslist, List<Orders> orderlist,
		List<CartItem> cartItems) {
	super();
	this.id = id;
	this.name = name;
	this.mobileno = mobileno;
	this.addresslist = addresslist;
	this.orderlist = orderlist;
	this.cartItems = cartItems;
}
public Customer() {
	super();
}
@Override
public String toString() {
	return "Customer [id=" + id + ", name=" + name + ", mobileno=" + mobileno + ", addresslist=" + addresslist
			+ ", orderlist=" + orderlist + ", cartItems=" + cartItems + "]";
}



}
