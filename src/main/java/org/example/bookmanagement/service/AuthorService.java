package org.example.bookmanagement.service;

import org.example.bookmanagement.dto.AuthorRequest;
import org.example.bookmanagement.model.Author;
import org.example.bookmanagement.repository.AuthorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    /**
     * Create a new author
     */
    public Author createAuthor(AuthorRequest request) {
        // Check for duplicates
        if (authorRepository.existsByFirstNameIgnoreCaseAndLastNameIgnoreCase(
                request.getFirstName(), request.getLastName())) {
            throw new IllegalArgumentException(
                    "An author with this name already exists: " + request.getFirstName() + " " + request.getLastName());
        }

        Author author = new Author();
        author.setFirstName(request.getFirstName());
        author.setLastName(request.getLastName());
        author.setBiography(request.getBiography());
        author.setBirthDate(request.getBirthDate());
        author.setNationality(request.getNationality());
        author.setWebsite(request.getWebsite());

        return authorRepository.save(author);
    }

    /**
     * Get all authors (pageable)
     */
    public Page<Author> getAllAuthors(Pageable pageable) {
        return authorRepository.findAll(pageable);
    }

    /**
     * Get all authors (non-pageable)
     */
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    /**
     * Get author by ID
     */
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with ID: " + id));
    }

    /**
     * Update an existing author
     */
    @Transactional
    public Author updateAuthor(Long id, AuthorRequest request) {
        Author existingAuthor = getAuthorById(id);

        existingAuthor.setFirstName(request.getFirstName());
        existingAuthor.setLastName(request.getLastName());
        existingAuthor.setBiography(request.getBiography());
        existingAuthor.setBirthDate(request.getBirthDate());
        existingAuthor.setNationality(request.getNationality());
        existingAuthor.setWebsite(request.getWebsite());

        return authorRepository.save(existingAuthor);
    }

    /**
     * Delete an author
     */
    @Transactional
    public void deleteAuthor(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new IllegalArgumentException("Author not found with ID: " + id);
        }
        authorRepository.deleteById(id);
    }

    /**
     * Find authors by last name
     */
    public List<Author> findByLastName(String lastName) {
        return authorRepository.findByLastNameIgnoreCase(lastName);
    }

    /**
     * Find authors by nationality
     */
    public List<Author> findByNationality(String nationality) {
        return authorRepository.findByNationalityIgnoreCase(nationality);
    }
}
