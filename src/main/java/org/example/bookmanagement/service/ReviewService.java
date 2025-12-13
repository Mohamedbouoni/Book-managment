package org.example.bookmanagement.service;

import org.example.bookmanagement.dto.ReviewRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.model.Review;
import org.example.bookmanagement.repository.BookRepository;
import org.example.bookmanagement.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;

    public ReviewService(ReviewRepository reviewRepository, BookRepository bookRepository) {
        this.reviewRepository = reviewRepository;
        this.bookRepository = bookRepository;
    }

    /**
     * Create a new review and update book's average rating
     */
    @Transactional
    public Review createReview(ReviewRequest request) {
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + request.getBookId()));

        Review review = new Review();
        review.setBook(book);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setReviewerName(request.getReviewerName());

        Review savedReview = reviewRepository.save(review);

        // Update book's average rating
        book.updateAverageRating();
        bookRepository.save(book);

        return savedReview;
    }

    /**
     * Get all reviews (pageable)
     */
    public Page<Review> getAllReviews(Pageable pageable) {
        return reviewRepository.findAll(pageable);
    }

    /**
     * Get review by ID
     */
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Review not found with ID: " + id));
    }

    /**
     * Get reviews for a specific book
     */
    public List<Review> getReviewsByBook(Long bookId) {
        return reviewRepository.findByBook_Id(bookId);
    }

    /**
     * Update a review
     */
    @Transactional
    public Review updateReview(Long id, ReviewRequest request) {
        Review existingReview = getReviewById(id);

        existingReview.setRating(request.getRating());
        existingReview.setComment(request.getComment());
        existingReview.setReviewerName(request.getReviewerName());

        Review updatedReview = reviewRepository.save(existingReview);

        // Update book's average rating
        Book book = existingReview.getBook();
        book.updateAverageRating();
        bookRepository.save(book);

        return updatedReview;
    }

    /**
     * Delete a review
     */
    @Transactional
    public void deleteReview(Long id) {
        Review review = getReviewById(id);
        Book book = review.getBook();

        reviewRepository.deleteById(id);

        // Update book's average rating after deletion
        book.updateAverageRating();
        bookRepository.save(book);
    }

    /**
     * Get reviews by reviewer name
     */
    public List<Review> getReviewsByReviewer(String reviewerName) {
        return reviewRepository.findByReviewerNameIgnoreCase(reviewerName);
    }
}
