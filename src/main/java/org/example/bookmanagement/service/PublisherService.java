package org.example.bookmanagement.service;

import org.example.bookmanagement.dto.PublisherRequest;
import org.example.bookmanagement.model.Publisher;
import org.example.bookmanagement.repository.PublisherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    /**
     * Create a new publisher
     */
    public Publisher createPublisher(PublisherRequest request) {
        // Check for duplicates
        if (publisherRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException("A publisher with this name already exists: " + request.getName());
        }

        Publisher publisher = new Publisher();
        publisher.setName(request.getName());
        publisher.setAddress(request.getAddress());
        publisher.setWebsite(request.getWebsite());
        publisher.setEmail(request.getEmail());
        publisher.setPhoneNumber(request.getPhoneNumber());
        publisher.setCountry(request.getCountry());

        return publisherRepository.save(publisher);
    }

    /**
     * Get all publishers (pageable)
     */
    public Page<Publisher> getAllPublishers(Pageable pageable) {
        return publisherRepository.findAll(pageable);
    }

    /**
     * Get all publishers (non-pageable)
     */
    public List<Publisher> getAllPublishers() {
        return publisherRepository.findAll();
    }

    /**
     * Get publisher by ID
     */
    public Publisher getPublisherById(Long id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Publisher not found with ID: " + id));
    }

    /**
     * Update an existing publisher
     */
    @Transactional
    public Publisher updatePublisher(Long id, PublisherRequest request) {
        Publisher existingPublisher = getPublisherById(id);

        existingPublisher.setName(request.getName());
        existingPublisher.setAddress(request.getAddress());
        existingPublisher.setWebsite(request.getWebsite());
        existingPublisher.setEmail(request.getEmail());
        existingPublisher.setPhoneNumber(request.getPhoneNumber());
        existingPublisher.setCountry(request.getCountry());

        return publisherRepository.save(existingPublisher);
    }

    /**
     * Delete a publisher
     */
    @Transactional
    public void deletePublisher(Long id) {
        if (!publisherRepository.existsById(id)) {
            throw new IllegalArgumentException("Publisher not found with ID: " + id);
        }
        publisherRepository.deleteById(id);
    }

    /**
     * Find publishers by country
     */
    public List<Publisher> findByCountry(String country) {
        return publisherRepository.findByCountryIgnoreCase(country);
    }
}
