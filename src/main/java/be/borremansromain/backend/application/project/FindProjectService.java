package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class FindProjectService implements FindProjectUseCase {

    private final ProjectRepository projectRepository;

    public FindProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Project> execute(UUID id) {
        return projectRepository.findById(id);
    }
}