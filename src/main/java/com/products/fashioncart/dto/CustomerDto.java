package com.products.fashioncart.dto;

public class CustomerDto {
	private String name;
	private long mobileno;
	private String email;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public CustomerDto(String name, long mobileno, String email) {
		super();
		this.name = name;
		this.mobileno = mobileno;
		this.email = email;
	}
	public CustomerDto() {
		super();
	}
	@Override
	public String toString() {
		return "CustomerDto [name=" + name + ", mobileno=" + mobileno + ", email=" + email + "]";
	}
	

}
