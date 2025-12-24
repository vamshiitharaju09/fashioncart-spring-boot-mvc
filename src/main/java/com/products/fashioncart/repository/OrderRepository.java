package com.products.fashioncart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.products.fashioncart.entity.Carrier;
import com.products.fashioncart.entity.Orders;



public interface OrderRepository  extends JpaRepository<Orders,Integer>{

	List<Orders> findByCarrierAndOrderstatusIn(Carrier carrier, List<String> activeStatuses);

}
