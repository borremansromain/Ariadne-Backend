package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class UpdateProjectService implements UpdateProjectUseCase {

    private final ProjectRepository projectRepository;

    public UpdateProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public Optional<Project> execute(
            UUID id,
            UpdateProjectCommand command
    ) {
        return projectRepository.findById(id)
                .map(existingProject -> {
                    Project updatedProject = Project.restore(
                            existingProject.id(),
                            command.name(),
                            command.description(),
                            existingProject.createdAt(),
                            Instant.now()
                    );

                    return projectRepository.save(updatedProject);
                });
    }
}