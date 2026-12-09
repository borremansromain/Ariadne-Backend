package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectMemberRepository {

    ProjectMember save(ProjectMember member);

    List<ProjectMember> findAllByProjectId(UUID projectId);

    Optional<ProjectMember> findById(UUID id);

    boolean existsByProjectIdAndUserId(UUID projectId, UUID userId);

    void deleteById(UUID id);
}