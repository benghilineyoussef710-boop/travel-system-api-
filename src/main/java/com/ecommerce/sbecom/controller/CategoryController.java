package com.ecommerce.sbecom.controller;


import java.util.List ;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping ;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import com.ecommerce.sbecom.model.Category;
import com.ecommerce.sbecom.service.CategoryService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
public class CategoryController {

    @Autowired

    private CategoryService  categories;

    public CategoryController(CategoryService categories) {
        this.categories = categories;
    }


    @GetMapping("/api/public/categories")
    public List<Category> getAllCategories(){
        return categories.getAllCategories();
    }

    @PostMapping("/api/public/categories")
    public String createCategory(@RequestBody Category category){
        categories.createCategory(category);
        return "category has been added successfully";
    }

    @DeleteMapping("/api/admin/categories/{categoryId}")
    public  ResponseEntity<String> deleteCategory(@PathVariable  Long categoryId){
        try{
            String status = categories.deleteCategory(categoryId);
            return new ResponseEntity<>(status, HttpStatus.OK );            
        }catch(ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }

    }
    @PutMapping("/api/admin/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category , @PathVariable  Long categoryId){

        try {
            Category status = categories.updateCategory(category, categoryId);
            return new ResponseEntity<>("category saved " + status , HttpStatus.OK ); 
        } catch(ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }        
    }
}

