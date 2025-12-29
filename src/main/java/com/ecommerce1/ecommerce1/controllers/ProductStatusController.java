package com.ecommerce1.ecommerce1.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.entities.ProductStatus;
import com.ecommerce1.ecommerce1.service.ProductStatusService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/productstatus")
@CrossOrigin
@Slf4j
@RequiredArgsConstructor
public class ProductStatusController {
	
	private final ProductStatusService productStatusService;
	
	@GetMapping
	public ResponseEntity<List<ProductStatus>> getProductStatusList(){
		
		return ResponseEntity.status(HttpStatus.OK).body(productStatusService.getProductStatusList());
	}
	
	@PostMapping
    public ResponseEntity<ProductStatus> saveProductStatus(@RequestBody ProductStatus productStatus){
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(productStatusService.saveProductStatus(productStatus));
		}catch(Exception e) {
			return ResponseEntity.badRequest().build();
		}
	}
		
	

}
