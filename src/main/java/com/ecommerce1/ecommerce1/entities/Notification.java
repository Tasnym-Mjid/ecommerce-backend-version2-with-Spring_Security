package com.ecommerce1.ecommerce1.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name="notification")
public class Notification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notification_seq")
	@SequenceGenerator(
	    name = "notification_seq",      
	    sequenceName = "notification_seq",
	    initialValue = 100, 
	    allocationSize = 1  
	)
	private Long id;
	
	@Column(name="user_id")
	private String userId;
	
	@Column(name="message")
	private String message;
	
	@Column(name="status")
	private boolean status;
	
	@Column(name="creatrd_at")
	private LocalDate createdAt;



	
	


}
