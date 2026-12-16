package be.borremansromain.backend.application.task;

import java.util.UUID;

public interface DeleteTaskUseCase {

    boolean execute(UUID projectId, UUID taskId);
}