package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class FindTaskService implements FindTaskUseCase {

    private final TaskRepository taskRepository;

    public FindTaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Task> execute(
            UUID projectId,
            UUID taskId
    ) {
        return taskRepository.findById(taskId)
                .filter(task -> task.projectId().equals(projectId));
    }
}