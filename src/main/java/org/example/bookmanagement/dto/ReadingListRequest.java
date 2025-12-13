package org.example.bookmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.example.bookmanagement.model.ReadingList.ReadingListStatus;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReadingListRequest {

    @NotBlank(message = "Reading list name cannot be blank")
    @Size(max = 200, message = "Reading list name cannot exceed 200 characters")
    private String name;

    private String description;

    @NotNull(message = "Status is required")
    private ReadingListStatus status;

    private List<Long> bookIds;
}
