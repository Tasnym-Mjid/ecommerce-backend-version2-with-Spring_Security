package com.ecommerce1.ecommerce1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce1.ecommerce1.entities.Cart;
import com.ecommerce1.ecommerce1.entities.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long> {
	
	Optional<CartItem> findByProductId(Long productId);
	Optional<List<CartItem>> findByCart(Cart cart);
	Optional<CartItem> findByCartAndProductId(Cart cart , Long productId);
	void deleteByIdAndProductId(Long id,Long productId);

}
