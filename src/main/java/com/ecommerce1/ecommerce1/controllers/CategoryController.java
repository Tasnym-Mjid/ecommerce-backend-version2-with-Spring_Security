package com.ecommerce1.ecommerce1.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce1.ecommerce1.entities.Category;
import com.ecommerce1.ecommerce1.service.CategoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/category")
@CrossOrigin
@Slf4j
@RequiredArgsConstructor
public class CategoryController {

	private final CategoryService categoryService;
	
	@GetMapping
	public List<Category> getCategoryList(){
		return categoryService.getProductCategoryList();
	}
	
	@PostMapping
	public Category createCategory(@RequestBody Category category){
		return categoryService.createCategory(category);
	}
	
	@PutMapping("/{id}")
	public Category updateCategory(@PathVariable Long id, @RequestBody Category category){
		return categoryService.updateProductCategory(id, category);
	}
	
	@DeleteMapping("/{id}")
	public String deleteCategory(@PathVariable Long id){
		 categoryService.deleteCategory(id);
		 return "Category with ID:" + id+ "deleted successfully";
	}
}
