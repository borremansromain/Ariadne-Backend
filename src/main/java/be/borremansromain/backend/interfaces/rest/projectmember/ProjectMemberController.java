package be.borremansromain.backend.interfaces.rest.projectmember;

import be.borremansromain.backend.application.projectmember.AddProjectMemberCommand;
import be.borremansromain.backend.application.projectmember.AddProjectMemberUseCase;
import be.borremansromain.backend.application.projectmember.FindProjectMembersUseCase;
import be.borremansromain.backend.domain.projectmember.ProjectMember;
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
@RequestMapping("/api/projects/{projectId}/members")
public class ProjectMemberController {

    private final AddProjectMemberUseCase addProjectMemberUseCase;
    private final FindProjectMembersUseCase findProjectMembersUseCase;

    public ProjectMemberController(
            AddProjectMemberUseCase addProjectMemberUseCase,
            FindProjectMembersUseCase findProjectMembersUseCase
    ) {
        this.addProjectMemberUseCase = addProjectMemberUseCase;
        this.findProjectMembersUseCase = findProjectMembersUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectMemberResponse add(
            @PathVariable UUID projectId,
            @Valid @RequestBody AddProjectMemberCommand command
    ) {
        ProjectMember member = addProjectMemberUseCase.execute(
                projectId,
                command
        );

        return ProjectMemberResponse.from(member);
    }

    @GetMapping
    public List<ProjectMemberResponse> findAll(
            @PathVariable UUID projectId
    ) {
        return findProjectMembersUseCase.execute(projectId)
                .stream()
                .map(ProjectMemberResponse::from)
                .toList();
    }
}