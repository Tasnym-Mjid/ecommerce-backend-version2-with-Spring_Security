package com.ecommerce1.ecommerce1.dto.request;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CartDto {
	
	private Long userId;
	private Long productId;
	private String productName;
	private String productImg;
    private int productPrice;
    private int productQuantity;
}
