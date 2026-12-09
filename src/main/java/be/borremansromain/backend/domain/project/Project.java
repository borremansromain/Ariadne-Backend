package be.borremansromain.backend.domain.project;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Project {

    private final UUID id;
    private final String name;
    private final String description;
    private final Instant createdAt;
    private final Instant updatedAt;

    private Project(UUID id, String name, String description, Instant createdAt, Instant updatedAt) {
        this.id = Objects.requireNonNull(id);
        this.name = requireText(name, "name");
        this.description = description == null ? "" : description;
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = Objects.requireNonNull(updatedAt);
    }

    public static Project create(String name, String description) {
        Instant now = Instant.now();
        return new Project(UUID.randomUUID(), name, description, now, now);
    }

    public static Project restore(UUID id, String name, String description,
                                  Instant createdAt, Instant updatedAt) {
        return new Project(id, name, description, createdAt, updatedAt);
    }

    public UUID id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }
}
