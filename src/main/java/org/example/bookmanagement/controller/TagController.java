package org.example.bookmanagement.controller;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.TagRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.model.Tag;
import org.example.bookmanagement.service.BookService;
import org.example.bookmanagement.service.TagService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService tagService;
    private final BookService bookService;

    public TagController(TagService tagService, BookService bookService) {
        this.tagService = tagService;
        this.bookService = bookService;
    }

    // ✅ Get all tags (Paged)
    @GetMapping
    public Page<Tag> getAllTags(@PageableDefault(size = 10) Pageable pageable) {
        return tagService.getAllTags(pageable);
    }

    // ✅ Get all tags (Non-paged)
    @GetMapping("/all")
    public List<Tag> getAllTagsList() {
        return tagService.getAllTags();
    }

    // ✅ Get tag by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getTagById(@PathVariable Long id) {
        try {
            Tag tag = tagService.getTagById(id);
            return ResponseEntity.ok(tag);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Create a new tag
    @PostMapping
    public ResponseEntity<?> createTag(@Valid @RequestBody TagRequest request) {
        try {
            Tag createdTag = tagService.createTag(request);
            return ResponseEntity.ok(createdTag);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Update a tag
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTag(@PathVariable Long id, @Valid @RequestBody TagRequest request) {
        try {
            Tag updatedTag = tagService.updateTag(id, request);
            return ResponseEntity.ok(updatedTag);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Delete a tag
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTag(@PathVariable Long id) {
        try {
            tagService.deleteTag(id);
            return ResponseEntity.ok("Tag deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Get all books with this tag
    @GetMapping("/{tagName}/books")
    public List<Book> getBooksByTag(@PathVariable String tagName) {
        return bookService.getBooksByTag(tagName);
    }
}
