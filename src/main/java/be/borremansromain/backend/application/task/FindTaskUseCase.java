package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;

import java.util.Optional;
import java.util.UUID;

public interface FindTaskUseCase {

    Optional<Task> execute(UUID projectId, UUID taskId);
}