package be.borremansromain.backend.interfaces.rest.project;

import be.borremansromain.backend.application.project.CreateProjectCommand;
import be.borremansromain.backend.application.project.CreateProjectUseCase;
import be.borremansromain.backend.application.project.DeleteProjectUseCase;
import be.borremansromain.backend.application.project.FindAllProjectsUseCase;
import be.borremansromain.backend.application.project.FindProjectUseCase;
import be.borremansromain.backend.application.project.UpdateProjectCommand;
import be.borremansromain.backend.application.project.UpdateProjectUseCase;
import be.borremansromain.backend.domain.project.Project;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final CreateProjectUseCase createProjectUseCase;
    private final FindProjectUseCase findProjectUseCase;
    private final FindAllProjectsUseCase findAllProjectsUseCase;
    private final UpdateProjectUseCase updateProjectUseCase;
    private final DeleteProjectUseCase deleteProjectUseCase;

    public ProjectController(
            CreateProjectUseCase createProjectUseCase,
            FindProjectUseCase findProjectUseCase,
            FindAllProjectsUseCase findAllProjectsUseCase,
            UpdateProjectUseCase updateProjectUseCase,
            DeleteProjectUseCase deleteProjectUseCase
    ) {
        this.createProjectUseCase = createProjectUseCase;
        this.findProjectUseCase = findProjectUseCase;
        this.findAllProjectsUseCase = findAllProjectsUseCase;
        this.updateProjectUseCase = updateProjectUseCase;
        this.deleteProjectUseCase = deleteProjectUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectResponse create(
            @Valid @RequestBody CreateProjectCommand command
    ) {
        Project project = createProjectUseCase.execute(command);
        return ProjectResponse.from(project);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> findById(
            @PathVariable UUID id
    ) {
        return findProjectUseCase.execute(id)
                .map(project -> ResponseEntity.ok(ProjectResponse.from(project)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<ProjectResponse> findAll() {
        return findAllProjectsUseCase.execute()
                .stream()
                .map(ProjectResponse::from)
                .toList();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateProjectCommand command
    ) {
        return updateProjectUseCase.execute(id, command)
                .map(project -> ResponseEntity.ok(ProjectResponse.from(project)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        boolean deleted = deleteProjectUseCase.execute(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}