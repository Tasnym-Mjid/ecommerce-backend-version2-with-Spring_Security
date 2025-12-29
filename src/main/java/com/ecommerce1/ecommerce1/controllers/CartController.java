package com.ecommerce1.ecommerce1.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.dto.request.CartDto;
import com.ecommerce1.ecommerce1.dto.response.DtoCart;
import com.ecommerce1.ecommerce1.service.CartService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@Slf4j
public class CartController {
	
	@Autowired
	CartService cartService;
	
	@PutMapping("/addproduct")
	public String addToCart(@RequestBody CartDto cartDto) {
		return cartService.addItemsToCart(cartDto);
	}
	
	@GetMapping("/cartitems/{user_id}")
	public List<DtoCart> getCartItems(@PathVariable(value="user_id") Long user_id){
		return cartService.getCartItems(user_id);
	}
	
	@DeleteMapping("/{product_id}/{item_id}")
	public void deleteProduct(@PathVariable(value="product_id") Long productId, @PathVariable(value="item_id") Long itemId) {
		cartService.deleteProduct(productId, itemId);
	}

}
