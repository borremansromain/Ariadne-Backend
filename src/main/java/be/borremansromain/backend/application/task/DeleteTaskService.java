package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteTaskService implements DeleteTaskUseCase {

    private final TaskRepository taskRepository;

    public DeleteTaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional
    public boolean execute(UUID projectId, UUID taskId) {
        return taskRepository.findById(taskId)
                .filter(task -> belongsToProject(task, projectId))
                .map(task -> {
                    taskRepository.deleteById(task.id());
                    return true;
                })
                .orElse(false);
    }

    private boolean belongsToProject(
            Task task,
            UUID projectId
    ) {
        return task.projectId().equals(projectId);
    }
}