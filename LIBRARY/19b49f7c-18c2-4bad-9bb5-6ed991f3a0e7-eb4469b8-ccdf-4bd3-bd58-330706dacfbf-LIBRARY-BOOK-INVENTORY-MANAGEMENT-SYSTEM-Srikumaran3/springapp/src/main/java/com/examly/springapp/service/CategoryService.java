package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Category;

public interface CategoryService {
    Category addCategory(Category category);
    List<Category> getAllCategories();
    Page<Category>getAllCategories(Pageable pageable);
    Category getCategoryById(Long id);
    Category updateCategory(Long id, Category category);
    void deleteCategory(Long id);
}
