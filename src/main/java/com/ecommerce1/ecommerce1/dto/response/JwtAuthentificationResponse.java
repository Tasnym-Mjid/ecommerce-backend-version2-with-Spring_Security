package com.ecommerce1.ecommerce1.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class JwtAuthentificationResponse {
	private String token;
	private Integer userId;
	private String role;
	

}
