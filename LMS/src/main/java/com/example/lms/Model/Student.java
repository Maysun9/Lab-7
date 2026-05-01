package com.example.lms.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    @NotNull(message = "Error: id can not be empty")
    private String id;

    @NotEmpty(message = "Error: name can not be empty ")
    private String name;

    @NotEmpty(message = "Error: email can not be empty")
    @Email
    private String email;

    @NotNull(message = "Error: age can not be empty")
    //@Size(min=10, max=27, message = "Error: age must be in range 10 to 27")
    @Min(value = 10, message = "Error: age must be at least 10")
    @Max(value = 27, message = "Error: age must be at most 27")
    private int age;

    @NotEmpty(message ="Error: major can not be empty")
    private String major;

    //@NotEmpty(message = "Error: hours can not be empty")
    @NotNull(message = "Error: hours can not be empty")
    private int hours;
}
