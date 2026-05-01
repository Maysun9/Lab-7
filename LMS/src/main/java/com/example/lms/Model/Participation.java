package com.example.lms.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Participation {
    @NotNull(message = "Error: id can not be empty")
    @Size(min = 3, message = "Error: length of id at least 3")
    private String id;

    @NotEmpty(message = "Error: Student ID can not be empty")
    @Size(min = 3, message = "Error: length of  student id at least 3")
    private String studentId;

    @NotEmpty(message = "Error: opportunity ID can not be empty")
    @Size(max = 6, message = "Error: length of  opportunity id at greater 6")
    private String opportunityId;

    @NotNull(message = "Error: hours can not be empty")
    @PositiveOrZero(message = "completed hours must be zero or positive")
    private int completedHours;
    //@AssertTrue
    @NotNull(message = "Error: completion status is required")
    private boolean isCompleted;

}
