package org.example.bookmanagement.service;

import org.example.bookmanagement.dto.TagRequest;
import org.example.bookmanagement.model.Tag;
import org.example.bookmanagement.repository.TagRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    /**
     * Create a new tag
     */
    public Tag createTag(TagRequest request) {
        // Check for duplicates
        if (tagRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException("A tag with this name already exists: " + request.getName());
        }

        Tag tag = new Tag();
        tag.setName(request.getName());
        tag.setDescription(request.getDescription());
        tag.setColorCode(request.getColorCode());

        return tagRepository.save(tag);
    }

    /**
     * Get all tags (pageable)
     */
    public Page<Tag> getAllTags(Pageable pageable) {
        return tagRepository.findAll(pageable);
    }

    /**
     * Get all tags (non-pageable)
     */
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    /**
     * Get tag by ID
     */
    public Tag getTagById(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tag not found with ID: " + id));
    }

    /**
     * Update an existing tag
     */
    @Transactional
    public Tag updateTag(Long id, TagRequest request) {
        Tag existingTag = getTagById(id);

        existingTag.setName(request.getName());
        existingTag.setDescription(request.getDescription());
        existingTag.setColorCode(request.getColorCode());

        return tagRepository.save(existingTag);
    }

    /**
     * Delete a tag
     */
    @Transactional
    public void deleteTag(Long id) {
        if (!tagRepository.existsById(id)) {
            throw new IllegalArgumentException("Tag not found with ID: " + id);
        }
        tagRepository.deleteById(id);
    }
}
