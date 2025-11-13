package com.john.blogPlatform.controller;

import com.john.blogPlatform.domain.dto.CreateTagRequest;
import com.john.blogPlatform.domain.dto.TagDto;
import com.john.blogPlatform.service.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TagDto> getAllTags() {

        return tagService.getTags()
                .stream()
                .map(TagDto::new).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<TagDto> createTags(@Valid @RequestBody CreateTagRequest req) {
        return tagService.createTags(req.getTags())
                .stream().map(TagDto::new).toList();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
    }
}