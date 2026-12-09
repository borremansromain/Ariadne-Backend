package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FindAllProjectsService implements FindAllProjectsUseCase {

    private final ProjectRepository projectRepository;

    public FindAllProjectsService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Project> execute() {
        return projectRepository.findAll();
    }
}