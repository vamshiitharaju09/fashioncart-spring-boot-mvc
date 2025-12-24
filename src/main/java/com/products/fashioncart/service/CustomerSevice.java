//package com.products.fashioncart.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.products.fashioncart.dto.CustomerDto;
//import com.products.fashioncart.dto.ResponceStructure;
//import com.products.fashioncart.entity.Address;
//import com.products.fashioncart.entity.Admin;
//import com.products.fashioncart.entity.Customer;
//import com.products.fashioncart.entity.Product;
//import com.products.fashioncart.exception.AddressNotFoundException;
//import com.products.fashioncart.exception.AdminNotFoundException;
//import com.products.fashioncart.exception.CustomerNotFoundException;
//import com.products.fashioncart.exception.ProductNotFoundException;
//import com.products.fashioncart.repository.AddressRepository;
//import com.products.fashioncart.repository.CustomerRepo;
//import com.products.fashioncart.repository.ProductRepo;
//
//@Service
//public class CustomerSevice {
//	@Autowired
//	private CustomerRepo customerrepo;
//	 @Autowired
//     private AddressRepository addressRepo;
//	 
//	 @Autowired
//     private ProductRepo productrepo;
//	 
//
//	public void registerCustomer(CustomerDto customerdto) {
//		Customer customer=new Customer();
//		customer.setName(customerdto.getName());
//		customer.setMobileno(customerdto.getMobileno());
//		customerrepo.save(customer);
//		
//		
//		
//		
//	}
//
//	 public Customer assignAddressToCustomer(Long mobileno) {
//
//		 // 1️⃣ Fetch customer
//		    Customer customer = (Customer) ((Object) customerrepo.findByMobileno(mobileno));
//		    if(customer == null) {
//		    	 throw new AdminNotFoundException("Admin not found");
//		    	
//		    }
//		           
//
//		    // 2️⃣ Fetch addresses
//		    java.util.List<Address> addressList = addressRepo.findByMobileno(mobileno);
//
//		    if (addressList.isEmpty()) {
//		        throw new AddressNotFoundException("No addresses found for this admin");
//		    }
//
//		    // 3️⃣ Assign addresses
//		    customer.getAddresslist().addAll(addressList);
//
//		    return customerrepo.save(customer);
//		}
//
//	public void removeOneAddressFromCustomer(Long mobileno, Integer addressId) {
//		 Customer customer = customerrepo.findByMobileno(mobileno);
//		 if (customer == null) {
//	            throw new CustomerNotFoundException("Customer not found");
//	        }
//
//		    List<Address> addressList = customer.getAddresslist();
//
//		    Address addressToRemove = addressList.stream()
//		            .filter(a -> a.getId().equals(addressId))
//		            .findFirst()
//		            .orElseThrow(() -> new AddressNotFoundException("Address not found"));
//
//		    addressList.remove(addressToRemove);
//
//		    customerrepo.save(customer);
//		
//	}
//	
//	public String addProductToCart(Long mobileno, Integer productid) {
//        Customer customer = customerrepo.findByMobileno(mobileno);
//        if (customer == null) {
//            throw new CustomerNotFoundException("Customer not found");
//        }
//        Product product = productrepo.findById(productid)
//                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
//
//        List<Product> cart = customer.getProductlist();
//        cart.add(product);  // add product to cart
//        customer.setProductlist(cart);
//
//        customerrepo.save(customer);  // save updated customer
//        return "Product added to cart successfully";
//    }
//
//	public ResponceStructure<List<Product>> SeeCart(Long mobileno) {
//
//	    Customer customer = customerrepo.findByMobileno(mobileno);
//	    if (customer == null) {
//	        throw new CustomerNotFoundException("Customer not found");
//	    }
//
//	    List<Product> cartProducts = customer.getProductlist();
//
//	    if (cartProducts == null || cartProducts.isEmpty()) {
//	        return new ResponceStructure<>(
//	                200,
//	                "Cart is empty",
//	                cartProducts
//	        );
//	    }
//
//	    return new ResponceStructure<>(
//	            200,
//	            "Cart fetched successfully",
//	            cartProducts
//	    );
//	}
//	
//	 // ✅ REMOVE PRODUCT FROM CART (SIMPLE LOGIC)
//    public String removeProductFromCart(Long mobileno, Integer productId) {
//
//        Customer customer = customerrepo.findByMobileno(mobileno);
//        if (customer == null) {
//            throw new CustomerNotFoundException("Customer not found");
//        }
//
//        List<Product> cartProducts = customer.getProductlist();
//
//        if (cartProducts == null || cartProducts.isEmpty()) {
//            throw new ProductNotFoundException("Cart is empty");
//        }
//
//        Product productToRemove = null;
//
//        // 🔹 SIMPLE FOR LOOP
//        for (Product p : cartProducts) {
//            if (p.getId() == productId) {   // 👈 SIMPLE COMPARISON
//                productToRemove = p;
//                break;
//            }
//        }
//
//        if (productToRemove == null) {
//            throw new ProductNotFoundException("Product not found in cart");
//        }
//
//        cartProducts.remove(productToRemove);
//        customer.setProductlist(cartProducts);
//
//        customerrepo.save(customer);
//
//        return "Product removed from cart successfully";
//    }
//
//	
//
//}

package com.products.fashioncart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.products.fashioncart.dto.CustomerDto;
import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.Address;
import com.products.fashioncart.entity.CartItem;
import com.products.fashioncart.entity.Customer;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.exception.AddressNotFoundException;
import com.products.fashioncart.exception.CustomerNotFoundException;
import com.products.fashioncart.exception.ProductNotFoundException;
import com.products.fashioncart.repository.AddressRepository;
import com.products.fashioncart.repository.CartItemRepository;
import com.products.fashioncart.repository.CustomerRepo;
import com.products.fashioncart.repository.ProductRepo;

@Service
public class CustomerSevice {

    @Autowired
    private CustomerRepo customerrepo;

    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private ProductRepo productrepo;

    @Autowired
    private CartItemRepository cartItemRepo;

    // ================= REGISTER =================
    public void registerCustomer(CustomerDto customerdto) {
        Customer customer = new Customer();
        customer.setName(customerdto.getName());
        customer.setMobileno(customerdto.getMobileno());
        customerrepo.save(customer);
    }

    // ================= ASSIGN ADDRESS =================
    public Customer assignAddressToCustomer(Long mobileno) {

        Customer customer = customerrepo.findByMobileno(mobileno);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }

        List<Address> addressList = addressRepo.findByMobileno(mobileno);
        if (addressList.isEmpty()) {
            throw new AddressNotFoundException("No addresses found");
        }

        customer.getAddresslist().addAll(addressList);
        return customerrepo.save(customer);
    }

    // ================= REMOVE ADDRESS =================
    public void removeOneAddressFromCustomer(Long mobileno, Integer addressId) {

        Customer customer = customerrepo.findByMobileno(mobileno);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }

        Address addressToRemove = null;
        for (Address a : customer.getAddresslist()) {
            if (a.getId().equals(addressId)) {
                addressToRemove = a;
                break;
            }
        }

        if (addressToRemove == null) {
            throw new AddressNotFoundException("Address not found");
        }

        customer.getAddresslist().remove(addressToRemove);
        customerrepo.save(customer);
    }

    // ================= ADD PRODUCT TO CART =================
    public String addProductToCart(Long mobileno, Integer productId) {

        Customer customer = customerrepo.findByMobileno(mobileno);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }

        Product product = productrepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        List<CartItem> cartItems = customer.getCartItems();

        // 🔹 CHECK IF PRODUCT ALREADY IN CART
        for (CartItem item : cartItems) {
        	Integer id=item.getProduct().getId();
//            if (item.getProduct().getId().equals(productId)) 
        	if(id.equals(productId)){
                item.setQuantity(item.getQuantity() + 1);
                cartItemRepo.save(item);
                return "Product quantity increased in cart";
            }
        }

        // 🔹 ADD NEW PRODUCT
        CartItem newItem = new CartItem();
        newItem.setCustomer(customer);
        newItem.setProduct(product);
        newItem.setQuantity(1);

        cartItemRepo.save(newItem);
        cartItems.add(newItem);

        customerrepo.save(customer);
        return "Product added to cart successfully";
    }

    // ================= SEE CART =================
    public ResponceStructure<List<CartItem>> SeeCart(Long mobileno) {

        Customer customer = customerrepo.findByMobileno(mobileno);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }

        List<CartItem> cartItems = customer.getCartItems();

        if (cartItems.isEmpty()) {
            return new ResponceStructure<>(200, "Cart is empty", cartItems);
        }

        return new ResponceStructure<>(200, "Cart fetched successfully", cartItems);
    }

    // ================= REMOVE PRODUCT FROM CART =================
    public String removeProductFromCart(Long mobileno, Integer productId) {

        Customer customer = customerrepo.findByMobileno(mobileno);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }

        CartItem itemToRemove = null;

        for (CartItem item : customer.getCartItems()) {
        	Integer id=item.getProduct().getId();
            if (id.equals(productId)) {
                itemToRemove = item;
                break;
            }
        }

        if (itemToRemove == null) {
            throw new ProductNotFoundException("Product not found in cart");
        }

        if (itemToRemove.getQuantity() > 1) {
            itemToRemove.setQuantity(itemToRemove.getQuantity() - 1);
            cartItemRepo.save(itemToRemove);
        } else {
            customer.getCartItems().remove(itemToRemove);
            cartItemRepo.delete(itemToRemove);
        }

        customerrepo.save(customer);
        return "Product removed from cart successfully";
    }
}



