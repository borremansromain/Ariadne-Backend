package be.borremansromain.backend.interfaces.rest.task;

import be.borremansromain.backend.domain.task.Task;
import be.borremansromain.backend.domain.task.TaskPriority;
import be.borremansromain.backend.domain.task.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        UUID projectId,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        Instant createdAt,
        Instant updatedAt
) {

    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.id(),
                task.projectId(),
                task.title(),
                task.description(),
                task.status(),
                task.priority(),
                task.createdAt(),
                task.updatedAt()
        );
    }
}