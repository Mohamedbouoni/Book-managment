package org.example.bookmanagement.service;

import jakarta.validation.Valid;
import org.example.bookmanagement.DTO.BookRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // ✅ Constructor Injection (best practice)
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // ✅ Add a new book with duplicate checks
    public Book saveBook(@Valid BookRequest bookRequest) {
        if (bookRepository.existsByTitleIgnoreCase(bookRequest.getTitle())) {
            throw new IllegalArgumentException("A book with this title already exists!");
        }
        if (bookRepository.existsByIsbnIgnoreCase(bookRequest.getIsbn())) {
            throw new IllegalArgumentException("A book with this ISBN already exists!");
        }

        // Map BookRequest to Book entity
        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setIsbn(bookRequest.getIsbn());
        book.setPrice(bookRequest.getPrice());
        book.setQuantity(bookRequest.getQuantity());
        book.setCategory(bookRequest.getCategory());

        return bookRepository.save(book); // Persist entity
    }

    // ✅ Count all books in a category
    public int inventory(String category) {
        return bookRepository.countByCategoryIgnoreCase(category);
    }

    // ✅ Update price of all books and persist changes
    @Transactional
    public void update() {
        List<Book> books = bookRepository.findAll();
        books.forEach(book -> book.setPrice(book.getPrice() * 1.10));
        bookRepository.saveAll(books); // Permanently save all modifications
    }

    // ✅ Delete book by ISBN
    @Transactional
    public void deleteBook(String isbn) {
        if (!bookRepository.existsByIsbnIgnoreCase(isbn)) {
            throw new IllegalArgumentException("No book found with ISBN: " + isbn);
        }
        bookRepository.deleteByIsbnIgnoreCase(isbn);
    }

    // ✅ Get all books (Paged)
    public Page<Book> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    // ✅ Update a single book
    @Transactional
    public Book updateBook(Long id, BookRequest bookRequest) {
        Book existingBook = getBookById(id);
        
        // Optional: Check if new ISBN/Title conflicts with other books (excluding this one)
        // For simplicity, we skip complex exclusion checks here, but in production you'd want to check uniqueness excluding self.
        
        existingBook.setTitle(bookRequest.getTitle());
        existingBook.setAuthor(bookRequest.getAuthor());
        existingBook.setIsbn(bookRequest.getIsbn());
        existingBook.setPrice(bookRequest.getPrice());
        existingBook.setQuantity(bookRequest.getQuantity());
        existingBook.setCategory(bookRequest.getCategory());
        
        return bookRepository.save(existingBook);
    }

    // ✅ Get book by ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + id));
    }
}
