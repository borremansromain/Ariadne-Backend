package be.borremansromain.backend.application.task;

import be.borremansromain.backend.application.project.ProjectRepository;
import be.borremansromain.backend.domain.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateTaskService implements CreateTaskUseCase {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public CreateTaskService(
            ProjectRepository projectRepository,
            TaskRepository taskRepository
    ) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional
    public Task execute(
            UUID projectId,
            CreateTaskCommand command
    ) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Le projet n'existe pas"
                ));

        Task task = Task.create(
                projectId,
                command.title(),
                command.description(),
                command.priority()
        );

        return taskRepository.save(task);
    }
}