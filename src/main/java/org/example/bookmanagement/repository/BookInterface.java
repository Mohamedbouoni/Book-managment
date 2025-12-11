package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookInterface extends JpaRepository<Book, Long> {

    // ✅ Check if a book with a given title already exists
    boolean existsByTitle(String title);

    // ✅ Check if a book with a given ISBN already exists
    boolean existsByIsbn(String isbn);

    // ✅ Delete a book by its ISBN
    void deleteByIsbn(String isbn);

    // ✅ Count all books in a specific category
    int countByCategory(String category);
}
