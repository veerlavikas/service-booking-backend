package com.example.auth.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.auth.model.Category;
import com.example.auth.model.SubCategory;
import com.example.auth.repository.CategoryRepository;
import com.example.auth.repository.SubCategoryRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;
    

    public CategoryController(CategoryRepository categoryRepository, SubCategoryRepository subCategoryRepository) {
		super();
		this.categoryRepository = categoryRepository;
		this.subCategoryRepository = subCategoryRepository;
	}

	@GetMapping
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    @GetMapping("/{id}/subcategories")
    public List<SubCategory> getSubCategories(@PathVariable Long id) {
        return subCategoryRepository.findByCategoryId(id);
    }
}
