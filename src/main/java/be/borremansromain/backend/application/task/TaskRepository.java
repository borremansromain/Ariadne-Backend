package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository {

    Task save(Task task);

    Optional<Task> findById(UUID id);

    List<Task> findAllByProjectId(UUID projectId);

    void deleteById(UUID id);
}