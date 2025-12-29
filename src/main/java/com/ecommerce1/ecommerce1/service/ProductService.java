package com.ecommerce1.ecommerce1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.ecommerce1.ecommerce1.entities.Product;

public interface ProductService {

	Page<Product> getProductByStatusId(Long id,int page, int size);
	List<Product> getProductByStatusIdLimit(Long id);
	Optional<Product> getProductById(Long id);
	Page<Product> searchProductByName(String name, int page , int size);
	List<Product> getRandomProductByCategoryIdLimit(Long id);
	Product createProduct(Product product);
}
