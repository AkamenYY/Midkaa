package com.example.Midkaa.web;

import com.example.Midkaa.dto.StudentDto;
import com.example.Midkaa.service.StudentService;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<StudentDto> list() { return studentService.findAll(); }

    @GetMapping("/{id}")
    public StudentDto get(@PathVariable Long id) { return studentService.findById(id); }

    @PostMapping
    public StudentDto create(@Valid @RequestBody StudentDto dto) { return studentService.create(dto); }

    @PutMapping("/{id}")
    public StudentDto update(@PathVariable Long id, @Valid @RequestBody StudentDto dto) { return studentService.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { studentService.delete(id); }
}



