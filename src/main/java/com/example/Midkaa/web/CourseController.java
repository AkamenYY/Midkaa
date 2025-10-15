package com.example.Midka.web;

import com.example.Midkaa.domain.Course;
import com.example.Midkaa.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseRepository courseRepository;

    @GetMapping
    public List<Course> list() { return courseRepository.findAll(); }

    @GetMapping("/{id}")
    public Course get(@PathVariable Long id) { return courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Course not found: " + id)); }
}



