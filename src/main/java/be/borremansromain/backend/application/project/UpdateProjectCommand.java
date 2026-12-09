package be.borremansromain.backend.application.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateProjectCommand(

        @NotBlank(message = "Le nom est obligatoire")
        @Size(
                max = 100,
                message = "Le nom ne peut pas dépasser 100 caractères"
        )
        String name,

        @Size(
                max = 1000,
                message = "La description ne peut pas dépasser 1000 caractères"
        )
        String description
) {
}