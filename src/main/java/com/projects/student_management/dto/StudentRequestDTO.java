package com.projects.student_management.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class StudentRequestDTO {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String course;

    @Min(5)
    private Integer age;
}