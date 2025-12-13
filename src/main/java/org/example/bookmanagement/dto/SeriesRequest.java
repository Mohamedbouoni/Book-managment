package org.example.bookmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeriesRequest {

    @NotBlank(message = "Series name cannot be blank")
    @Size(max = 200, message = "Series name cannot exceed 200 characters")
    private String name;

    private String description;

    private Integer totalBooks;
}
