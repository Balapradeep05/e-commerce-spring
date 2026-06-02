package com.ecommerce.e_commerce_spring.controller;
import com.ecommerce.e_commerce_spring.Entity.Category;
import com.ecommerce.e_commerce_spring.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;


import org.springframework.web.bind.annotation.*;



import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
public class CategoryController{

    @Autowired
    private CategoryService categoryService;

        // POST - create category
        @PostMapping
        public ResponseEntity<Category> saveCategory(@RequestBody Category category) {
            Category saved = categoryService.saveCategory(category);
            return ResponseEntity.
                    status(201).
                    body(saved);
        }

        // GET - get all categories
        @GetMapping
        public ResponseEntity<List<Category>> getAllCategories() {
            List<Category> categories = categoryService.getAllCategories();
            return ResponseEntity.ok(categories);
        }

        // GET - get by id
        @GetMapping("/{id}")
        public ResponseEntity<?> getCategoryById(@PathVariable int id) {
            Optional<Category> category = categoryService.getCategoryById(id);

            if (category.isPresent()) {
                return ResponseEntity.ok(category.get());
            } else {
                return ResponseEntity.status(404).body("Category not found");
            }
        }

        // PUT - update category
        @PutMapping
        public ResponseEntity<Category> updateCategory(@RequestBody Category category) {
            Category updated = categoryService.updateCategory(category);
            return ResponseEntity.ok(updated);
        }

        // DELETE - delete by id
        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteCategory(@PathVariable int id) {
            categoryService.deleteCategory(id);
            return ResponseEntity.ok("Category deleted successfully");
        }
    }
