package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;

import java.util.List;
import java.util.UUID;

public interface FindProjectTasksUseCase {

    List<Task> execute(UUID projectId);
}