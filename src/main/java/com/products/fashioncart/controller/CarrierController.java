package com.products.fashioncart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.products.fashioncart.dto.CarrierOrderDto;
import com.products.fashioncart.dto.ResponceStructure;
import com.products.fashioncart.entity.Orders;
import com.products.fashioncart.service.CarrierService;

@RestController
public class CarrierController {

    @Autowired
    private CarrierService carrierService;

    @GetMapping("/carrier/seeallactiveorders")
    public ResponceStructure<List<CarrierOrderDto>> seeAllActiveOrders(@RequestParam Long carriermobileno) {

        return carrierService.seeAllActiveOrders(carriermobileno);
    }
    
    @PutMapping("/updateOrder/confirmdelivery")
    public ResponceStructure<Orders> confirmDelivery(
            @RequestParam Integer orderId,
            @RequestParam Integer otp) {

        return carrierService.confirmDelivery(orderId, otp);
    }

}

