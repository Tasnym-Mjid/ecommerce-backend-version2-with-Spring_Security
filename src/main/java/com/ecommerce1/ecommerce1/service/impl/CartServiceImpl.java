package com.ecommerce1.ecommerce1.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.dto.request.CartDto;
import com.ecommerce1.ecommerce1.dto.response.DtoCart;
import com.ecommerce1.ecommerce1.entities.Cart;
import com.ecommerce1.ecommerce1.entities.CartItem;
import com.ecommerce1.ecommerce1.repository.CartItemRepository;
import com.ecommerce1.ecommerce1.repository.CartRepository;
import com.ecommerce1.ecommerce1.service.CartService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {
	
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;


	@Transactional
	@Override
	public String addItemsToCart(CartDto cartDto) {
		
		Optional<Cart> existingCart=cartRepository.findByUserId(cartDto.getUserId());
		CartItem cartItems;
		
		if(existingCart.isPresent()) {
			Cart cart = existingCart.get();
			Optional<CartItem> optionalCartItems=cartItemRepository.findByCartAndProductId(cart, cartDto.getProductId());
			if(optionalCartItems.isPresent()) {
				cartItems=optionalCartItems.get();
				cartItems.setQuantity(cartItems.getQuantity()+cartDto.getProductQuantity());
				cartItemRepository.save(cartItems);
				log.info("Product quantity updated in the cart");
				
			}else {
				 cartItems = CartItem.builder().productImage(cartDto.getProductImg())
						.productId(cartDto.getProductId())
						.productName(cartDto.getProductName())
						.price(cartDto.getProductPrice())
						.quantity(cartDto.getProductQuantity())
						.cart(cart)
						.build();
				cartItemRepository.save(cartItems);
				log.info(" New Product added to cart");
			}
			
			
		}else {
			Cart cart =Cart.builder().userId(cartDto.getUserId())
					.totalPrice(cartDto.getProductPrice())
					.totalQuantity(cartDto.getProductQuantity())
					.build();
			
			cartItems = CartItem.builder().productImage(cartDto.getProductImg())
					.productId(cartDto.getProductId())
					.productName(cartDto.getProductName())
					.price(cartDto.getProductPrice())
					.quantity(cartDto.getProductQuantity())
					.cart(cart)
					.build();
			List<CartItem> cartItemList=new ArrayList<>();
			cartItemList.add(cartItems);
			cart.setCartItemList(cartItemList);
			cartRepository.save(cart);
			log.info("New Cart created and new product added");
		}
		
		
		return "Item added to cart succesfully";
	}

	@Override
	public List<DtoCart> getCartItems(Long userId) {
		Optional<Cart> existingCart=cartRepository.findByUserId(userId);
		if(existingCart.isPresent()) {
			Cart cart=existingCart.get();
			Optional<List<CartItem>> optionalCartItems=cartItemRepository.findByCart(cart);
			if(optionalCartItems.isPresent()) {
				
				List<CartItem> cartItems=optionalCartItems.get();
				return cartItems.stream()
				        .map(item -> new DtoCart(
				                item.getId(),          
				                item.getProductId(),    
				                item.getProductName(),  
				                item.getProductImage(),
				                item.getQuantity(),      
				                item.getPrice()  
				        ))
				        .collect(Collectors.toList());
				
			}else {
				log.info("No item Found for user :"+ userId);
				return new ArrayList<>();
			}
		}else {
			log.info("Cart not Found for user :"+ userId);
			return new ArrayList<>();
		}

	}
	

	@Transactional
	@Override
	public void deleteProduct(Long productId, Long cartItemId) {
		cartItemRepository.deleteByIdAndProductId(cartItemId, productId);
		log.info("Product with id "+ productId+"removed from cart");
		// TODO Auto-generated method stub
		
	}

}
