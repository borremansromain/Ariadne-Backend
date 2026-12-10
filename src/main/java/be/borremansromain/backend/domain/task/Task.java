package be.borremansromain.backend.domain.task;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Task {

    private final UUID id;
    private final UUID projectId;
    private final String title;
    private final String description;
    private final TaskStatus status;
    private final TaskPriority priority;
    private final Instant createdAt;
    private final Instant updatedAt;

    private Task(
            UUID id,
            UUID projectId,
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = Objects.requireNonNull(id);
        this.projectId = Objects.requireNonNull(projectId);
        this.title = requireText(title, "title");
        this.description = description == null ? "" : description.trim();
        this.status = Objects.requireNonNull(status);
        this.priority = Objects.requireNonNull(priority);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = Objects.requireNonNull(updatedAt);
    }

    public static Task create(
            UUID projectId,
            String title,
            String description,
            TaskPriority priority
    ) {
        Instant now = Instant.now();

        return new Task(
                UUID.randomUUID(),
                projectId,
                title,
                description,
                TaskStatus.TODO,
                priority,
                now,
                now
        );
    }

    public static Task restore(
            UUID id,
            UUID projectId,
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority,
            Instant createdAt,
            Instant updatedAt
    ) {
        return new Task(
                id,
                projectId,
                title,
                description,
                status,
                priority,
                createdAt,
                updatedAt
        );
    }

    public UUID id() {
        return id;
    }

    public UUID projectId() {
        return projectId;
    }

    public String title() {
        return title;
    }

    public String description() {
        return description;
    }

    public TaskStatus status() {
        return status;
    }

    public TaskPriority priority() {
        return priority;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    field + " must not be blank"
            );
        }

        return value.trim();
    }
}