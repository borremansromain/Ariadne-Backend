package be.borremansromain.backend.infrastructure.persistence.projectmember;

import be.borremansromain.backend.application.projectmember.ProjectMemberRepository;
import be.borremansromain.backend.domain.projectmember.ProjectMember;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProjectMemberRepositoryAdapter
        implements ProjectMemberRepository {

    private final SpringDataProjectMemberRepository repository;

    public ProjectMemberRepositoryAdapter(
            SpringDataProjectMemberRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    public ProjectMember save(ProjectMember member) {
        ProjectMemberJpaEntity entity = new ProjectMemberJpaEntity(
                member.id(),
                member.projectId(),
                member.userId(),
                member.role(),
                member.joinedAt()
        );

        return toDomain(repository.save(entity));
    }

    @Override
    public List<ProjectMember> findAllByProjectId(UUID projectId) {
        return repository.findAllByProjectId(projectId)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<ProjectMember> findById(UUID id) {
        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public boolean existsByProjectIdAndUserId(
            UUID projectId,
            UUID userId
    ) {
        return repository.existsByProjectIdAndUserId(projectId, userId);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    private ProjectMember toDomain(ProjectMemberJpaEntity entity) {
        return ProjectMember.restore(
                entity.getId(),
                entity.getProjectId(),
                entity.getUserId(),
                entity.getRole(),
                entity.getJoinedAt()
        );
    }
}