package org.example.bookmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublisherRequest {

    @NotBlank(message = "Publisher name cannot be blank")
    @Size(max = 200, message = "Publisher name cannot exceed 200 characters")
    private String name;

    private String address;

    private String website;

    @Email(message = "Invalid email format")
    private String email;

    private String phoneNumber;

    private String country;
}
