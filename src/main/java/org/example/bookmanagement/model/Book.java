package org.example.bookmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be blank")
    @Column(nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id", nullable = false)
    @JsonIgnoreProperties("books")
    private Author author;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "publisher_id")
    @JsonIgnoreProperties("books")
    private Publisher publisher;

    @NotBlank(message= "ISBN cannot be blank")
    @Pattern(
            regexp = "^(97(8|9))?\\d{9}(\\d|X)$",
            message = "Invalid ISBN format"
    )
    @Column(nullable = false, unique = true)
    private String isbn;

    @Min(value = 1, message = "Price must be greater than 0")
    @Column(nullable = false)
    private double price;

    @Min(value = 0, message = "Quantity must be at least 0")
    @Column(nullable = false)
    private int quantity;

    @NotBlank(message = "Category cannot be blank")
    @Column(nullable = false)
    private String category;

    @Column(name = "publication_year")
    private Integer publicationYear;

    @Column(length = 1000)
    private String description;

    @Column(length = 500)
    private String coverImageUrl;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "books_tags",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @JsonIgnoreProperties("books")
    private List<Tag> tags = new ArrayList<>();

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "series_id")
    @JsonIgnoreProperties("books")
    private Series series;

    @Column(name = "series_order")
    private Integer seriesOrder;

    @Column(name = "average_rating")
    private Double averageRating;

    @Column(name = "review_count")
    private Integer reviewCount = 0;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("book")
    private List<Review> reviews = new ArrayList<>();

    public Book() {}

    public Book(Long id, String title, Author author, String isbn, double price, int quantity, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    /**
     * Update average rating from all reviews
     */
    public void updateAverageRating() {
        if (reviews == null || reviews.isEmpty()) {
            this.averageRating = null;
            this.reviewCount = 0;
            return;
        }
        
        double sum = reviews.stream()
                .mapToInt(Review::getRating)
                .sum();
        
        this.reviewCount = reviews.size();
        this.averageRating = BigDecimal.valueOf(sum / reviewCount)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}

