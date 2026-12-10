package be.borremansromain.backend.application.task;

import be.borremansromain.backend.domain.task.TaskPriority;
import be.borremansromain.backend.domain.task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateTaskCommand(

        @NotBlank(message = "Le titre est obligatoire")
        @Size(
                max = 150,
                message = "Le titre ne peut pas dépasser 150 caractères"
        )
        String title,

        @Size(
                max = 2000,
                message = "La description ne peut pas dépasser 2000 caractères"
        )
        String description,

        @NotNull(message = "Le statut est obligatoire")
        TaskStatus status,

        @NotNull(message = "La priorité est obligatoire")
        TaskPriority priority
) {
}