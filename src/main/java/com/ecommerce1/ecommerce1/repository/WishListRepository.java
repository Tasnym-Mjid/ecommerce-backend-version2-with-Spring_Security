package com.ecommerce1.ecommerce1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ecommerce1.ecommerce1.entities.WishList;

@Repository
public interface WishListRepository extends JpaRepository<WishList,Long> {
	@Query(
			value="SELECT w  FROM WishList w WHERE w.userId=:userId")
	List<WishList> findAllWishListById(Long userId);

}
