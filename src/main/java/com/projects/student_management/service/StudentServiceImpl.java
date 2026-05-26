package com.projects.student_management.service;

import com.projects.student_management.dto.StudentResponseDTO;
import com.projects.student_management.entity.Student;
import com.projects.student_management.mapper.StudentMapper;
import com.projects.student_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Save Student
    @Override
    public StudentResponseDTO saveStudent(StudentResponseDTO dto) {

        Student student = StudentMapper.mapToEntity(dto);

        Student savedStudent = studentRepository.save(student);

        return StudentMapper.mapToDTO(savedStudent);
    }

    // Get Student By Id
    @Override
    public StudentResponseDTO getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return StudentMapper.mapToDTO(student);
    }

    // Get All Students
    @Override
    public List<StudentResponseDTO> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        return students.stream()
                .map(StudentMapper::mapToDTO)
                .collect(Collectors.toList());
    }

    // Update Student
    @Override
    public StudentResponseDTO updateStudent(Long id, StudentResponseDTO dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        student.setAge(dto.getAge());

        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.mapToDTO(updatedStudent);
    }

    // Delete Student
    @Override
    public void deleteStudent(Long id) {

        studentRepository.deleteById(id);
    }
}