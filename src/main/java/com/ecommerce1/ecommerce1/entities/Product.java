package com.ecommerce1.ecommerce1.entities;

import java.math.BigDecimal;
import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="product")
public class Product {
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="product_id" , nullable=false)
	private Long productId;
	
	@Column(name="product_name")
	private String productName;
	
	@Column(name="description")
	private String description;
	
	@Column(name="product_image")
	private String productImg;
	
	@Column(name="unit_price", precision=13, scale=2)
	private BigDecimal unitPrice;
	
	@Column(name="units_in_stock")
	private Integer unitsInstock;
	
	@Column(name="active")
	private Boolean active;
	
	@Column(name="date_created")
	private Instant dateCreated;
	
	@Column(name="last_updated")
	private Instant lastUpdated;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="product_status_id",nullable=false)
	private ProductStatus productStatus;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="category_id",nullable=false)
	private Category category;
	
	@OneToOne(mappedBy="product")
	@JsonIgnore
	private WishList wishList;

}
