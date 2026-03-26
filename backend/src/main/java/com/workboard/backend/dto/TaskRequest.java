package com.workboard.backend.dto;

import com.workboard.backend.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequest {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;
    @NotNull
    private TaskStatus status;
}
