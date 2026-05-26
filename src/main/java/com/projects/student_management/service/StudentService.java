package com.projects.student_management.service;

import com.projects.student_management.dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {

    // Save Student
    StudentResponseDTO saveStudent(StudentResponseDTO dto);

    // Get Student By Id
    StudentResponseDTO getStudentById(Long id);

    // Get All Students
    List<StudentResponseDTO> getAllStudents();

    // Update Student
    StudentResponseDTO updateStudent(Long id, StudentResponseDTO dto);

    // Delete Student
    void deleteStudent(Long id);
}