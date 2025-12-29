package com.ecommerce1.ecommerce1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce1.ecommerce1.entities.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart,Long> {
	Optional<Cart> findByUserId(Long userId);
	//Optional<Cart> findByUserIdAndProductTotalPrice(Long userId, int totalPrice);
	}
