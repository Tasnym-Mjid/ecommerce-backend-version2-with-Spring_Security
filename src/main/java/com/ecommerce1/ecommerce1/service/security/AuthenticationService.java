package com.ecommerce1.ecommerce1.service.security;

import com.ecommerce1.ecommerce1.dto.request.SigninRequest;
import com.ecommerce1.ecommerce1.dto.request.SignupRequest;
import com.ecommerce1.ecommerce1.dto.response.JwtAuthentificationResponse;

public interface AuthenticationService {
	JwtAuthentificationResponse SignUp(SignupRequest request);
	JwtAuthentificationResponse Signin(SigninRequest request);


}
