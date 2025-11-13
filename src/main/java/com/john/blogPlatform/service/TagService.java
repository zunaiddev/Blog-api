package com.john.blogPlatform.service;

import com.john.blogPlatform.domain.entity.Tag;

import java.util.List;
import java.util.Set;

public interface TagService {
    List<Tag> getTags();

    Set<Tag> getTags(Set<Long> ids);

    List<Tag> createTags(Set<String> tags);

    void deleteTag(Long id);

    Tag getTag(Long tagId);
}
