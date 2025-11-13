package com.john.blogPlatform.service;

import com.john.blogPlatform.domain.dto.PostRequest;
import com.john.blogPlatform.domain.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> getAll(Long category, Long tag);

    Post createPost(PostRequest post, Long userId);

    void deletePost(Long id);

    List<Post> getDrafts(Long userId);
}
