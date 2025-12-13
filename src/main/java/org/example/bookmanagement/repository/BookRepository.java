package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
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

    /**
     * Find all books by a specific author
     * @param authorId the ID of the author
     * @return list of books by this author
     */
    List<Book> findByAuthor_Id(Long authorId);

    /**
     * Find all books by a specific publisher
     * @param publisherId the ID of the publisher
     * @return list of books by this publisher
     */
    List<Book> findByPublisher_Id(Long publisherId);

    /**
     * Find all books with a specific tag (case-insensitive)
     * @param tagName the name of the tag
     * @return list of books with this tag
     */
    List<Book> findByTags_NameIgnoreCase(String tagName);

    /**
     * Find all books in a specific category (case-insensitive)
     * @param category the category to search for
     * @return list of books in this category
     */
    List<Book> findByCategoryIgnoreCase(String category);

    /**
     * Find books by publication year
     * @param year the publication year
     * @return list of books published in the given year
     */
    List<Book> findByPublicationYear(Integer year);
}

