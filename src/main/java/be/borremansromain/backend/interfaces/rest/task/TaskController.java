package be.borremansromain.backend.interfaces.rest.task;

import be.borremansromain.backend.application.task.CreateTaskCommand;
import be.borremansromain.backend.application.task.CreateTaskUseCase;
import be.borremansromain.backend.application.task.FindProjectTasksUseCase;
import be.borremansromain.backend.domain.task.Task;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final FindProjectTasksUseCase findProjectTasksUseCase;

    public TaskController(
            CreateTaskUseCase createTaskUseCase,
            FindProjectTasksUseCase findProjectTasksUseCase
    ) {
        this.createTaskUseCase = createTaskUseCase;
        this.findProjectTasksUseCase = findProjectTasksUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(
            @PathVariable UUID projectId,
            @Valid @RequestBody CreateTaskCommand command
    ) {
        Task task = createTaskUseCase.execute(
                projectId,
                command
        );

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
}