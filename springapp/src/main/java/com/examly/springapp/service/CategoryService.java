package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    // Used by POST /api/categories (Day10_testAddCategory)
    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }

    
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

   
    public Category getCategoryById(Long id) {

        Optional<Category> opt = categoryRepo.findById(id);

        if (opt.isPresent()) {
            return opt.get();
        } else {
            return null;
        }
    }

   
    public Category updateCategory(Long id, Category category) {

        Optional<Category> opt = categoryRepo.findById(id);

        if (opt.isEmpty()) {
            return null;
        }

        Category existing = opt.get();
        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());

        return categoryRepo.save(existing);
    }
}

