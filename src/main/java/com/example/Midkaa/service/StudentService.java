package com.example.Midkaa.service;

import com.example.Midkaa.domain.Course;
import com.example.Midkaa.domain.Student;
import com.example.Midkaa.dto.StudentDto;
import com.example.Midkaa.mapper.StudentMapper;
import com.example.Midkaa.repository.CourseRepository;
import com.example.Midkaa.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    public List<StudentDto> findAll() {
        return studentRepository.findAll().stream().map(studentMapper::toDto).toList();
    }

    public StudentDto findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found: " + id));
        return studentMapper.toDto(student);
    }

    public StudentDto create(StudentDto dto) {
        return studentMapper.toDto(studentRepository.save(applyDto(new Student(), dto)));
    }

    public StudentDto update(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found: " + id));
        return studentMapper.toDto(applyDto(student, dto));
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found: " + id);
        }
        studentRepository.deleteById(id);
    }

    private Set<Course> loadCourses(Set<Long> courseIds) {
        return courseIds.stream()
                .map(id -> courseRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found: " + id)))
                .collect(java.util.stream.Collectors.toSet());
    }

    private Student applyDto(Student student, StudentDto dto) {
        student.setUsername(dto.getUsername());
        student.setEmail(dto.getEmail());
        if (dto.getCourseIds() != null) {
            student.setCourses(dto.getCourseIds().isEmpty() ? new java.util.HashSet<>() : loadCourses(dto.getCourseIds()));
        }
        return student;
    }
}



