package com.john.blogPlatform.service.impl;

import com.john.blogPlatform.domain.entity.Tag;
import com.john.blogPlatform.repository.TagRepository;
import com.john.blogPlatform.service.TagService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {
    private final TagRepository tagRepository;

    @Override
    public List<Tag> getTags() {
        return tagRepository.findAllWithPostCount();
    }

    @Override
    public Set<Tag> getTags(Set<Long> ids) {
        return new HashSet<>(tagRepository.findAllById(ids));
    }

    @Transactional
    @Override
    public List<Tag> createTags(Set<String> tags) {
        List<Tag> existingTags = tagRepository.findByNameIn(tags);

        Set<String> existingTagNames = existingTags.stream()
                .map(Tag::getName).collect(Collectors.toSet());

        List<Tag> tagsToSave = tags.stream()
                .filter(name -> !existingTagNames.contains(name))
                .map(name -> new Tag(null, name, new HashSet<>()))
                .collect(Collectors.toList());

        List<Tag> savedTags = new ArrayList<>();

        if (!tagsToSave.isEmpty()) {
            savedTags = tagRepository.saveAll(tagsToSave);
        }

        savedTags.addAll(existingTags);

        return savedTags;
    }

    @Override
    public void deleteTag(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("tag with id " + id + " not found"));

        if (!tag.getPosts().isEmpty()) {
            throw new IllegalStateException("Could Not delete tag while posts associated with it");
        }

        tagRepository.delete(tag);
    }

    @Override
    public Tag getTag(Long tagId) {
        return tagRepository.findById(tagId)
                .orElseThrow(() -> new EntityNotFoundException("tag with id " + tagId + " not found"));
    }
}