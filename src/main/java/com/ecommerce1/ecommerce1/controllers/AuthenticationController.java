package com.ecommerce1.ecommerce1.controllers;

import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.dto.request.SigninRequest;
import com.ecommerce1.ecommerce1.dto.request.SignupRequest;
import com.ecommerce1.ecommerce1.dto.response.JwtAuthentificationResponse;
import com.ecommerce1.ecommerce1.service.security.AuthenticationService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/v1/auth")
@Slf4j
@RequiredArgsConstructor
public class AuthenticationController {
	private final AuthenticationService authenticationService;
	
	@PostMapping("/signup")
	public ResponseEntity<JwtAuthentificationResponse> signup(@RequestBody SignupRequest request){
		return ResponseEntity.ok(authenticationService.SignUp(request));
	}
	@GetMapping("/signin")
	public ResponseEntity<JwtAuthentificationResponse> signin(@RequestBody SigninRequest request,HttpServletResponse response){
		JwtAuthentificationResponse jwtResponse=authenticationService.Signin(request);
		
		if (jwtResponse!= null && jwtResponse.getToken()!= null){
			
			response.setHeader("Access-Control-Expose-Headers","Authorization");
			response.setHeader("Access-Control-Allow-Headers","Authorization, X-Pingother,Origin, X-Requested-with");
			response.setHeader("Authorization","Bearer" + jwtResponse.getToken());
			JSONObject responseBody= new JSONObject();
			responseBody.put("userId", jwtResponse.getUserId());
			responseBody.put("userId", jwtResponse.getRole());
            return ResponseEntity.ok(jwtResponse);
			
		}else {
			return  ResponseEntity.badRequest().body(jwtResponse);
		}
	}

}
