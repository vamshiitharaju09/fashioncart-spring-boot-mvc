package com.products.fashioncart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.products.fashioncart.entity.Customer;
@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long>{

	Customer save(Customer customer);

	Customer findByMobileno(Long mobileno);
	

}
