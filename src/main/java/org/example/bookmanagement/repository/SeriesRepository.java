package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Series;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeriesRepository extends JpaRepository<Series, Long> {

    /**
     * Find a series by name (case-insensitive)
     * @param name the series name
     * @return optional containing the series if found
     */
    Optional<Series> findByNameIgnoreCase(String name);

    /**
     * Check if a series exists with the given name
     * @param name the series name
     * @return true if exists, false otherwise
     */
    boolean existsByNameIgnoreCase(String name);
}
