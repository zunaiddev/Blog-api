package com.john.blogPlatform.domain.dto;

import com.john.blogPlatform.domain.entity.Tag;
import com.john.blogPlatform.domain.enums.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TagDto {
    private long id;
    private String name;
    private long postCount;

    public TagDto(Tag tag) {
        this.id = tag.getId();
        this.name = tag.getName();
        this.postCount = tag.getPosts().stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}