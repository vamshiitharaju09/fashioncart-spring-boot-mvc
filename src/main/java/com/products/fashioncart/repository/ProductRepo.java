package com.products.fashioncart.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.products.fashioncart.entity.Product;
@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
	Optional<Product> findById(Long productId);

	List<Product> findByAvailablestatus(String availablestatus);

}
