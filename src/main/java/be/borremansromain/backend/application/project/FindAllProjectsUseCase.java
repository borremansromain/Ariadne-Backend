package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;

import java.util.List;

public interface FindAllProjectsUseCase {

    List<Project> execute();
}
