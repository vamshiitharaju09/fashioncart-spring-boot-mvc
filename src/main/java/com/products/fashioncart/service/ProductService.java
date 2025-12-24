package com.products.fashioncart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.products.fashioncart.dto.ProductDto;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.repository.ProductRepo;
@Service
public class ProductService {
	
	@Autowired
	private ProductRepo productrepo;

	public void SaveProduct(ProductDto productdto) {
		Product product=new Product();
		product.setName(productdto.getName());
		product.setQuantity(productdto.getQuantity());
		product.setPriceperunit(productdto.getPriceperunit());
		product.setBrandname(productdto.getBrandname());
		product.setCategory(productdto.getCategory());
		product.setDescription(productdto.getDescription());
		
		productrepo.save(product);
		
	}
	
	 public List<Product> getAvailableProducts(String availablestatus) {
	        return productrepo.findByAvailablestatus(availablestatus);
	    }

}
