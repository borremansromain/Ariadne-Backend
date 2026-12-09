package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;

import java.util.UUID;

public interface AddProjectMemberUseCase {

    ProjectMember execute(
            UUID projectId,
            AddProjectMemberCommand command
    );
}