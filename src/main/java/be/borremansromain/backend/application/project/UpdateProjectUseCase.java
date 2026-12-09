package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;

import java.util.Optional;
import java.util.UUID;

public interface UpdateProjectUseCase {

    Optional<Project> execute(UUID id, UpdateProjectCommand command);
}