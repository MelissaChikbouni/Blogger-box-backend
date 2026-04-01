package com.dauphine.blogger;

import Models.Category;
import Models.Post;
import com.dauphine.blogger.dto.CreationPostRequest;
import com.dauphine.blogger.dto.UpdatePostRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/posts")
@Tag(name = "Post Controller", description = "Manage posts")
public class PostController {

    private final List<Post> temporaryPosts;

    public PostController() {
        temporaryPosts = new ArrayList<>();

        Category cat = new Category(UUID.randomUUID(), "Tech");

        temporaryPosts.add(new Post(
                UUID.randomUUID(),
                "First post",
                "This is my first post",
                LocalDateTime.now().minusDays(1),
                cat
        ));

        temporaryPosts.add(new Post(
                UUID.randomUUID(),
                "Second post",
                "This is my second post",
                LocalDateTime.now(),
                cat
        ));
    }

    @Operation(summary = "Retrieve all posts ordered by creation date")
    @GetMapping
    public List<Post> getAllPosts() {
        return temporaryPosts.stream()
                .sorted(Comparator.comparing(Post::getCreatedDate).reversed())
                .collect(Collectors.toList());
    }

    @Operation(summary = "Retrieve a post by id")
    @GetMapping("/{id}")
    public Post getPostById(@PathVariable UUID id) {
        return temporaryPosts.stream()
                .filter(post -> post.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Operation(summary = "Create a new post")
    @PostMapping
    public Post createPost(@RequestBody CreationPostRequest request) {
        Category cat = temporaryPosts.stream()
                .map(Post::getCategory)
                .filter(c -> c != null && c.getId().equals(request.categoryId()))
                .findFirst()
                .orElse(null);
        Post post = new Post(UUID.randomUUID(), request.title(), request.content(), LocalDateTime.now(), cat);
        temporaryPosts.add(post);
        return post;
    }

    @Operation(summary = "Update a post")
    @PutMapping("/{id}")
    public Post updatePost(@PathVariable UUID id,
                           @RequestBody UpdatePostRequest request) {

        Post post = temporaryPosts.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (post != null) {
            post.setTitle(request.title());
            post.setContent(request.content());
        }

        return post;
    }

    @Operation(summary = "Delete a post")
    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable UUID id) {
        temporaryPosts.removeIf(p -> p.getId().equals(id));
        return "Post deleted";
    }
    @GetMapping("/{categoryId}/posts")
    public List<Post> getPostsByCategory(@PathVariable UUID categoryId) {
        return temporaryPosts.stream()
                .filter(post ->
                        post.getCategory() != null &&
                                post.getCategory().getId().equals(categoryId))
                .toList();
    }
}