package com.products.fashioncart.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.products.fashioncart.dto.CarrierOrderDto;
import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.Carrier;
import com.products.fashioncart.entity.Orders;
import com.products.fashioncart.exception.CarrierNotFoundException;
import com.products.fashioncart.exception.InvalidOtpException;
import com.products.fashioncart.exception.OrderNotFoundException;
import com.products.fashioncart.repository.CarrierRepository;
import com.products.fashioncart.repository.OrderRepository;

@Service
public class CarrierService {

    @Autowired
    private CarrierRepository carrierRepo;

    @Autowired
    private OrderRepository orderRepo;

      //-----------see active orers-----------------    
    public ResponceStructure<List<CarrierOrderDto>> seeAllActiveOrders(Long carrierMobileNo) {

        // 1️⃣ Find carrier
        Carrier carrier = carrierRepo.findByMobileno(carrierMobileNo);
        if (carrier == null) {
            throw new CarrierNotFoundException("Carrier not found");
        }

        // 2️⃣ Active statuses
        List<String> activeStatuses = List.of(
                "CONFIRMED",
                "OUT_FOR_DELIVERY"
        );

        // 3️⃣ Fetch orders
        List<Orders> orders =
                orderRepo.findByCarrierAndOrderstatusIn(carrier, activeStatuses);

        // 4️⃣ Convert Orders → CarrierOrderDto
        List<CarrierOrderDto> dtoList = new ArrayList<>();

        for (Orders order : orders) {

            if ("CONFIRMED".equals(order.getOrderstatus())) {

                CarrierOrderDto dto = new CarrierOrderDto();

                dto.setOrderId(order.getId());
                dto.setCustomerName(order.getCustomer().getName());
                dto.setCustomerMobileNo(order.getCustomer().getMobileno());
                dto.setPickupLocation(order.getAddresspickup());
                dto.setDeliveryLocation(order.getDeliverylocation());
                dto.setOrderStatus(order.getOrderstatus());
                dto.setExpectedDeliveryDate(order.getExpecteddeliverydate());
                dto.setTotalPrice(order.getTotalprice());

                dtoList.add(dto);
            }
        }


        if (dtoList.isEmpty()) {
            return new ResponceStructure<>(
                    200,
                    "No active orders assigned",
                    dtoList
            );
        }

        // 5️⃣ Response
        return new ResponceStructure<>(
                200,
                "Active orders fetched successfully",
                dtoList
        );
    }

    
    //-------------delivery-----------
    public ResponceStructure<Orders> confirmDelivery(
            Integer orderId,
            Integer otp) {

//        Orders order = orderRepo.findById(orderId)
//                .orElseThrow(() ->
//                        new OrderNotFoundException("Order not found"));
    	   Orders order = orderRepo.findById(orderId)
  	             .orElseThrow(() -> new OrderNotFoundException("Order not found"));

        if (!order.getOrderstatus().equals("CONFIRMED")) {
            throw new RuntimeException("Order is not out for delivery");
        }
        
        Integer storedOtp = order.getDeliveryOtp();
        if (storedOtp == null) {
            throw new InvalidOtpException("OTP not generated or already used");
        }

     // 3️⃣ Compare OTP correctly ✅
        if (!storedOtp.equals(otp)) {
            throw new InvalidOtpException("Invalid OTP. Delivery failed");
        }

        order.setOrderstatus("DELIVERED");

        // Optional: clear OTP
        order.setDeliveryOtp(null);

        Orders savedOrder = orderRepo.save(order);

        return new ResponceStructure<>(
                200,
                "Order delivered successfully",
                savedOrder
        );
    }

}

