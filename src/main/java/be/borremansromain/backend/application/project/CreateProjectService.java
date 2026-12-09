package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateProjectService implements CreateProjectUseCase {

    private final ProjectRepository projectRepository;

    public CreateProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public Project execute(CreateProjectCommand command) {
        Project project = Project.create(command.name(), command.description());
        return projectRepository.save(project);
    }
}
