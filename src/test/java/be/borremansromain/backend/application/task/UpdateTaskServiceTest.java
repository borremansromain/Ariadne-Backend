package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;
import be.borremansromain.backend.domain.task.TaskPriority;
import be.borremansromain.backend.domain.task.TaskStatus;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UpdateTaskServiceTest {

    @Test
    void shouldUpdateTask() {
        InMemoryTaskRepository repository = new InMemoryTaskRepository();
        UUID projectId = UUID.randomUUID();

        Task task = Task.create(
                projectId,
                "Ancien titre",
                "Ancienne description",
                TaskPriority.MEDIUM
        );
        repository.save(task);

        UpdateTaskService service = new UpdateTaskService(repository);

        Optional<Task> result = service.execute(
                projectId,
                task.id(),
                new UpdateTaskCommand(
                        "Nouveau titre",
                        "Nouvelle description",
                        TaskStatus.DONE,
                        TaskPriority.HIGH
                )
        );

        assertTrue(result.isPresent());
        assertEquals(task.id(), result.get().id());
        assertEquals(projectId, result.get().projectId());
        assertEquals("Nouveau titre", result.get().title());
        assertEquals("Nouvelle description", result.get().description());
        assertEquals(TaskStatus.DONE, result.get().status());
        assertEquals(TaskPriority.HIGH, result.get().priority());
        assertEquals(task.createdAt(), result.get().createdAt());
    }

    @Test
    void shouldReturnEmptyWhenTaskBelongsToAnotherProject() {
        InMemoryTaskRepository repository = new InMemoryTaskRepository();
        UUID projectId = UUID.randomUUID();
        UUID anotherProjectId = UUID.randomUUID();

        Task task = Task.create(
                projectId,
                "Titre",
                "Description",
                TaskPriority.LOW
        );
        repository.save(task);

        UpdateTaskService service = new UpdateTaskService(repository);

        Optional<Task> result = service.execute(
                anotherProjectId,
                task.id(),
                new UpdateTaskCommand(
                        "Nouveau titre",
                        "Nouvelle description",
                        TaskStatus.DONE,
                        TaskPriority.HIGH
                )
        );

        assertTrue(result.isEmpty());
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
