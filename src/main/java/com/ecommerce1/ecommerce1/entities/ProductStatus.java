package com.ecommerce1.ecommerce1.entities;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="product_status")
public class ProductStatus {

	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="product_status_id",nullable=false)
	private Long id;
	
	@Column(name="status_name")
	private String statusName;
	
	@OneToMany(cascade=CascadeType.ALL, mappedBy="productStatus")
	@JsonIgnore
	private Set<Product> products;
}
