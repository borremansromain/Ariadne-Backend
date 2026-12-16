package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;

import java.util.Optional;
import java.util.UUID;

public interface UpdateProjectMemberUseCase {

    Optional<ProjectMember> execute(
            UUID projectId,
            UUID memberId,
            UpdateProjectMemberCommand command
    );
}