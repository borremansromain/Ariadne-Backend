package be.borremansromain.backend.application.project;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteProjectService implements DeleteProjectUseCase {

    private final ProjectRepository projectRepository;

    public DeleteProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public boolean execute(UUID id) {
        boolean exists = projectRepository.findById(id).isPresent();

        if (!exists) {
            return false;
        }

        projectRepository.deleteById(id);
        return true;
    }
}