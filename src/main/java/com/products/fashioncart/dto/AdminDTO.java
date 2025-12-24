package com.products.fashioncart.dto;

public class AdminDTO {
	
	 private String name;
	  private long mobileno;
	  private String mail;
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
	  public AdminDTO(String name, long mobileno, String mail) {
		super();
		this.name = name;
		this.mobileno = mobileno;
		this.mail = mail;
	  }
	  public AdminDTO() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  @Override
	  public String toString() {
		return "AdminDTO [name=" + name + ", mobileno=" + mobileno + ", mail=" + mail + "]";
	  }
	  
	  
}
