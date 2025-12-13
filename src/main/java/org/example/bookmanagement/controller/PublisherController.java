package org.example.bookmanagement.controller;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.PublisherRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.model.Publisher;
import org.example.bookmanagement.service.BookService;
import org.example.bookmanagement.service.PublisherService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@CrossOrigin(origins = "http://localhost:3000")
public class PublisherController {

    private final PublisherService publisherService;
    private final BookService bookService;

    public PublisherController(PublisherService publisherService, BookService bookService) {
        this.publisherService = publisherService;
        this.bookService = bookService;
    }

    // ✅ Get all publishers (Paged)
    @GetMapping
    public Page<Publisher> getAllPublishers(@PageableDefault(size = 10) Pageable pageable) {
        return publisherService.getAllPublishers(pageable);
    }

    // ✅ Get all publishers (Non-paged)
    @GetMapping("/all")
    public List<Publisher> getAllPublishersList() {
        return publisherService.getAllPublishers();
    }

    // ✅ Get publisher by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getPublisherById(@PathVariable Long id) {
        try {
            Publisher publisher = publisherService.getPublisherById(id);
            return ResponseEntity.ok(publisher);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Create a new publisher
    @PostMapping
    public ResponseEntity<?> createPublisher(@Valid @RequestBody PublisherRequest request) {
        try {
            Publisher createdPublisher = publisherService.createPublisher(request);
            return ResponseEntity.ok(createdPublisher);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Update a publisher
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePublisher(@PathVariable Long id, @Valid @RequestBody PublisherRequest request) {
        try {
            Publisher updatedPublisher = publisherService.updatePublisher(id, request);
            return ResponseEntity.ok(updatedPublisher);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Delete a publisher
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePublisher(@PathVariable Long id) {
        try {
            publisherService.deletePublisher(id);
            return ResponseEntity.ok("Publisher deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Get publishers by country
    @GetMapping("/search/country")
    public List<Publisher> getPublishersByCountry(@RequestParam String country) {
        return publisherService.findByCountry(country);
    }

    // ✅ Get all books by this publisher
    @GetMapping("/{id}/books")
    public List<Book> getBooksByPublisher(@PathVariable Long id) {
        return bookService.getBooksByPublisher(id);
    }
}
