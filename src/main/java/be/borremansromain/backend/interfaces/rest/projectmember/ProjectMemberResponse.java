package be.borremansromain.backend.interfaces.rest.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;
import be.borremansromain.backend.domain.projectmember.ProjectMemberRole;

import java.time.Instant;
import java.util.UUID;

public record ProjectMemberResponse(
        UUID id,
        UUID projectId,
        UUID userId,
        ProjectMemberRole role,
        Instant joinedAt
) {

    public static ProjectMemberResponse from(ProjectMember member) {
        return new ProjectMemberResponse(
                member.id(),
                member.projectId(),
                member.userId(),
                member.role(),
                member.joinedAt()
        );
    }
}