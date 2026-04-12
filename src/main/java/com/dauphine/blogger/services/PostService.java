package com.dauphine.blogger.services;

import com.dauphine.blogger.exceptions.CategoryNotFoundByIdException;
import com.dauphine.blogger.exceptions.PostNotFoundByIdException;
import com.dauphine.blogger.models.Post;

import java.util.List;
import java.util.UUID;

public interface PostService {

    List<Post> getAllByCategoryId(UUID categoryId);

    List<Post> getAll();

    Post getById(UUID id) throws PostNotFoundByIdException;

    Post create(String title, String content, UUID categoryId) throws CategoryNotFoundByIdException;

    Post update(UUID id, String title, String content, UUID categoryId)
            throws PostNotFoundByIdException, CategoryNotFoundByIdException;

    boolean deleteById(UUID id);

    List<Post> getAllByTitleOrContent(String value);

}