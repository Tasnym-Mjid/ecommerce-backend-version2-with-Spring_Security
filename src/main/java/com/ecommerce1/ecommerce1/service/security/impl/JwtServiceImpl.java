package com.ecommerce1.ecommerce1.service.security.impl;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.service.security.JwtService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtServiceImpl implements JwtService {
	@Value("${token.signinkey}")
	private String jwtSigninKey;

	@Override
	public String extractUserName(String token) {
		
		return extractClaim(token, Claims::getSubject);
	}

	private <T>T extractClaim(String token, Function<Claims,T> ClaimsResolvers) {
		final Claims claims=extractAllCliams(token);
		return ClaimsResolvers.apply(claims);
	}

	private Claims extractAllCliams(String token) {
		return Jwts.parserBuilder().setSigningKey(getSigninKey()).build().parseClaimsJws(token).getBody();
	}

	public Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}
	@Override
	public String generateToken(UserDetails userDetails) {
		return generateToken(new HashMap<>(),userDetails );
	}

	private String generateToken(Map<String,Object>extraClaims,UserDetails userDetails) {
		return Jwts.builder()
				.setClaims(extraClaims)
				.setSubject(userDetails.getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+1000 *60 * 24))
				.signWith(getSigninKey(), SignatureAlgorithm.HS256)
				.compact();
	}

	private Key getSigninKey() {
		byte[] keyBytes=Decoders.BASE64.decode(jwtSigninKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	@Override
	public boolean isTokenValid(String token, UserDetails userDetails) {
		final String userName=extractUserName(token);
		return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	
	

}
