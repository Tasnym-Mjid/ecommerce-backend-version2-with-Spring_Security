package com.ecommerce1.ecommerce1.service;

import java.util.List;

import com.ecommerce1.ecommerce1.dto.request.CartDto;
import com.ecommerce1.ecommerce1.dto.response.DtoCart;

public interface CartService {
	
	String addItemsToCart(CartDto cartDto);
	List<DtoCart> getCartItems(Long userId);
	void deleteProduct(Long productId, Long userId);

}
