package com.products.fashioncart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.products.fashioncart.dto.AdminDTO;
import com.products.fashioncart.dto.CarrierDTO;
import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.Address;
import com.products.fashioncart.entity.Orders;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.service.AdminService;
@RestController
public class AdminController {
	@Autowired
      private AdminService adminService;
	
	@PostMapping("/saveAdmindto")
	public void saveAdminDTO(@RequestBody AdminDTO admindto) {
		adminService.SaveAdmin(admindto);
	}
	
	@PostMapping("/saveaddres")
	public void saveAddress(@RequestBody Address address) {
		adminService.SaveAdress(address);
	}
	
	@PostMapping("/saveCarrier")
	public void saveCarrier(@RequestBody CarrierDTO carrierdto) {
		adminService.SaveCarrier(carrierdto);
				
	}
	
	@DeleteMapping("/deleteadmin")
	public void Deleteadmin(@RequestParam long mobileno) {
		adminService.DeleteAdmin(mobileno);
	}
	
	@PostMapping("/assign-address")
	public String assignAddress(@RequestParam Long mobileno) {
	    adminService.assignAddressToAdmin(mobileno);
	    return "Address assigned successfully";
	}
	
	@PutMapping("/admin/remove-address")
	public String removeAddress(
	        @RequestParam Long mobileno,
	        @RequestParam Integer addressId) {

	    adminService.removeOneAddressFromAdmin(mobileno, addressId);
	    return "Address removed successfully";
	}
	
	@GetMapping("/admin/findAllProducts")
	public List<Product> findAllProducts() {
		return adminService.getAllProducts();
		
	}
	
	 @PostMapping("/admin/updateProductAvailabilityStatus")
	    public String updateProductAvailability(
	            @RequestParam Long productId,
	            @RequestParam String status) {

	        return adminService.updateProductAvailability(productId, status);
	    }
	
	 @PutMapping("/admin/updateOrder/assignCarrier")
	    public ResponceStructure<Orders> assignCarrier(
	            @RequestParam Integer orderId,
	            @RequestParam Long carriermobileno,
	            @RequestParam Integer addressId) {

	        return adminService.assignCarrierToOrder(
	                orderId,
	                carriermobileno,
	                addressId
	        );
	    }


}
