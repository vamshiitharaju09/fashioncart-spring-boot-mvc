//package com.products.fashioncart.entity;
//
//import java.util.List;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToMany;
//@Entity
//public class Orders {
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//private int id;
//	@OneToMany
//private List<Product> purchaselist;
//	@ManyToOne
//private Customer customer;
//	@ManyToOne
//private Carrier carrier;
//private String orderstatus;
//private String date;
//private String addresspickup;
//private String deliverylocation;
//private String expecteddeliverydate;
//private double totalprice;
//public int getId() {
//	return id;
//}
//public void setId(int id) {
//	this.id = id;
//}
//public List<Product> getPurchaselist() {
//	return purchaselist;
//}
//public void setPurchaselist(List<Product> purchaselist) {
//	this.purchaselist = purchaselist;
//}
//public Customer getCustomer() {
//	return customer;
//}
//public void setCustomer(Customer customer) {
//	this.customer = customer;
//}
//public Carrier getCarrier() {
//	return carrier;
//}
//public void setCarrier(Carrier carrier) {
//	this.carrier = carrier;
//}
//public String getOrderstatus() {
//	return orderstatus;
//}
//public void setOrderstatus(String orderstatus) {
//	this.orderstatus = orderstatus;
//}
//public String getDate() {
//	return date;
//}
//public void setDate(String date) {
//	this.date = date;
//}
//public String getAddresspickup() {
//	return addresspickup;
//}
//public void setAddresspickup(String addresspickup) {
//	this.addresspickup = addresspickup;
//}
//public String getDeliverylocation() {
//	return deliverylocation;
//}
//public void setDeliverylocation(String deliverylocation) {
//	this.deliverylocation = deliverylocation;
//}
//public String getExpecteddeliverydate() {
//	return expecteddeliverydate;
//}
//public void setExpecteddeliverydate(String expecteddeliverydate) {
//	this.expecteddeliverydate = expecteddeliverydate;
//}
//public double getTotalprice() {
//	return totalprice;
//}
//public void setTotalprice(double totalprice) {
//	this.totalprice = totalprice;
//}
//public Orders(int id, List<Product> purchaselist, Customer customer, Carrier carrier, String orderstatus, String date,
//		String addresspickup, String deliverylocation, String expecteddeliverydate, double totalprice) {
//	super();
//	this.id = id;
//	this.purchaselist = purchaselist;
//	this.customer = customer;
//	this.carrier = carrier;
//	this.orderstatus = orderstatus;
//	this.date = date;
//	this.addresspickup = addresspickup;
//	this.deliverylocation = deliverylocation;
//	this.expecteddeliverydate = expecteddeliverydate;
//	this.totalprice = totalprice;
//}
//public Orders() {
//	super();
//	// TODO Auto-generated constructor stub
//}
//@Override
//public String toString() {
//	return "Order [id=" + id + ", purchaselist=" + purchaselist + ", customer=" + customer + ", carrier=" + carrier
//			+ ", orderstatus=" + orderstatus + ", date=" + date + ", addresspickup=" + addresspickup
//			+ ", deliverylocation=" + deliverylocation + ", expecteddeliverydate=" + expecteddeliverydate
//			+ ", totalprice=" + totalprice + "]";
//}
//
//
//}

package com.products.fashioncart.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // ✅ Order contains multiple cart items
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")   // VERY IMPORTANT
    private List<CartItem> orderItems = new ArrayList<>();

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Carrier carrier;

    private String orderstatus;
    private String date;
    private String addresspickup;
    private String deliverylocation;
    private String expecteddeliverydate;
    private double totalprice;
    
    @Column(nullable = true)
    private Integer deliveryOtp = 0;


    // 🔹 Constructors
    public Orders() {}

    public Orders(int id, List<CartItem> orderItems, Customer customer, Carrier carrier,
                  String orderstatus, String date, String addresspickup,
                  String deliverylocation, String expecteddeliverydate, double totalprice,Integer deliveryOtp) {
        this.id = id;
        this.orderItems = orderItems;
        this.customer = customer;
        this.carrier = carrier;
        this.orderstatus = orderstatus;
        this.date = date;
        this.addresspickup = addresspickup;
        this.deliverylocation = deliverylocation;
        this.expecteddeliverydate = expecteddeliverydate;
        this.totalprice = totalprice;
        this.deliveryOtp=deliveryOtp;
    }

    // 🔹 Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<CartItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<CartItem> orderItems) {
        this.orderItems = orderItems;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Carrier getCarrier() {
        return carrier;
    }

    public void setCarrier(Carrier carrier) {
        this.carrier = carrier;
    }

    public String getOrderstatus() {
        return orderstatus;
    }

    public void setOrderstatus(String orderstatus) {
        this.orderstatus = orderstatus;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getAddresspickup() {
        return addresspickup;
    }

    public void setAddresspickup(String addresspickup) {
        this.addresspickup = addresspickup;
    }

    public String getDeliverylocation() {
        return deliverylocation;
    }

    public void setDeliverylocation(String deliverylocation) {
        this.deliverylocation = deliverylocation;
    }

    public String getExpecteddeliverydate() {
        return expecteddeliverydate;
    }

    public void setExpecteddeliverydate(String expecteddeliverydate) {
        this.expecteddeliverydate = expecteddeliverydate;
    }

    public double getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(double totalprice) {
        this.totalprice = totalprice;
    }
    

    public Integer getDeliveryOtp() {
		return deliveryOtp;
	}

	public void setDeliveryOtp(Integer deliveryOtp) {
		this.deliveryOtp = deliveryOtp;
	}

	@Override
    public String toString() {
        return "Orders [id=" + id + ", orderItems=" + orderItems + ", customer=" + customer
                + ", carrier=" + carrier + ", orderstatus=" + orderstatus
                + ", date=" + date + ", addresspickup=" + addresspickup
                + ", deliverylocation=" + deliverylocation
                + ", expecteddeliverydate=" + expecteddeliverydate
                + ", totalprice=" + totalprice + "deliveryOtp="+deliveryOtp+"]";
    }
}

