package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    /**
     * Find a tag by name (case-insensitive)
     * @param name the tag name to search for
     * @return optional containing the tag if found
     */
    Optional<Tag> findByNameIgnoreCase(String name);

    /**
     * Check if a tag exists with the given name
     * @param name the tag name to check
     * @return true if exists, false otherwise
     */
    boolean existsByNameIgnoreCase(String name);
}
