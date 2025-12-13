package org.example.bookmanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    private Long publisherId;

    @NotBlank(message = "ISBN cannot be blank")
    @Pattern(
            regexp = "^(97(8|9))?\\d{9}(\\d|X)$",
            message = "Invalid ISBN format"
    )
    private String isbn;

    @Min(value = 1, message = "Price must be greater than 0")
    private double price;

    @Min(value = 0, message = "Quantity must be at least 0")
    private int quantity;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    private Integer publicationYear;

    private String description;

    private String coverImageUrl;

    private List<Long> tagIds;

    private Long seriesId;

    private Integer seriesOrder;
}
