package com.ecommerce1.ecommerce1.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.dto.request.WishListDto;
import com.ecommerce1.ecommerce1.entities.WishList;
import com.ecommerce1.ecommerce1.service.WishListService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/wishlist")
@CrossOrigin
@Slf4j
@RequiredArgsConstructor
public class WishListController {
	
	private final WishListService wishListService;
	
	@GetMapping("/{id}")
	public ResponseEntity<List<WishList>> getAllProductByUserWishListId(@PathVariable Long id){
		
		return ResponseEntity.status(HttpStatus.OK).body(wishListService.getAllProductByUserWishListId(id));
	}

	@PostMapping
	public String addProductToWishList(@RequestBody WishListDto wishListDto) {
		wishListService.addProductToWishListByUser(wishListDto);
		return "Product added successfully to wishlist";
	}
}
