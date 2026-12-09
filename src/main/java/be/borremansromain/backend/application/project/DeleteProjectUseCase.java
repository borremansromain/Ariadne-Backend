package be.borremansromain.backend.application.project;

import java.util.UUID;

public interface DeleteProjectUseCase {

    boolean execute(UUID id);
}