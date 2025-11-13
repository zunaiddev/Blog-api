package com.john.blogPlatform.repository;

import com.john.blogPlatform.domain.entity.Category;
import com.john.blogPlatform.domain.entity.Post;
import com.john.blogPlatform.domain.entity.Tag;
import com.john.blogPlatform.domain.enums.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tag);

    List<Post> findAllByStatusAndCategory(PostStatus status, Category category);

    List<Post> findAllByStatusAndTagsContaining(PostStatus status, Tag tag);

    List<Post> findAllByStatus(PostStatus postStatus);

    List<Post> findAllByAuthorIdAndStatus(Long id, PostStatus status);
}
