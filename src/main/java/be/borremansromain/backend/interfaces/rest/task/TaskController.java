package be.borremansromain.backend.interfaces.rest.task;

import be.borremansromain.backend.application.task.CreateTaskCommand;
import be.borremansromain.backend.application.task.CreateTaskUseCase;
import be.borremansromain.backend.application.task.FindProjectTasksUseCase;
import be.borremansromain.backend.application.task.FindTaskUseCase;
import be.borremansromain.backend.application.task.UpdateTaskCommand;
import be.borremansromain.backend.application.task.UpdateTaskUseCase;
import be.borremansromain.backend.domain.task.Task;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import be.borremansromain.backend.application.task.DeleteTaskUseCase;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final FindProjectTasksUseCase findProjectTasksUseCase;
    private final FindTaskUseCase findTaskUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskController(
            CreateTaskUseCase createTaskUseCase,
            FindProjectTasksUseCase findProjectTasksUseCase,
            FindTaskUseCase findTaskUseCase,
            UpdateTaskUseCase updateTaskUseCase,
            DeleteTaskUseCase deleteTaskUseCase
    ) {
        this.createTaskUseCase = createTaskUseCase;
        this.findProjectTasksUseCase = findProjectTasksUseCase;
        this.findTaskUseCase = findTaskUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(
            @PathVariable UUID projectId,
            @Valid @RequestBody CreateTaskCommand command
    ) {
        Task task = createTaskUseCase.execute(projectId, command);
        return TaskResponse.from(task);
    }

    @GetMapping
    public List<TaskResponse> findAll(
            @PathVariable UUID projectId
    ) {
        return findProjectTasksUseCase.execute(projectId)
                .stream()
                .map(TaskResponse::from)
                .toList();
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> findById(
            @PathVariable UUID projectId,
            @PathVariable UUID taskId
    ) {
        return findTaskUseCase.execute(projectId, taskId)
                .map(task -> ResponseEntity.ok(TaskResponse.from(task)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> update(
            @PathVariable UUID projectId,
            @PathVariable UUID taskId,
            @Valid @RequestBody UpdateTaskCommand command
    ) {
        return updateTaskUseCase.execute(projectId, taskId, command)
                .map(task -> ResponseEntity.ok(TaskResponse.from(task)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID projectId,
            @PathVariable UUID taskId
    ) {
        boolean deleted = deleteTaskUseCase.execute(
                projectId,
                taskId
        );

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}