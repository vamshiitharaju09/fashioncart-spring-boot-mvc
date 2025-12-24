package com.products.fashioncart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.products.fashioncart.entity.Address;
import com.products.fashioncart.entity.Admin;

public  interface AdminRepository extends JpaRepository<Admin, Long> {
	//void save(Address address);

	//Admin deleteByMobileno(long mobileno);
	 long deleteByMobileno(long mobileno);

	 Optional<Admin> findByMobileno(Long mobileno);
	
	//Optional<Admin> findByMobileno1(Long mobileno);


}
