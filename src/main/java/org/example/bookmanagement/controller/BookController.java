package org.example.bookmanagement.controller;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.BookRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    // Constructor injection
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // ✅ Get all books (Paged)
    @GetMapping
    public Page<Book> getAllBooks(@PageableDefault(size = 10) Pageable pageable) {
        return bookService.getAllBooks(pageable);
    }

    // ✅ Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        try {
            Book book = bookService.getBookById(id);
            return ResponseEntity.ok(book);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Create a new book
    @PostMapping("/saveBook")
    public ResponseEntity<?> addBook(@Valid @RequestBody BookRequest request) {
        // GlobalExceptionHandler will handle exceptions
        Book savedBook = bookService.saveBook(request);
        return ResponseEntity.ok(savedBook);
    }

    // ✅ Update a single book
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        Book updatedBook = bookService.updateBook(id, request);
        return ResponseEntity.ok(updatedBook);
    }


    // ✅ Retrieve total number of books in a specific category
    @GetMapping("/inventory")
    public ResponseEntity<Integer> getInventory(@RequestParam String category) {
        int count = bookService.inventory(category);
        return ResponseEntity.ok(count);
    }

    // ✅ Update price of all books by 10%
    @PutMapping("/updateBook")
    public ResponseEntity<String> updatePrice() {
        bookService.update();
        return ResponseEntity.ok("All book prices updated by 10%");
    }

    // ✅ Delete a book by ISBN
    @DeleteMapping("/DeleteBook/{isbn}")
    public ResponseEntity<?> deleteBook(@PathVariable String isbn) {
        try {
            bookService.deleteBook(isbn);
            return ResponseEntity.ok("Book deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

