package com.ecommerce1.ecommerce1.service;

import java.util.List;

import com.ecommerce1.ecommerce1.entities.ProductStatus;

public interface ProductStatusService {
	
	List<ProductStatus> getProductStatusList();
	ProductStatus saveProductStatus(ProductStatus productStatus);

}
