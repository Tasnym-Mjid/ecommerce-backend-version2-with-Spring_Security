package com.ecommerce1.ecommerce1.service.security.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.dto.request.SigninRequest;
import com.ecommerce1.ecommerce1.dto.request.SignupRequest;
import com.ecommerce1.ecommerce1.dto.response.JwtAuthentificationResponse;
import com.ecommerce1.ecommerce1.entities.Role;
import com.ecommerce1.ecommerce1.entities.User;
import com.ecommerce1.ecommerce1.repository.UserRepository;
import com.ecommerce1.ecommerce1.service.security.AuthenticationService;
import com.ecommerce1.ecommerce1.service.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	@Override
	public JwtAuthentificationResponse SignUp(SignupRequest request) {
		
		User user = User.builder()
		        .firstName(request.getFirstName())
		        .lastName(request.getLastName())
		        .email(request.getEmail())
		        .password(passwordEncoder.encode(request.getPassword()))
		        .role(Role.USER)
		        .build();
		
		userRepository.save(user);
		
		String jwt=jwtService.generateToken(user);
		return  JwtAuthentificationResponse.builder()
				                           .token(jwt)
				                           .userId(user.getId())
				                           .role(user.getRole().name())
				                           .build() ;
	}

	@Override
	public JwtAuthentificationResponse Signin(SigninRequest request) {
		
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUserName(), request.getPassword()));
		User user = userRepository.findByEmail(request.getUserName()).orElseThrow(() -> new IllegalArgumentException("Invalid user"));
		var jwt=jwtService.generateToken(user);
		return JwtAuthentificationResponse.builder()
				                           .token(jwt)
				                           .userId(user.getId())
				                           .role(user.getRole().name())
				                           .build();
	}

}
