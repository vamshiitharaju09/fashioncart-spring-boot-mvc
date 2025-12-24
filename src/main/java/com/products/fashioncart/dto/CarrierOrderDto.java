package com.products.fashioncart.dto;

public class CarrierOrderDto {

    private Integer orderId;
    private String customerName;
    private Long customerMobileNo;
    private String pickupLocation;
    private String deliveryLocation;
    private String orderStatus;
    private String expectedDeliveryDate;
    private double totalPrice;

    // getters & setters

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(Long customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDeliveryLocation() {
        return deliveryLocation;
    }

    public void setDeliveryLocation(String deliveryLocation) {
        this.deliveryLocation = deliveryLocation;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }

    public void setExpectedDeliveryDate(String expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

	public CarrierOrderDto(Integer orderId, String customerName, Long customerMobileNo, String pickupLocation,
			String deliveryLocation, String orderStatus, String expectedDeliveryDate, double totalPrice) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.customerMobileNo = customerMobileNo;
		this.pickupLocation = pickupLocation;
		this.deliveryLocation = deliveryLocation;
		this.orderStatus = orderStatus;
		this.expectedDeliveryDate = expectedDeliveryDate;
		this.totalPrice = totalPrice;
	}

	public CarrierOrderDto() {
		super();
	}

	@Override
	public String toString() {
		return "CarrierOrderDto [orderId=" + orderId + ", customerName=" + customerName + ", customerMobileNo="
				+ customerMobileNo + ", pickupLocation=" + pickupLocation + ", deliveryLocation=" + deliveryLocation
				+ ", orderStatus=" + orderStatus + ", expectedDeliveryDate=" + expectedDeliveryDate + ", totalPrice="
				+ totalPrice + "]";
	}
    
    
}
