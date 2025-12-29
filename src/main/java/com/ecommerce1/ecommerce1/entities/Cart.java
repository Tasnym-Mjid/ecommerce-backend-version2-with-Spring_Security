package com.ecommerce1.ecommerce1.entities;

import java.util.List;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name="carts")
public class Cart {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long cartId;
	
	@Column(name="user_id")
	private Long userId;
	
	@Column(name="total_price")
	private int totalPrice;
	
	@Column(name="total_quantity")
	private int totalQuantity;
	
	
	 @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
	   private List<CartItem> cartItemList;

}
