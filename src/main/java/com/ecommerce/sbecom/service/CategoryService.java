package com.ecommerce.sbecom.service;


import com.ecommerce.sbecom.model.Category;
import java.util.List ;

import org.springframework.stereotype.Service;

@Service
public interface CategoryService {
    List<Category> getAllCategories();
    void createCategory(Category category);
    String deleteCategory(Long categoryId);
    Category updateCategory(Category category,Long categoryId);
}
