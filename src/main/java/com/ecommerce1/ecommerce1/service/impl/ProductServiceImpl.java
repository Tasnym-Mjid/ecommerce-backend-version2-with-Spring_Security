package com.ecommerce1.ecommerce1.service.impl;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.entities.Product;
import com.ecommerce1.ecommerce1.repository.ProductRepository;
import com.ecommerce1.ecommerce1.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

	private final ProductRepository productRepository;
	
	@Override
	public Page<Product> getProductByStatusId(Long id, int page, int size) {
		return productRepository.findByProductStatusId(id, PageRequest.of(page, size));
	}

	@Override
	public List<Product> getProductByStatusIdLimit(Long id) {
		return productRepository.findByProductStatusIdLimit(id);
	}

	@Override
	public Optional<Product> getProductById(Long id) {
		
		return productRepository.findById(id);
	}

	@Override
	public Page<Product> searchProductByName(String name, int page, int size) {
		return productRepository.findByProductNameContaining(name, PageRequest.of(page, size));
	}

	@Override
	public List<Product> getRandomProductByCategoryIdLimit(Long id) {
		return productRepository.findByCategoryIdLimit(id);
	}

	@Override
	public Product createProduct(Product product) {
		if(product==null) {
			throw new IllegalArgumentException("product cannot be null");
		}
		if(product.getProductName()==null|| product.getProductName().isEmpty()) {
			throw new IllegalArgumentException("product name is required");
		}
		if(product.getUnitPrice()==null|| product.getUnitPrice().compareTo(BigDecimal.ZERO)<=0) {
			throw new IllegalArgumentException("product price must be greater than Zero");
		}
		if(product.getUnitsInstock()==null|| product.getUnitsInstock()<0) {
			throw new IllegalArgumentException(" The stock must be greater than Zero");
		}
		
		product.setDateCreated(Instant.now());
		product.setLastUpdated(Instant.now());
		
		return productRepository.save(product);
	}

}
