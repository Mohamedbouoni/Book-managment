package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find authors by last name (case-insensitive)
     * @param lastName the last name to search for
     * @return list of authors with matching last name
     */
    List<Author> findByLastNameIgnoreCase(String lastName);

    /**
     * Find an author by first name and last name (case-insensitive)
     * @param firstName the first name
     * @param lastName the last name
     * @return optional containing the author if found
     */
    Optional<Author> findByFirstNameIgnoreCaseAndLastNameIgnoreCase(String firstName, String lastName);

    /**
     * Check if an author exists with the given first and last name
     * @param firstName the first name
     * @param lastName the last name
     * @return true if exists, false otherwise
     */
    boolean existsByFirstNameIgnoreCaseAndLastNameIgnoreCase(String firstName, String lastName);

    /**
     * Find authors by nationality (case-insensitive)
     * @param nationality the nationality to search for
     * @return list of authors with matching nationality
     */
    List<Author> findByNationalityIgnoreCase(String nationality);
}
