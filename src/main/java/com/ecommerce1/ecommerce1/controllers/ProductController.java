package com.ecommerce1.ecommerce1.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.entities.Product;
import com.ecommerce1.ecommerce1.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/product")
@CrossOrigin
@Slf4j
@RequiredArgsConstructor
public class ProductController {

	private final ProductService productService;
	
	@PostMapping
	public ResponseEntity<Product> addProduct(@RequestBody Product product){
		try {
			Product createdProduct = productService.createProduct(product);
			return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
			
		}
		catch(IllegalArgumentException e) {
			
			return ResponseEntity.badRequest().build();
		}
	}
	
	@GetMapping("/bystatus/{id}/{page}/{size}")
	public ResponseEntity<Page<Product>> getProductByStatusId(@PathVariable (value="id") Long id, 
			                                                  @PathVariable (value="page") int page,
			                                                  @PathVariable (value="size") int size){
																
		return ResponseEntity.status(HttpStatus.OK).body(productService.getProductByStatusId(id, page, size));
		
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Product>> getProductById(@PathVariable Long id){
		
		return ResponseEntity.status(HttpStatus.OK).body(productService.getProductById(id));
	}
	
	@GetMapping("/search/{name}/{page}/{size}")
	public ResponseEntity<Page<Product>> searchProductByName(@PathVariable (value="name") String name, 
                                                             @PathVariable (value="page") int page,
                                                             @PathVariable (value="size") int size){
		
		return ResponseEntity.status(HttpStatus.OK).body(productService.searchProductByName(name, page, size));
	}
	
	@GetMapping("/bycategory/random/{id}")
	public ResponseEntity<List<Product>> getRandomProductByCategoryIdLimit(@PathVariable Long id){
		
		return ResponseEntity.status(HttpStatus.OK).body(productService.getRandomProductByCategoryIdLimit(id));
	}
	
	@GetMapping("/bystatus/random/{id}")
	public ResponseEntity<List<Product>> getProductByStatusIdLimit(@PathVariable Long id){
		
		return ResponseEntity.status(HttpStatus.OK).body(productService.getProductByStatusIdLimit(id));
	}
	
	
}
