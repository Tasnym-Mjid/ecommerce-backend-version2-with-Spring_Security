package com.ecommerce1.ecommerce1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce1.ecommerce1.entities.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
	
	Optional<Category> findByCategoryName(String categoryName);


}
