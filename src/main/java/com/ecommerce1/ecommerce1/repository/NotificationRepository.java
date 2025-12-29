package com.ecommerce1.ecommerce1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ecommerce1.ecommerce1.entities.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<Notification,Long> {
	@Query(
			nativeQuery=true,
			value= "SELECT * FROM notification n WHERE n.user_id=?1 OR n.user_id=''")
	 Optional <List<Notification>> findByIdAndByAll(String id);

}
