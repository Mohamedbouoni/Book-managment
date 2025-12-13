package org.example.bookmanagement.controller;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.AuthorRequest;
import org.example.bookmanagement.model.Author;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.service.AuthorService;
import org.example.bookmanagement.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthorController {

    private final AuthorService authorService;
    private final BookService bookService;

    public AuthorController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    // ✅ Get all authors (Paged)
    @GetMapping
    public Page<Author> getAllAuthors(@PageableDefault(size = 10) Pageable pageable) {
        return authorService.getAllAuthors(pageable);
    }

    // ✅ Get all authors (Non-paged)
    @GetMapping("/all")
    public List<Author> getAllAuthorsList() {
        return authorService.getAllAuthors();
    }

    // ✅ Get author by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable Long id) {
        try {
            Author author = authorService.getAuthorById(id);
            return ResponseEntity.ok(author);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Create a new author
    @PostMapping
    public ResponseEntity<?> createAuthor(@Valid @RequestBody AuthorRequest request) {
        try {
            Author createdAuthor = authorService.createAuthor(request);
            return ResponseEntity.ok(createdAuthor);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Update an author
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAuthor(@PathVariable Long id, @Valid @RequestBody AuthorRequest request) {
        try {
            Author updatedAuthor = authorService.updateAuthor(id, request);
            return ResponseEntity.ok(updatedAuthor);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Delete an author
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable Long id) {
        try {
            authorService.deleteAuthor(id);
            return ResponseEntity.ok("Author deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Get authors by last name
    @GetMapping("/search/lastname")
    public List<Author> getAuthorsByLastName(@RequestParam String lastName) {
        return authorService.findByLastName(lastName);
    }

    // ✅ Get authors by nationality
    @GetMapping("/search/nationality")
    public List<Author> getAuthorsByNationality(@RequestParam String nationality) {
        return authorService.findByNationality(nationality);
    }

    // ✅ Get all books by this author
    @GetMapping("/{id}/books")
    public List<Book> getBooksByAuthor(@PathVariable Long id) {
        return bookService.getBooksByAuthor(id);
    }
}
