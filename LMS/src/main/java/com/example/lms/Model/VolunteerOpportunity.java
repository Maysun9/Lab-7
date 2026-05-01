package com.example.lms.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class VolunteerOpportunity {
    @NotNull(message = "Error: id can not be empty")
    private String id;

    @NotEmpty(message = "Error: Title can not be empty")
    private String title;

    @NotEmpty(message = "Error: Filed can not be empty")
    private String filed;

    @NotNull(message = "Error: Hours can not be empty")
    private  int reqiredHours;

    @NotNull(message = "Error: mentor id can not be null")
    private String mentorId;

    @NotNull
    private boolean isOpen;
}
