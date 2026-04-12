package com.dauphine.blogger.controllers;

import com.dauphine.blogger.exceptions.CategoryNotFoundByIdException;
import com.dauphine.blogger.models.Category;
import com.dauphine.blogger.dto.CreationCategoryRequest;
import com.dauphine.blogger.dto.UpdateCategoryRequest;
import com.dauphine.blogger.services.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/categories")
@Tag(name = "Category Controller", description = "Manage categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService service) {
        this.categoryService = service;
    }

    @GetMapping
    @Operation(
            summary = "Get all categories",
            description = "Retrieve all categories or filter like name"
    )
    public List<Category> getAll(@RequestParam(required = false) String name) {
        return name == null || name.isBlank()
                ? categoryService.getAll()
                : categoryService.getAllLikeName(name);
    }


    @Operation(summary = "Retrieve a category by id")
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable UUID id) throws CategoryNotFoundByIdException {
        return categoryService.getById(id);
    }

    @Operation(summary = "Create a new category")
    @PostMapping
    public Category createCategory(@RequestBody CreationCategoryRequest request) {
        return categoryService.create(request.name());
    }

    @Operation(summary = "Update the name of a category")
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable UUID id,
                                   @RequestBody UpdateCategoryRequest request) throws CategoryNotFoundByIdException {
        return categoryService.update(id, request.name());
    }

    @Operation(summary = "Delete a category")
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable UUID id) {
        categoryService.deleteById(id);
        return "Category deleted";
    }

}