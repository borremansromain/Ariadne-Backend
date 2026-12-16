package be.borremansromain.backend.infrastructure.persistence.task;

import be.borremansromain.backend.application.task.TaskRepository;
import be.borremansromain.backend.domain.task.Task;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TaskRepositoryAdapter implements TaskRepository {

    private final SpringDataTaskRepository repository;

    public TaskRepositoryAdapter(
            SpringDataTaskRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    public Task save(Task task) {
        TaskJpaEntity entity = new TaskJpaEntity(
                task.id(),
                task.projectId(),
                task.title(),
                task.description(),
                task.status(),
                task.priority(),
                task.createdAt(),
                task.updatedAt()
        );

        return toDomain(repository.save(entity));
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public List<Task> findAllByProjectId(UUID projectId) {
        return repository.findAllByProjectId(projectId)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    private Task toDomain(TaskJpaEntity entity) {
        return Task.restore(
                entity.getId(),
                entity.getProjectId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getPriority(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}