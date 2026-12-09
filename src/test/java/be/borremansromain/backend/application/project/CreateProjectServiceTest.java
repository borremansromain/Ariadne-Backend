package be.borremansromain.backend.application.project;

import be.borremansromain.backend.domain.project.Project;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CreateProjectServiceTest {

    @Test
    void shouldCreateAndSaveProject() {
        InMemoryProjectRepository repository =
                new InMemoryProjectRepository();

        CreateProjectService service =
                new CreateProjectService(repository);

        Project result = service.execute(
                new CreateProjectCommand(
                        "Ariadne",
                        "Application de gestion de projets"
                )
        );

        assertNotNull(result.id());
        assertEquals(result, repository.savedProject);
        assertEquals("Ariadne", repository.savedProject.name());
    }

    private static class InMemoryProjectRepository
            implements ProjectRepository {

        private Project savedProject;

        @Override
        public Project save(Project project) {
            this.savedProject = project;
            return project;
        }

        @Override
        public Optional<Project> findById(UUID id) {
            if (savedProject != null
                    && savedProject.id().equals(id)) {
                return Optional.of(savedProject);
            }

            return Optional.empty();
        }

        @Override
        public List<Project> findAll() {
            if (savedProject == null) {
                return List.of();
            }

            return List.of(savedProject);
        }
        @Override
        public void deleteById(UUID id) {
            if (savedProject != null
                    && savedProject.id().equals(id)) {
                savedProject = null;
            }
        }
    }
}