package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;

import java.util.List;
import java.util.UUID;

public interface FindProjectMembersUseCase {

    List<ProjectMember> execute(UUID projectId);
}