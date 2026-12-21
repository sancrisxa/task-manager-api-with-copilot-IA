package br.com.taskmanager.api.dto.request;

import br.com.taskmanager.api.domain.enums.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record UpdateTaskRequest(
        @NotBlank @Size(max = 120) String title,
        String description,
        @NotNull TaskPriority priority,
        LocalDate dueDate
) {
}
