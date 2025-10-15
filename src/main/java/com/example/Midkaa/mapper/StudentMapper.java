package com.example.Midkaa.mapper;

import com.example.Midkaa.domain.Course;
import com.example.Midkaa.domain.Student;
import com.example.Midkaa.dto.StudentDto;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {

    @Mapping(target = "courseIds", expression = "java(mapCourseIds(student.getCourses()))")
    StudentDto toDto(Student student);

    @InheritInverseConfiguration
    @Mapping(target = "courses", expression = "java(mapCourses(studentDto.getCourseIds()))")
    Student toEntity(StudentDto studentDto);

    default Set<Long> mapCourseIds(Set<Course> courses) {
        return courses == null ? null : courses.stream().map(Course::getId).collect(Collectors.toSet());
    }

    default Set<Course> mapCourses(Set<Long> ids) { return null; }
}





