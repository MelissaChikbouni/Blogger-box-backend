package com.dauphine.blogger;

import Models.Category;
import com.dauphine.blogger.dto.CreationCategoryRequest;
import com.dauphine.blogger.dto.UpdateCategoryRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/categories")
@Tag(name = "Category Controller", description = "Manage categories")
public class CategoryController {

    private final List<Category> temporaryCategories;

    public CategoryController() {
        temporaryCategories = new ArrayList<>();

        temporaryCategories.add(new Category(UUID.randomUUID(), "Tech"));
        temporaryCategories.add(new Category(UUID.randomUUID(), "Sport"));
        temporaryCategories.add(new Category(UUID.randomUUID(), "Travel"));
    }

    @Operation(summary = "Retrieve all categories")
    @GetMapping
    public List<Category> retrieveAllCategories() {
        return temporaryCategories;
    }

    @Operation(summary = "Retrieve a category by id")
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable UUID id) {
        return temporaryCategories.stream()
                .filter(cat -> cat.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Operation(summary = "Create a new category")
    @PostMapping
    public Category createCategory(@RequestBody CreationCategoryRequest request) {
        Category category = new Category(UUID.randomUUID(), request.name());
        temporaryCategories.add(category);
        return category;
    }

    @Operation(summary = "Update the name of a category")
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable UUID id,
                                   @RequestBody UpdateCategoryRequest request) {

        Category category = temporaryCategories.stream()
                .filter(cat -> cat.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (category != null) {
            category.setName(request.name());
        }

        return category;
    }

    @Operation(summary = "Delete a category")
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable UUID id) {
        temporaryCategories.removeIf(cat -> cat.getId().equals(id));
        return "Category deleted";
    }

}