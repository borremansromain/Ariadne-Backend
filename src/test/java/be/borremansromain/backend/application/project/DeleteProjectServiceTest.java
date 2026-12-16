package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeleteProjectServiceTest {

    @Test
    void shouldDeleteExistingProject() {
        InMemoryProjectRepository repository = new InMemoryProjectRepository();
        Project project = Project.create("Ariadne", "Projet de test");
        repository.save(project);

        DeleteProjectService service = new DeleteProjectService(repository);

        boolean deleted = service.execute(project.id());

        assertTrue(deleted);
        assertTrue(repository.findById(project.id()).isEmpty());
    }

    @Test
    void shouldReturnFalseWhenProjectDoesNotExist() {
        InMemoryProjectRepository repository = new InMemoryProjectRepository();
        DeleteProjectService service = new DeleteProjectService(repository);

        boolean deleted = service.execute(UUID.randomUUID());

        assertFalse(deleted);
    }

    private static class InMemoryProjectRepository implements ProjectRepository {

        private final List<Project> projects = new ArrayList<>();

        @Override
        public Project save(Project project) {
            projects.removeIf(existing -> existing.id().equals(project.id()));
            projects.add(project);
            return project;
        }

        @Override
        public Optional<Project> findById(UUID id) {
            return projects.stream()
                    .filter(project -> project.id().equals(id))
                    .findFirst();
        }

        @Override
        public List<Project> findAll() {
            return List.copyOf(projects);
        }

        @Override
        public void deleteById(UUID id) {
            projects.removeIf(project -> project.id().equals(id));
        }
    }
}
