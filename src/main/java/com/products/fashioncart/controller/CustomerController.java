package com.products.fashioncart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.products.fashioncart.dto.CustomerDto;
import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.CartItem;
import com.products.fashioncart.entity.Orders;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.service.CustomerSevice;
import com.products.fashioncart.service.OrderService;

import jakarta.persistence.criteria.Order;

@RestController

public class CustomerController {
	@Autowired
	private CustomerSevice customerservice;
	@Autowired
	private OrderService orderservice;
	
	@PostMapping("/customer/registerCustomer")
	public void registerCustomer(@RequestBody CustomerDto customerdto) {
		customerservice.registerCustomer(customerdto);
		
	}
	
	@PostMapping("/customer/assign-address-to-customer")
	public String assignAddressCustomer(@RequestParam Long mobileno) {
	    customerservice.assignAddressToCustomer(mobileno);
	    return "Address assigned successfully";
	}
	
	@PutMapping("/customer/remove-address")
	public String removeAddress(
	        @RequestParam Long mobileno,
	        @RequestParam Integer addressId) {

		customerservice.removeOneAddressFromCustomer(mobileno, addressId);
	    return "Address removed successfully";
	}
	
	@PostMapping("/customer/addproducttocart")
    public String addProductToCart(@RequestParam Long mobileno, @RequestParam Integer productid) {
        return customerservice.addProductToCart(mobileno, productid);
    }
	
	@GetMapping("/customer/seeCart")
	 public ResponceStructure<List<CartItem>> SeeCart(@RequestParam Long mobileno) {
        return customerservice.SeeCart(mobileno);
    }
	
	@PatchMapping("/customer/removeproductfromcart")
	public String removeProductFromCart(
	        @RequestParam Long mobileno,
	        @RequestParam Integer productId) {

	    return customerservice.removeProductFromCart(mobileno, productId);
	}

	@PostMapping("/customer/placeorder")
	public ResponceStructure<Orders> placeOrder(
	        @RequestParam Long mobileno,
	        @RequestParam Integer deliveryaddId) {

	    return orderservice.placeOrder(mobileno, deliveryaddId);
	}

	

}
