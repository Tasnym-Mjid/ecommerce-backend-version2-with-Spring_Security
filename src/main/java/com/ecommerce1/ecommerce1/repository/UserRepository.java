package com.ecommerce1.ecommerce1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce1.ecommerce1.entities.User;

public interface UserRepository extends JpaRepository<User,Integer>{
	
	Optional<User> findByEmail(String email);

}
