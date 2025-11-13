package com.john.blogPlatform.domain.dto;

import com.john.blogPlatform.domain.entity.Post;
import com.john.blogPlatform.domain.entity.User;
import com.john.blogPlatform.domain.enums.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostDto {
    private String title;
    private String content;
    private PostStatus status;
    private Integer readingTime;
    private AuthorDto author;
    private CategoryDto category;
    private Set<TagDto> tags;

    public PostDto(Post post) {
        User author = post.getAuthor();

        this.title = post.getTitle();
        this.content = post.getContent();
        this.status = post.getStatus();
        this.readingTime = post.getReadingTime();
        this.author = new AuthorDto(author.getId(), "Dam name");
//        this.category = new CategoryDto(post.getCategory());
        this.category = null;
//        this.tags = post.getTags().stream()
//                .map(TagDto::new).collect(Collectors.toSet());
        this.tags = null;
    }
}

