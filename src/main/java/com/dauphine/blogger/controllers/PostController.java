package com.dauphine.blogger.controllers;

import com.dauphine.blogger.dto.CreationPostRequest;
import com.dauphine.blogger.dto.UpdatePostRequest;
import com.dauphine.blogger.exceptions.CategoryNotFoundByIdException;
import com.dauphine.blogger.exceptions.PostNotFoundByIdException;
import com.dauphine.blogger.models.Post;
import com.dauphine.blogger.services.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/posts")
@Tag(name = "Post Controller", description = "Manage posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @Operation(summary = "Retrieve all posts ordered by creation date or filter by title/content")
    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts(@RequestParam(required = false) String value) {
        List<Post> posts = value == null || value.isBlank()
                ? postService.getAll()
                : postService.getAllByTitleOrContent(value);

        List<Post> sortedPosts = posts.stream()
                .sorted(Comparator.comparing(Post::getCreatedDate).reversed())
                .toList();
        return ResponseEntity.ok(sortedPosts);
    }

    @Operation(summary = "Retrieve a post by id")
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable UUID id) throws PostNotFoundByIdException {
        return ResponseEntity.ok(postService.getById(id));
    }

    @Operation(summary = "Create a new post")
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody CreationPostRequest request) throws CategoryNotFoundByIdException {
        Post createdPost = postService.create(request.title(), request.content(), request.categoryId());
        return ResponseEntity.created(URI.create("/v1/posts/" + createdPost.getId())).body(createdPost);
    }

    @Operation(summary = "Update a post")
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable UUID id,
                                           @RequestBody UpdatePostRequest request) throws PostNotFoundByIdException, CategoryNotFoundByIdException {
        Post existingPost = postService.getById(id);
        UUID categoryId = existingPost.getCategory() != null ? existingPost.getCategory().getId() : null;
        return ResponseEntity.ok(postService.update(id, request.title(), request.content(), categoryId));
    }

    @Operation(summary = "Delete a post")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable UUID id) {
        postService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{categoryId}/posts")
    public ResponseEntity<List<Post>> getPostsByCategory(@PathVariable UUID categoryId) {
        return ResponseEntity.ok(postService.getAllByCategoryId(categoryId));
    }
}