package com.taskmanager.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskRequestDTO {
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 100)
    private String title;

    @Size(max = 500)
    private String description;

    private String status;
    private String priority;
    private LocalDateTime dueDate;
}