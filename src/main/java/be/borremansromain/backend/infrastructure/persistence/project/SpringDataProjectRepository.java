package be.borremansromain.backend.infrastructure.persistence.project;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataProjectRepository
        extends JpaRepository<ProjectJpaEntity, UUID> {
}