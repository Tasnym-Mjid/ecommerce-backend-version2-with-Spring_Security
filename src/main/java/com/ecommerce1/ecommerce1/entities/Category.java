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
@Table(name="category")
public class Category {

	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="category_id",nullable=false)
	private Long categoryId;
	
	@Column(name="category_name")
	private String categoryName;
	
	@OneToMany(cascade= CascadeType.ALL,mappedBy="category")
	@JsonIgnore
	private Set<Product> products;
}
