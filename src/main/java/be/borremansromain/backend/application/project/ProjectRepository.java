package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepository {

    Project save(Project project);

    Optional<Project> findById(UUID id);

    List<Project> findAll();

    void deleteById(UUID id);
}