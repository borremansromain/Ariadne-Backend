package be.borremansromain.backend.infrastructure.persistence.projectmember;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataProjectMemberRepository
        extends JpaRepository<ProjectMemberJpaEntity, UUID> {

    List<ProjectMemberJpaEntity> findAllByProjectId(UUID projectId);

    boolean existsByProjectIdAndUserId(UUID projectId, UUID userId);
}