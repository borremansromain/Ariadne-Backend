package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.Task;

import java.util.UUID;

public interface CreateTaskUseCase {

    Task execute(UUID projectId, CreateTaskCommand command);
}