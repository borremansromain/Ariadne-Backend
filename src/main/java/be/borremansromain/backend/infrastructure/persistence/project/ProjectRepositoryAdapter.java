package be.borremansromain.backend.infrastructure.persistence.project;

import be.borremansromain.backend.application.project.ProjectRepository;
import be.borremansromain.backend.domain.project.Project;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProjectRepositoryAdapter implements ProjectRepository {

    private final SpringDataProjectRepository repository;

    public ProjectRepositoryAdapter(
            SpringDataProjectRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    public Project save(Project project) {
        ProjectJpaEntity entity = new ProjectJpaEntity(
                project.id(),
                project.name(),
                project.description(),
                project.createdAt(),
                project.updatedAt()
        );

        ProjectJpaEntity savedEntity = repository.save(entity);

        return toDomain(savedEntity);
    }

    @Override
    public Optional<Project> findById(UUID id) {
        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public List<Project> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    private Project toDomain(ProjectJpaEntity entity) {
        return Project.restore(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}