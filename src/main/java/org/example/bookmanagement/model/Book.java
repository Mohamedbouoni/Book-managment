package org.example.bookmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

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

    @NotBlank(message= "Author must not be blank")
    @Column(nullable = false)
    private String author;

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

    public Book() {}

    public Book(Long id, String title, String author, String isbn, double price, int quantity, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }
}
