package com.ecommerce1.ecommerce1.entities;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="wish_list")
public class WishList {

	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="wish_list_id",nullable=false)
	private Long id;
	
	private Long userId;
	
	
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name = "product_id")
	@JsonIgnoreProperties({"productStatus","category","wishList"})
	private Product product;
}
