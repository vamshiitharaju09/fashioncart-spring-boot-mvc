package com.products.fashioncart.service;

//import java.awt.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.products.fashioncart.dto.AdminDTO;
import com.products.fashioncart.dto.CarrierDTO;
import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.Address;
import com.products.fashioncart.entity.Admin;
import com.products.fashioncart.entity.Carrier;
import com.products.fashioncart.entity.Orders;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.exception.AddressNotFoundException;
import com.products.fashioncart.exception.AdminNotFoundException;
import com.products.fashioncart.exception.CarrierNotFoundException;
import com.products.fashioncart.exception.OrderNotFoundException;
import com.products.fashioncart.exception.ProductNotFoundException;
import com.products.fashioncart.repository.AddressRepository;
import com.products.fashioncart.repository.AdminRepository;
import com.products.fashioncart.repository.CarrierRepository;
import com.products.fashioncart.repository.OrderRepository;
import com.products.fashioncart.repository.ProductRepo;

import java.util.ArrayList;
import java.util.List;


import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdminService {
	@Autowired
     private AdminRepository adminRepo;
     @Autowired
     private AddressRepository addressRepo;
     @Autowired
     private CarrierRepository carrierRepo;
     
     @Autowired
     private ProductRepo productrepo;
     
   @Autowired
   private OrderRepository orderRepo;
     
     
	public void SaveAdmin(AdminDTO admindto) {
		Admin admin=new Admin();
		admin.setName(admindto.getName());
		admin.setMobileno(admindto.getMobileno());
		admin.setMail(admindto.getMail());
		
		adminRepo.save(admin);
		
	}

	public void SaveAdress(Address address) {
		addressRepo.save(address);
		
	}

	public void SaveCarrier(CarrierDTO carrierdto) {
		Carrier carrier=new Carrier();
		carrier.setName(carrierdto.getName());
		carrier.setMobileno(carrierdto.getMobileno());
		carrier.setMail(carrierdto.getMail());
		carrierRepo.save(carrier);
		
	}

	public void DeleteAdmin(long mobileno) {
		adminRepo.deleteByMobileno(mobileno);
		
	}

	public void assignAddressToAdmin(Long mobileno) {
		 // 1️⃣ Fetch admin
	    Admin admin = (Admin) ((Object) adminRepo.findByMobileno(mobileno));
	    if(admin == null) {
	    	 throw new AdminNotFoundException ("Admin not found");
	    	
	    }
	           

	    // 2️⃣ Fetch addresses
	    java.util.List<Address> addressList = addressRepo.findByMobileno(mobileno);

	    if (addressList.isEmpty()) {
	        throw new AddressNotFoundException("No addresses found for this admin");
	    }

	    // 3️⃣ Assign addresses
	    admin.getAddresslist().addAll(addressList);

	    // 4️⃣ Save admin
	    adminRepo.save(admin);
	}
	
	//@Transactional
	public void removeOneAddressFromAdmin(Long mobileno, Integer addressId) {

	    Admin admin = adminRepo.findByMobileno(mobileno)
	            .orElseThrow(() -> new AdminNotFoundException("Admin not found"));

	    List<Address> addressList = admin.getAddresslist();

	    Address addressToRemove = addressList.stream()
	            .filter(a -> a.getId().equals(addressId))
	            .findFirst()
	            .orElseThrow(() -> new AddressNotFoundException("Address not found"));

	    addressList.remove(addressToRemove);

	    adminRepo.save(admin);
	}

	 public List<Product> getAllProducts() {
	        return productrepo.findAll();
	    }
	 
	 public String updateProductAvailability(Long productId, String status) {

	        Product product = productrepo.findById(productId)
	                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

	        product.setAvailablestatus(status); // or setStatus if String
	        productrepo.save(product);

	        return "Product availability updated successfully";
	    }
	 
	 //-------------------assigning carrier-----------
	 @Transactional
	 public ResponceStructure<Orders> assignCarrierToOrder(
	         Integer orderId,
	         Long carrierMobileNo,
	         Integer addressId) {

	     // 1️⃣ Find Order
	     Orders order = orderRepo.findById(orderId)
	             .orElseThrow(() -> new OrderNotFoundException("Order not found"));

	     // 🔒 IMPORTANT: prevent reassignment
	     if (order.getCarrier() != null) {
	         throw new CarrierNotFoundException(
	                 "Carrier already assigned to this order");
	     }

	     // 2️⃣ Find Carrier
	     Carrier carrier = carrierRepo.findByMobileno(carrierMobileNo);
	     if (carrier == null) {
	         throw new CarrierNotFoundException("Carrier not found");
	     }

	     // 3️⃣ Check carrier capacity
	     if (carrier.getCapacity() <= 0) {
	         throw new CarrierNotFoundException("Carrier capacity is full");
	     }

	     // 4️⃣ Find pickup address
	     Address pickupAddress = addressRepo.findById(addressId)
	             .orElseThrow(() -> new AddressNotFoundException("Pickup address not found"));

	     // 5️⃣ Assign carrier to order
	     order.setCarrier(carrier);
	     order.setOrderstatus("CONFIRMED");
	     order.setAddresspickup(
	             pickupAddress.getCity() + ", " +
	             pickupAddress.getState() + ", " +
	             pickupAddress.getCountry()
	     );

	     // deliverylocation already exists in order (friend address)

	     // 6️⃣ Add order to carrier order list (safe)
	     if (carrier.getOrderlist() == null) {
	         carrier.setOrderlist(new ArrayList<>());
	     }
	     carrier.getOrderlist().add(order);

	     // 7️⃣ Reduce carrier capacity
	     carrier.setCapacity(carrier.getCapacity() - 1);

	     // 8️⃣ Save (owning side = Orders)
	     orderRepo.save(order);

	     return new ResponceStructure<>(
	             200,
	             "Carrier assigned to order successfully",
	             order
	     );
	 }



}
