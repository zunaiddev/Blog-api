package com.john.blogPlatform.service.impl;

import com.john.blogPlatform.domain.entity.Category;
import com.john.blogPlatform.repository.CategoryRepository;
import com.john.blogPlatform.service.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount();
    }

    @Override
    public Category createCategory(Category category) {
        String name = category.getName();

        if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
            throw new IllegalArgumentException("category with " + name + " already exists");
        }

        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No Category with id " + id));

        if (!category.getPosts().isEmpty()) {
            throw new IllegalStateException("Could Not delete category while posts associated with it");
        }

        categoryRepository.delete(category);
    }

    @Override
    public Category getCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Could not find category with id " + id));
    }
}