package org.example.bookmanagement.controller;

import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    /**
     * Search books by title
     * GET /api/search/title?keyword=clean
     */
    @GetMapping("/title")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String keyword) {
        List<Book> books = searchService.searchByTitle(keyword);
        return ResponseEntity.ok(books);
    }

    /**
     * Search books by author
     * GET /api/search/author?keyword=martin
     */
    @GetMapping("/author")
    public ResponseEntity<List<Book>> searchByAuthor(@RequestParam String keyword) {
        List<Book> books = searchService.searchByAuthor(keyword);
        return ResponseEntity.ok(books);
    }

    /**
     * Filter books by price range
     * GET /api/search/price?min=20&max=50
     */
    @GetMapping("/price")
    public ResponseEntity<List<Book>> filterByPrice(
            @RequestParam double min,
            @RequestParam double max) {
        List<Book> books = searchService.filterByPriceRange(min, max);
        return ResponseEntity.ok(books);
    }

    /**
     * Get books in stock
     * GET /api/search/in-stock
     */
    @GetMapping("/in-stock")
    public ResponseEntity<List<Book>> getBooksInStock() {
        List<Book> books = searchService.getBooksInStock();
        return ResponseEntity.ok(books);
    }

    /**
     * Advanced search with multiple criteria
     * GET /api/search/advanced?title=code&author=martin&category=Programming&minPrice=20&maxPrice=100
     */
    @GetMapping("/advanced")
    public ResponseEntity<List<Book>> advancedSearch(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {
        List<Book> books = searchService.advancedSearch(title, author, category, minPrice, maxPrice);
        return ResponseEntity.ok(books);
    }

    /**
     * Get all books sorted
     * GET /api/search/sorted?sortBy=price&direction=ASC
     */
    @GetMapping("/sorted")
    public ResponseEntity<List<Book>> getAllBooksSorted(
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        List<Book> books = searchService.getAllBooksSorted(sortBy, direction);
        return ResponseEntity.ok(books);
    }
}
