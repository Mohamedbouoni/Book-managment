package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    /**
     * Find all reviews for a specific book
     * @param bookId the ID of the book
     * @return list of reviews for this book
     */
    List<Review> findByBook_Id(Long bookId);

    /**
     * Count reviews for a specific book
     * @param bookId the ID of the book
     * @return number of reviews
     */
    int countByBook_Id(Long bookId);

    /**
     * Calculate average rating for a book
     * @param bookId the ID of the book
     * @return average rating
     */
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.book.id = ?1")
    Double calculateAverageRatingByBookId(Long bookId);

    /**
     * Find reviews by reviewer name
     * @param reviewerName the name of the reviewer
     * @return list of reviews by this reviewer
     */
    List<Review> findByReviewerNameIgnoreCase(String reviewerName);

    /**
     * Find reviews by rating
     * @param rating the rating (1-5)
     * @return list of reviews with this rating
     */
    List<Review> findByRating(Integer rating);
}
