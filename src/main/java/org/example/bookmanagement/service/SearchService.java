package org.example.bookmanagement.service;

import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.repository.BookRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final BookRepository bookRepository;

    public SearchService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Search books by title (case-insensitive, partial match)
     */
    public List<Book> searchByTitle(String keyword) {
        List<Book> allBooks = bookRepository.findAll();
        return allBooks.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Search books by author name (case-insensitive, partial match)
     */
    public List<Book> searchByAuthor(String keyword) {
        List<Book> allBooks = bookRepository.findAll();
        return allBooks.stream()
                .filter(book -> {
                    String authorFullName = book.getAuthor().getFullName();
                    return authorFullName.toLowerCase().contains(keyword.toLowerCase());
                })
                .collect(Collectors.toList());
    }

    /**
     * Filter books by price range
     */
    public List<Book> filterByPriceRange(double min, double max) {
        List<Book> allBooks = bookRepository.findAll();
        return allBooks.stream()
                .filter(book -> book.getPrice() >= min && book.getPrice() <= max)
                .collect(Collectors.toList());
    }

    /**
     * Get books that are in stock (quantity > 0)
     */
    public List<Book> getBooksInStock() {
        List<Book> allBooks = bookRepository.findAll();
        return allBooks.stream()
                .filter(book -> book.getQuantity() > 0)
                .collect(Collectors.toList());
    }

    /**
     * Advanced search with multiple criteria
     */
    public List<Book> advancedSearch(String title, String author, String category, 
                                     Double minPrice, Double maxPrice) {
        List<Book> allBooks = bookRepository.findAll();
        
        return allBooks.stream()
                .filter(book -> {
                    // Filter by title if provided
                    if (title != null && !title.isEmpty()) {
                        if (!book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                            return false;
                        }
                    }
                    
                    // Filter by author if provided
                    if (author != null && !author.isEmpty()) {
                        String authorFullName = book.getAuthor().getFullName();
                        if (!authorFullName.toLowerCase().contains(author.toLowerCase())) {
                            return false;
                        }
                    }
                    
                    // Filter by category if provided
                    if (category != null && !category.isEmpty()) {
                        if (!book.getCategory().equalsIgnoreCase(category)) {
                            return false;
                        }
                    }
                    
                    // Filter by price range if provided
                    if (minPrice != null && book.getPrice() < minPrice) {
                        return false;
                    }
                    if (maxPrice != null && book.getPrice() > maxPrice) {
                        return false;
                    }
                    
                    return true;
                })
                .collect(Collectors.toList());
    }

    /**
     * Get all books sorted by a field
     */
    public List<Book> getAllBooksSorted(String sortBy, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("DESC") 
                ? Sort.Direction.DESC 
                : Sort.Direction.ASC;
        
        Sort sort = Sort.by(sortDirection, sortBy);
        return bookRepository.findAll(sort);
    }
}
