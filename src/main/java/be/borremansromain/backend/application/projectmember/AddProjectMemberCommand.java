package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMemberRole;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AddProjectMemberCommand(

        @NotNull(message = "L'identifiant de l'utilisateur est obligatoire")
        UUID userId,

        @NotNull(message = "Le rôle est obligatoire")
        ProjectMemberRole role
) {
}