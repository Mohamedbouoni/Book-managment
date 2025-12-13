package org.example.bookmanagement.service;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.BookRequest;
import org.example.bookmanagement.model.Author;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.model.Publisher;
import org.example.bookmanagement.model.Series;
import org.example.bookmanagement.model.Tag;
import org.example.bookmanagement.repository.AuthorRepository;
import org.example.bookmanagement.repository.BookRepository;
import org.example.bookmanagement.repository.PublisherRepository;
import org.example.bookmanagement.repository.SeriesRepository;
import org.example.bookmanagement.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;
    private final TagRepository tagRepository;
    private final SeriesRepository seriesRepository;

    // ✅ Constructor Injection (best practice)
    public BookService(BookRepository bookRepository, 
                       AuthorRepository authorRepository,
                       PublisherRepository publisherRepository,
                       TagRepository tagRepository,
                       SeriesRepository seriesRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
        this.tagRepository = tagRepository;
        this.seriesRepository = seriesRepository;
    }

    // ✅ Add a new book with duplicate checks
    @Transactional
    public Book saveBook(@Valid BookRequest bookRequest) {
        if (bookRepository.existsByTitleIgnoreCase(bookRequest.getTitle())) {
            throw new IllegalArgumentException("A book with this title already exists!");
        }
        if (bookRepository.existsByIsbnIgnoreCase(bookRequest.getIsbn())) {
            throw new IllegalArgumentException("A book with this ISBN already exists!");
        }

        // Fetch and validate Author (required)
        Author author = authorRepository.findById(bookRequest.getAuthorId())
                .orElseThrow(() -> new IllegalArgumentException("Author not found with ID: " + bookRequest.getAuthorId()));

        // Fetch and validate Publisher (optional)
        Publisher publisher = null;
        if (bookRequest.getPublisherId() != null) {
            publisher = publisherRepository.findById(bookRequest.getPublisherId())
                    .orElseThrow(() -> new IllegalArgumentException("Publisher not found with ID: " + bookRequest.getPublisherId()));
        }

        // Fetch and validate Tags (optional)
        List<Tag> tags = new ArrayList<>();
        if (bookRequest.getTagIds() != null && !bookRequest.getTagIds().isEmpty()) {
            tags = tagRepository.findAllById(bookRequest.getTagIds());
            if (tags.size() != bookRequest.getTagIds().size()) {
                throw new IllegalArgumentException("One or more tag IDs are invalid");
            }
        }

        // Fetch and validate Series (optional)
        Series series = null;
        if (bookRequest.getSeriesId() != null) {
            series = seriesRepository.findById(bookRequest.getSeriesId())
                    .orElseThrow(() -> new IllegalArgumentException("Series not found with ID: " + bookRequest.getSeriesId()));
        }

        // Map BookRequest to Book entity
        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setIsbn(bookRequest.getIsbn());
        book.setPrice(bookRequest.getPrice());
        book.setQuantity(bookRequest.getQuantity());
        book.setCategory(bookRequest.getCategory());
        book.setPublicationYear(bookRequest.getPublicationYear());
        book.setDescription(bookRequest.getDescription());
        book.setCoverImageUrl(bookRequest.getCoverImageUrl());
        book.setTags(tags);
        book.setSeries(series);
        book.setSeriesOrder(bookRequest.getSeriesOrder());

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
        
        // Fetch and validate Author (required)
        Author author = authorRepository.findById(bookRequest.getAuthorId())
                .orElseThrow(() -> new IllegalArgumentException("Author not found with ID: " + bookRequest.getAuthorId()));

        // Fetch and validate Publisher (optional)
        Publisher publisher = null;
        if (bookRequest.getPublisherId() != null) {
            publisher = publisherRepository.findById(bookRequest.getPublisherId())
                    .orElseThrow(() -> new IllegalArgumentException("Publisher not found with ID: " + bookRequest.getPublisherId()));
        }

        // Fetch and validate Tags (optional)
        List<Tag> tags = new ArrayList<>();
        if (bookRequest.getTagIds() != null && !bookRequest.getTagIds().isEmpty()) {
            tags = tagRepository.findAllById(bookRequest.getTagIds());
            if (tags.size() != bookRequest.getTagIds().size()) {
                throw new IllegalArgumentException("One or more tag IDs are invalid");
            }
        }

        // Fetch and validate Series (optional)
        Series series = null;
        if (bookRequest.getSeriesId() != null) {
            series = seriesRepository.findById(bookRequest.getSeriesId())
                    .orElseThrow(() -> new IllegalArgumentException("Series not found with ID: " + bookRequest.getSeriesId()));
        }
        
        existingBook.setTitle(bookRequest.getTitle());
        existingBook.setAuthor(author);
        existingBook.setPublisher(publisher);
        existingBook.setIsbn(bookRequest.getIsbn());
        existingBook.setPrice(bookRequest.getPrice());
        existingBook.setQuantity(bookRequest.getQuantity());
        existingBook.setCategory(bookRequest.getCategory());
        existingBook.setPublicationYear(bookRequest.getPublicationYear());
        existingBook.setDescription(bookRequest.getDescription());
        existingBook.setCoverImageUrl(bookRequest.getCoverImageUrl());
        existingBook.setTags(tags);
        existingBook.setSeries(series);
        existingBook.setSeriesOrder(bookRequest.getSeriesOrder());
        
        return bookRepository.save(existingBook);
    }

    // ✅ Get book by ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + id));
    }

    // ✅ Get books by author ID
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthor_Id(authorId);
    }

    // ✅ Get books by publisher ID
    public List<Book> getBooksByPublisher(Long publisherId) {
        return bookRepository.findByPublisher_Id(publisherId);
    }

    // ✅ Get books by tag name
    public List<Book> getBooksByTag(String tagName) {
        return bookRepository.findByTags_NameIgnoreCase(tagName);
    }

    // ✅ Get books by category
    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategoryIgnoreCase(category);
    }

    // ✅ Get books by publication year
    public List<Book> getBooksByYear(Integer year) {
        return bookRepository.findByPublicationYear(year);
    }
}

