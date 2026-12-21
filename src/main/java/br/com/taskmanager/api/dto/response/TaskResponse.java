package br.com.taskmanager.api.dto.response;

import br.com.taskmanager.api.domain.enums.TaskPriority;
import br.com.taskmanager.api.domain.enums.TaskStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
