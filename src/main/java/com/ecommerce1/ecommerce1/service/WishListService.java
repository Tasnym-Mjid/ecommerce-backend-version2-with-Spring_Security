package com.ecommerce1.ecommerce1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.dto.request.WishListDto;
import com.ecommerce1.ecommerce1.entities.Product;
import com.ecommerce1.ecommerce1.entities.WishList;
import com.ecommerce1.ecommerce1.repository.WishListRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class WishListService {
	
	private final WishListRepository wishListRepository;
	private final ProductService productService;
	
	public List<WishList> getAllProductByUserWishListId(Long id){
		return wishListRepository.findAllWishListById(id);
	}
	
	public void addProductToWishListByUser(WishListDto wishListDto) {
		Optional<Product> productOptional= productService.getProductById(wishListDto.getProductId());
		if(productOptional.isPresent()) {
			Product product=productOptional.get();
			log.info("Product found for userId:"+ wishListDto.getUserId());
			
			WishList wishList=WishList.builder()
					.userId(wishListDto.getUserId())
					.product(product)
					.build();
			
			wishListRepository.save(wishList);
			log.info("Product added to WishList successfully");
		}else {
			log.error("Product with ID:"+ wishListDto.getProductId(),"Not found for UserId:"+wishListDto.getUserId());
			throw new RuntimeException("Product not found");
		}
	}

}
