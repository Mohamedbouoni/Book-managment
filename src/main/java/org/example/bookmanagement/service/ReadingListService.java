package org.example.bookmanagement.service;

import org.example.bookmanagement.dto.ReadingListRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.model.ReadingList;
import org.example.bookmanagement.model.ReadingList.ReadingListStatus;
import org.example.bookmanagement.repository.BookRepository;
import org.example.bookmanagement.repository.ReadingListRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReadingListService {

    private final ReadingListRepository readingListRepository;
    private final BookRepository bookRepository;

    public ReadingListService(ReadingListRepository readingListRepository, BookRepository bookRepository) {
        this.readingListRepository = readingListRepository;
        this.bookRepository = bookRepository;
    }

    /**
     * Create a new reading list
     */
    @Transactional
    public ReadingList createReadingList(ReadingListRequest request) {
        ReadingList readingList = new ReadingList();
        readingList.setName(request.getName());
        readingList.setDescription(request.getDescription());
        readingList.setStatus(request.getStatus());

        // Add books if provided
        if (request.getBookIds() != null && !request.getBookIds().isEmpty()) {
            List<Book> books = bookRepository.findAllById(request.getBookIds());
            readingList.setBooks(books);
        }

        return readingListRepository.save(readingList);
    }

    /**
     * Get all reading lists (pageable)
     */
    public Page<ReadingList> getAllReadingLists(Pageable pageable) {
        return readingListRepository.findAll(pageable);
    }

    /**
     * Get all reading lists (non-pageable)
     */
    public List<ReadingList> getAllReadingLists() {
        return readingListRepository.findAll();
    }

    /**
     * Get reading list by ID
     */
    public ReadingList getReadingListById(Long id) {
        return readingListRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reading list not found with ID: " + id));
    }

    /**
     * Update a reading list
     */
    @Transactional
    public ReadingList updateReadingList(Long id, ReadingListRequest request) {
        ReadingList existingList = getReadingListById(id);

        existingList.setName(request.getName());
        existingList.setDescription(request.getDescription());
        existingList.setStatus(request.getStatus());

        // Update books if provided
        if (request.getBookIds() != null) {
            List<Book> books = bookRepository.findAllById(request.getBookIds());
            existingList.setBooks(books);
        }

        return readingListRepository.save(existingList);
    }

    /**
     * Delete a reading list
     */
    @Transactional
    public void deleteReadingList(Long id) {
        if (!readingListRepository.existsById(id)) {
            throw new IllegalArgumentException("Reading list not found with ID: " + id);
        }
        readingListRepository.deleteById(id);
    }

    /**
     * Add a book to a reading list
     */
    @Transactional
    public ReadingList addBookToList(Long listId, Long bookId) {
        ReadingList readingList = getReadingListById(listId);
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + bookId));

        if (!readingList.getBooks().contains(book)) {
            readingList.getBooks().add(book);
            return readingListRepository.save(readingList);
        }

        return readingList;
    }

    /**
     * Remove a book from a reading list
     */
    @Transactional
    public ReadingList removeBookFromList(Long listId, Long bookId) {
        ReadingList readingList = getReadingListById(listId);
        readingList.getBooks().removeIf(book -> book.getId().equals(bookId));
        return readingListRepository.save(readingList);
    }

    /**
     * Get reading lists by status
     */
    public List<ReadingList> getReadingListsByStatus(ReadingListStatus status) {
        return readingListRepository.findByStatus(status);
    }
}
