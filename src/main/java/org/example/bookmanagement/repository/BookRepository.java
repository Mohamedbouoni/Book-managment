package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Check if a book exists with the given title (case-insensitive)
     * @param title the title to search for
     * @return true if a book with this title exists, false otherwise
     */
    boolean existsByTitleIgnoreCase(String title);

    /**
     * Check if a book exists with the given ISBN (case-insensitive)
     * @param isbn the ISBN to search for
     * @return true if a book with this ISBN exists, false otherwise
     */
    boolean existsByIsbnIgnoreCase(String isbn);

    /**
     * Delete a book by its ISBN (case-insensitive)
     * @param isbn the ISBN of the book to delete
     */
    void deleteByIsbnIgnoreCase(String isbn);

    /**
     * Count the number of books in a specific category (case-insensitive)
     * @param category the category to count
     * @return the number of books in this category
     */
    int countByCategoryIgnoreCase(String category);

    /**
     * Find a book by its ISBN (case-insensitive)
     * @param isbn the ISBN to search for
     * @return an Optional containing the book if found, empty otherwise
     */
    Optional<Book> findByIsbnIgnoreCase(String isbn);
}
