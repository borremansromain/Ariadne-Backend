package be.borremansromain.backend.application.task;

import be.borremansromain.backend.application.project.ProjectRepository;
import be.borremansromain.backend.domain.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class FindProjectTasksService
        implements FindProjectTasksUseCase {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public FindProjectTasksService(
            ProjectRepository projectRepository,
            TaskRepository taskRepository
    ) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> execute(UUID projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Le projet n'existe pas"
                ));

        return taskRepository.findAllByProjectId(projectId);
    }
}