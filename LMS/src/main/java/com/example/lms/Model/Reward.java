package com.example.lms.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Reward {
    @NotNull
    private String id;

    @NotNull
    private String mentorId;

    @NotNull
    @Positive
    private int totalHours;

    @NotNull
    @Positive
    private double rewardAmount;

}
