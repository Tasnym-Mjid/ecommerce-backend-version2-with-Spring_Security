package com.ecommerce1.ecommerce1.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SignupRequest {
	private String firstName;
	private String lastName;
	private String email;
	private String password;

}
