package com.example.CrudAPI.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentDto {

    @NotBlank(message = "name should not be blank")
    @Size(min = 3, max = 50, message = "Name should be of length at least 3 characters and max 100 characters")
    private String name;

    @Email
    @NotBlank(message = "email is required")
    private String email;
}
