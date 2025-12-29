package com.ecommerce1.ecommerce1.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ecommerce1.ecommerce1.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

	
	Page<Product> findByProductStatusId(Long id, Pageable pageable);
	
	@Query(
			"SELECT p FROM Product p WHERE p.productStatus.id=?1 ORDER BY RAND() LIMIT 4")
	List <Product> findByProductStatusIdLimit(Long id);
	
	Page<Product> findByProductNameContaining(String productName,Pageable pageable);
	
	@Query(
			"SELECT p FROM Product p WHERE p.category.id= ?1 ORDER BY RAND() LIMIT 4 ")
	List<Product> findByCategoryIdLimit(Long id);
	
}
