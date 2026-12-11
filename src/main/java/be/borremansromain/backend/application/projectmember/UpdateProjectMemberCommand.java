package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMemberRole;
import jakarta.validation.constraints.NotNull;

public record UpdateProjectMemberCommand(

        @NotNull(message = "Le rôle est obligatoire")
        ProjectMemberRole role
) {
}