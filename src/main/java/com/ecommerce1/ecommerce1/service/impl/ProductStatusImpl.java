package com.ecommerce1.ecommerce1.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.entities.ProductStatus;
import com.ecommerce1.ecommerce1.repository.ProductStatusRepository;
import com.ecommerce1.ecommerce1.service.ProductStatusService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductStatusImpl implements ProductStatusService {

	private final ProductStatusRepository productStatusRepository;
	
	@Override
	public List<ProductStatus> getProductStatusList() {
		return productStatusRepository.findAll();
	}

	@Override
	public ProductStatus saveProductStatus(ProductStatus productStatus) {
		
		return productStatusRepository.save(productStatus);
	}

}
