package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;

public interface CreateProjectUseCase {

    Project execute(CreateProjectCommand command);
}
