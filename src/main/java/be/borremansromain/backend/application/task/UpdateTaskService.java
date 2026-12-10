package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class UpdateTaskService implements UpdateTaskUseCase {

    private final TaskRepository taskRepository;

    public UpdateTaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional
    public Optional<Task> execute(
            UUID projectId,
            UUID taskId,
            UpdateTaskCommand command
    ) {
        return taskRepository.findById(taskId)
                .filter(task -> task.projectId().equals(projectId))
                .map(existingTask -> {
                    Task updatedTask = Task.restore(
                            existingTask.id(),
                            existingTask.projectId(),
                            command.title(),
                            command.description(),
                            command.status(),
                            command.priority(),
                            existingTask.createdAt(),
                            Instant.now()
                    );

                    return taskRepository.save(updatedTask);
                });
    }
}