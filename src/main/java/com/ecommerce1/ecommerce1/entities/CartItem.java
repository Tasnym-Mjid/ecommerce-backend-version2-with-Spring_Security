package com.ecommerce1.ecommerce1.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="cartItems")
public class CartItem {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(name="product_id",unique=true)
	private Long productId;
	
	@Column(name="product_name")
	private String productName;
	
	@Column(name="product_img")
	private String productImage;
	
	@Column(name="Price")
	private int price;
	
	@Column(name="Quantity")
	private int quantity;
	
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JsonIgnore
	 @JoinColumn(name = "cart_id")
	  private Cart cart;
}
