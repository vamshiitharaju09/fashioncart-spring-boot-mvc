package com.products.fashioncart.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Carrier {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private long mobileno;
private String mail;
private int capacity=5;
@OneToMany(mappedBy = "carrier")
@JsonIgnore 
private List<Orders> orderlist;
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
public String getMail() {
	return mail;
}
public void setMail(String mail) {
	this.mail = mail;
}
public int getCapacity() {
	return capacity;
}
public void setCapacity(int capacity) {
	this.capacity = capacity;
}
public List<Orders> getOrderlist() {
	return orderlist;
}
public void setOrderlist(List<Orders> orderlist) {
	this.orderlist = orderlist;
}
public Carrier(int id, String name, long mobileno, String mail, int capacity, List<Orders> orderlist) {
	super();
	this.id = id;
	this.name = name;
	this.mobileno = mobileno;
	this.mail = mail;
	this.capacity = capacity;
	this.orderlist = orderlist;
}
public Carrier() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Carrier [id=" + id + ", name=" + name + ", mobileno=" + mobileno + ", mail=" + mail + ", capacity="
			+ capacity + ", orderlist=" + orderlist + "]";
}


}
