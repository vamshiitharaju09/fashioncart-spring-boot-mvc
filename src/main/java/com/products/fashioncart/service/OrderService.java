
package com.products.fashioncart.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.Address;
import com.products.fashioncart.entity.CartItem;
import com.products.fashioncart.entity.Customer;
import com.products.fashioncart.entity.Orders;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.exception.AddressNotFoundException;
import com.products.fashioncart.exception.CustomerNotFoundException;
import com.products.fashioncart.exception.ProductNotFoundException;
import com.products.fashioncart.repository.AddressRepository;
import com.products.fashioncart.repository.CartItemRepository;
import com.products.fashioncart.repository.CustomerRepo;
import com.products.fashioncart.repository.OrderRepository;
import com.products.fashioncart.repository.ProductRepo;

@Service
public class OrderService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CartItemRepository cartItemRepo;

    public ResponceStructure<Orders> placeOrder(Long mobileno, Integer deliveryaddId) {

        // 1️⃣ Fetch customer
        Customer customer = customerRepo.findByMobileno(mobileno);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }

        // 2️⃣ Fetch cart items
        List<CartItem> cartItems = customer.getCartItems();
        if (cartItems == null || cartItems.isEmpty()) {
            throw new ProductNotFoundException("Cart is empty");
        }

        // 3️⃣ Fetch delivery address
        Address deliveryAddress = getDeliveryAddress(deliveryaddId);
        if (deliveryAddress == null) {
            throw new AddressNotFoundException("Customer not found");
        }

        // 4️⃣ Calculate total price & update stock
        double totalPrice = 0;

        for (CartItem item : cartItems) {

            Product product = item.getProduct();
            int quantity = item.getQuantity();

            if (product.getQuantity() < quantity) {
                throw new RuntimeException(
                        product.getName() + " is out of stock");
            }

            totalPrice += product.getPriceperunit() * quantity;
            product.setQuantity(product.getQuantity() - quantity);
            productRepo.save(product);
        }

        // 5️⃣ Create order
        Orders order = new Orders();
        order.setCustomer(customer);
        order.setOrderItems(new ArrayList<>(cartItems));
        order.setOrderstatus("PLACED");
        order.setCarrier(null);

        LocalDate orderDate = LocalDate.now();
        order.setDate(orderDate.toString());
        order.setExpecteddeliverydate(orderDate.plusDays(2).toString());

        order.setAddresspickup("WAREHOUSE");
        order.setDeliverylocation(deliveryAddress.getCity());
        order.setTotalprice(totalPrice);
        
        Integer otp = (int) (Math.random() * 9000) + 1000;  // 1000–9999
        order.setDeliveryOtp(otp);


        Orders savedOrder = orderRepo.save(order);

        // 6️⃣ Clear cart safely
        cartItemRepo.deleteAll(cartItems);
        customer.getCartItems().clear();
        customerRepo.save(customer);

        // 7️⃣ Response
        return new ResponceStructure<>(
                201,
                "Order placed successfully",
                savedOrder
        );
    }

    private Address getDeliveryAddress(Integer deliveryaddId) {
        return addressRepo.findById(deliveryaddId)
                .orElseThrow(() -> new AddressNotFoundException("Delivery address not found"));
    }
}

