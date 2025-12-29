package com.ecommerce1.ecommerce1.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecommerce1.ecommerce1.entities.Category;
import com.ecommerce1.ecommerce1.repository.CategoryRepository;
import com.ecommerce1.ecommerce1.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
	
	private final CategoryRepository productCategoryRepository;

	@Override
	public List<Category> getProductCategoryList() {
		return productCategoryRepository.findAll();
	}
	
	@Override
	public Category createCategory(Category category) {
		return productCategoryRepository.save(category);
	}

	@Override
	public Category updateProductCategory(Long id, Category productCategory) {
		Optional<Category> existingCategory= productCategoryRepository.findById(id);
		if(existingCategory.isPresent()) {
			Category categoryToUpdate= existingCategory.get();
			categoryToUpdate.setCategoryName(productCategory.getCategoryName());
			return productCategoryRepository.save(categoryToUpdate);
		}
		throw new RuntimeException("Category not found with id:"+ id);
	}

	@Override
	public void deleteCategory(Long id) {
		
		Optional<Category> existingCategory= productCategoryRepository.findById(id);
		if(existingCategory.isPresent()) {
			productCategoryRepository.delete(existingCategory.get());
		}
		else {
			throw new RuntimeException("Category not found with id:"+ id);
		}
		
	}

}
