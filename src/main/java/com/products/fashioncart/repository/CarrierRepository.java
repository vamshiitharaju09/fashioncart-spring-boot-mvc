package com.products.fashioncart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.products.fashioncart.entity.Carrier;

public interface CarrierRepository extends JpaRepository<Carrier, Integer> {

	Carrier findByMobileno(Long carrierMobileNo);

}
