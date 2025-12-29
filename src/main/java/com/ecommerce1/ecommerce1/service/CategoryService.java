package com.ecommerce1.ecommerce1.service;

import java.util.List;
import java.util.Optional;

import com.ecommerce1.ecommerce1.entities.Category;

public interface CategoryService {
	   List<Category> getProductCategoryList();
	   Category createCategory(Category category);
	   Category updateProductCategory(Long id , Category productCategory);
	   void deleteCategory(Long id);

}
