package com.abhishek.pandey.learningRESTAPIs.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class addStudentRequestDto {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50 ,message = "Name should of at-least of 3 to 30 characters")
    private String name;
    @Email
    @NotBlank(message = "Valid Email is Required")
    private String email;
}
