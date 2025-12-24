package com.products.fashioncart.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.products.fashioncart.entity.Address;

public  interface AddressRepository extends JpaRepository<Address,Integer> { 
	 List<Address> findByMobileno(Long mobileno);
	 
	 Optional<Address> findById(Integer id);


}
