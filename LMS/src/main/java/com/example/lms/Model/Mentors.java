package com.example.lms.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Mentors {
    @NotNull(message = "Error the id can not be empty")
    @Size(min=5 , max= 30, message = "Error the id must be at least 3 charchters and maxum 30")
    private String id;
    @NotEmpty(message = "Error please enter your  real name")
    @Size(min = 3, message = "Error length of name must be at least 3 charhters ")
    private String name;
    @NotEmpty(message = "email can cot be null")
    @Email(message = "please ensure  write your email")
    private String email;
    @NotEmpty
    @Pattern(regexp = "Educational|Social", message = "major should be Educational or Social")
    private String major;
    private String certificateDegree;
    private double money;
    private double hours;
}
