package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PublisherRepository extends JpaRepository<Publisher, Long> {

    /**
     * Find a publisher by name (case-insensitive)
     * @param name the publisher name to search for
     * @return optional containing the publisher if found
     */
    Optional<Publisher> findByNameIgnoreCase(String name);

    /**
     * Check if a publisher exists with the given name
     * @param name the publisher name to check
     * @return true if exists, false otherwise
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Find publishers by country (case-insensitive)
     * @param country the country to search for
     * @return list of publishers in the given country
     */
    List<Publisher> findByCountryIgnoreCase(String country);
}
