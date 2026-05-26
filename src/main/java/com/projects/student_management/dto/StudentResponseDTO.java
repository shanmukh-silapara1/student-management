package com.projects.student_management.dto;

import lombok.*;

@Getter
@Setter
@Builder
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String course;
    private Integer age;
}