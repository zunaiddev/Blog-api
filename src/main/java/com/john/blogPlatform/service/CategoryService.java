package com.john.blogPlatform.service;

import com.john.blogPlatform.domain.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> listCategories();

    Category createCategory(Category category);

    void deleteCategory(Long id);

    Category getCategory(Long id);
}
