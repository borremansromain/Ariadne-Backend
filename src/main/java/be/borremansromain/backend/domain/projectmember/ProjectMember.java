package be.borremansromain.backend.domain.projectmember;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class ProjectMember {

    private final UUID id;
    private final UUID projectId;
    private final UUID userId;
    private final ProjectMemberRole role;
    private final Instant joinedAt;

    private ProjectMember(
            UUID id,
            UUID projectId,
            UUID userId,
            ProjectMemberRole role,
            Instant joinedAt
    ) {
        this.id = Objects.requireNonNull(id);
        this.projectId = Objects.requireNonNull(projectId);
        this.userId = Objects.requireNonNull(userId);
        this.role = Objects.requireNonNull(role);
        this.joinedAt = Objects.requireNonNull(joinedAt);
    }

    public static ProjectMember create(
            UUID projectId,
            UUID userId,
            ProjectMemberRole role
    ) {
        return new ProjectMember(
                UUID.randomUUID(),
                projectId,
                userId,
                role,
                Instant.now()
        );
    }

    public static ProjectMember restore(
            UUID id,
            UUID projectId,
            UUID userId,
            ProjectMemberRole role,
            Instant joinedAt
    ) {
        return new ProjectMember(
                id,
                projectId,
                userId,
                role,
                joinedAt
        );
    }

    public UUID id() {
        return id;
    }

    public UUID projectId() {
        return projectId;
    }

    public UUID userId() {
        return userId;
    }

    public ProjectMemberRole role() {
        return role;
    }

    public Instant joinedAt() {
        return joinedAt;
    }
}