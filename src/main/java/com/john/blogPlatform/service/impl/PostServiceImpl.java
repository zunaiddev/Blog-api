package com.john.blogPlatform.service.impl;

import com.john.blogPlatform.domain.dto.PostRequest;
import com.john.blogPlatform.domain.entity.Category;
import com.john.blogPlatform.domain.entity.Post;
import com.john.blogPlatform.domain.entity.Tag;
import com.john.blogPlatform.domain.entity.User;
import com.john.blogPlatform.domain.enums.PostStatus;
import com.john.blogPlatform.repository.PostRepository;
import com.john.blogPlatform.repository.UserRepository;
import com.john.blogPlatform.service.CategoryService;
import com.john.blogPlatform.service.PostService;
import com.john.blogPlatform.service.TagService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public List<Post> getAll(Long categoryId, Long tagId) {
        if (categoryId != null && tagId != null) {
            Category category = categoryService.getCategory(categoryId);
            Tag tag = tagService.getTag(tagId);

            return postRepository.findAllByStatusAndCategoryAndTagsContaining(
                    PostStatus.PUBLISHED,
                    category,
                    tag
            );
        }

        if (categoryId != null) {
            Category category = categoryService.getCategory(categoryId);

            return postRepository.findAllByStatusAndCategory(
                    PostStatus.PUBLISHED,
                    category
            );
        }

        if (tagId != null) {
            Tag tag = tagService.getTag(tagId);

            return postRepository.findAllByStatusAndTagsContaining(
                    PostStatus.PUBLISHED,
                    tag
            );
        }

        return postRepository.findAllByStatus(PostStatus.PUBLISHED);
    }

    @Override
    public Post createPost(PostRequest post, Long userId) {
        Category category = categoryService.getCategory(post.getCategoryId());
        Set<Tag> tags = tagService.getTags(post.getTagIds());
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User with id " + userId + " not found"));

        Post newPost = Post.builder()
                .title(post.getTitle())
                .content(post.getContent())
                .readingTime(500)
                .status(post.getStatus())
                .category(category)
                .tags(tags)
                .author(user)
                .build();

        return postRepository.save(newPost);
    }

    @Override
    public void deletePost(Long id) {

    }

    @Override
    public List<Post> getDrafts(Long userId) {
        return postRepository.findAllByAuthorIdAndStatus(userId, PostStatus.DRAFT);
    }
}
