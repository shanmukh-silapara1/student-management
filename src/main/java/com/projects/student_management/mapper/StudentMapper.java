package com.projects.student_management.mapper;

import com.projects.student_management.dto.StudentResponseDTO;
import com.projects.student_management.entity.Student;

public class StudentMapper {

    // Entity -> DTO
    public static StudentResponseDTO mapToDTO(Student student) {

        return StudentResponseDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .course(student.getCourse())
                .age(student.getAge())
                .build();
    }

    // DTO -> Entity
    public static Student mapToEntity(StudentResponseDTO dto) {

        return Student.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .course(dto.getCourse())
                .age(dto.getAge())
                .build();
    }
}