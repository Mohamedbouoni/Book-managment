package org.example.bookmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "series")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Series {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Series name cannot be blank")
    @Size(max = 200, message = "Series name cannot exceed 200 characters")
    @Column(nullable = false, unique = true, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "total_books")
    private Integer totalBooks;

    @OneToMany(mappedBy = "series", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();

    /**
     * Calculate completion percentage based on books read
     * This is a placeholder - would need user reading status to be fully functional
     */
    public int getCompletionPercentage() {
        if (totalBooks == null || totalBooks == 0) {
            return 0;
        }
        return (books.size() * 100) / totalBooks;
    }
}
