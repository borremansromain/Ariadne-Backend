package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;
import be.borremansromain.backend.domain.task.TaskPriority;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeleteTaskServiceTest {

    @Test
    void shouldDeleteExistingTask() {
        InMemoryTaskRepository repository = new InMemoryTaskRepository();
        UUID projectId = UUID.randomUUID();

        Task task = Task.create(
                projectId,
                "Tâche à supprimer",
                "Description",
                TaskPriority.MEDIUM
        );
        repository.save(task);

        DeleteTaskService service = new DeleteTaskService(repository);

        boolean deleted = service.execute(projectId, task.id());

        assertTrue(deleted);
        assertTrue(repository.findById(task.id()).isEmpty());
    }

    @Test
    void shouldReturnFalseWhenTaskBelongsToAnotherProject() {
        InMemoryTaskRepository repository = new InMemoryTaskRepository();
        UUID projectId = UUID.randomUUID();
        UUID anotherProjectId = UUID.randomUUID();

        Task task = Task.create(
                projectId,
                "Tâche protégée",
                "Description",
                TaskPriority.HIGH
        );
        repository.save(task);

        DeleteTaskService service = new DeleteTaskService(repository);

        boolean deleted = service.execute(anotherProjectId, task.id());

        assertFalse(deleted);
        assertTrue(repository.findById(task.id()).isPresent());
    }

    private static class InMemoryTaskRepository implements TaskRepository {

        private final List<Task> tasks = new ArrayList<>();

        @Override
        public Task save(Task task) {
            tasks.removeIf(existing -> existing.id().equals(task.id()));
            tasks.add(task);
            return task;
        }

        @Override
        public Optional<Task> findById(UUID id) {
            return tasks.stream()
                    .filter(task -> task.id().equals(id))
                    .findFirst();
        }

        @Override
        public List<Task> findAllByProjectId(UUID projectId) {
            return tasks.stream()
                    .filter(task -> task.projectId().equals(projectId))
                    .toList();
        }

        @Override
        public void deleteById(UUID id) {
            tasks.removeIf(task -> task.id().equals(id));
        }
    }
}
