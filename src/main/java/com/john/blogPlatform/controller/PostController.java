package com.john.blogPlatform.controller;

import com.john.blogPlatform.domain.dto.PostDto;
import com.john.blogPlatform.domain.dto.PostRequest;
import com.john.blogPlatform.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<PostDto> getAllPosts(
            @RequestParam(required = false) Long category,
            @RequestParam(required = false) Long tag) {
        return postService.getAll(category, tag).stream()
                .map(PostDto::new).toList();
    }

    @GetMapping("/drafts")
    @ResponseStatus(HttpStatus.OK)
    public List<PostDto> getDraftPosts(@RequestAttribute Long userId) {
        return postService.getDrafts(userId)
                .stream().map(PostDto::new).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostDto createPost(@RequestBody @Valid PostRequest req, @RequestAttribute Long userId) {
        return new PostDto(postService.createPost(req, userId));
    }
}
