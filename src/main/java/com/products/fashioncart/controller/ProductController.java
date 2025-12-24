package com.products.fashioncart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.products.fashioncart.dto.AdminDTO;
import com.products.fashioncart.dto.ProductDto;
import com.products.fashioncart.entity.Product;
import com.products.fashioncart.service.ProductService;

@RestController
public class ProductController {
	@Autowired
	private ProductService productservice;
	@PostMapping("/saveProductdto")
	public String saveProductDTO(@RequestBody ProductDto productdto) {
		productservice.SaveProduct(productdto);
		return "product inserted successfully";
	}
	
	@GetMapping("/customer/seeavailableProducts")
    public List<Product> seeAvailableProducts(@RequestParam String availablestatus) {
        return productservice.getAvailableProducts(availablestatus);
    }

}
