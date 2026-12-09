package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;

import java.util.Optional;
import java.util.UUID;

public interface FindProjectUseCase {

    Optional<Project> execute(UUID id);
}
