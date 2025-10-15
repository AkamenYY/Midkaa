package com.example.Midkaa.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.Set;

@Data
public class StudentDto {
    private Long id;

    @NotBlank
    @Size(max = 64)
    private String username;


    @NotBlank
    @Email
    @Size(max = 128)


    private String email;
    private Set<Long> courseIds;
}










