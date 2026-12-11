package be.borremansromain.backend.interfaces.rest.projectmember;

import be.borremansromain.backend.application.projectmember.AddProjectMemberCommand;
import be.borremansromain.backend.application.projectmember.AddProjectMemberUseCase;
import be.borremansromain.backend.application.projectmember.FindProjectMembersUseCase;
import be.borremansromain.backend.application.projectmember.RemoveProjectMemberUseCase;
import be.borremansromain.backend.application.projectmember.UpdateProjectMemberCommand;
import be.borremansromain.backend.application.projectmember.UpdateProjectMemberUseCase;
import be.borremansromain.backend.domain.projectmember.ProjectMember;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    private final RemoveProjectMemberUseCase removeProjectMemberUseCase;
    private final UpdateProjectMemberUseCase updateProjectMemberUseCase;

    public ProjectMemberController(
            AddProjectMemberUseCase addProjectMemberUseCase,
            FindProjectMembersUseCase findProjectMembersUseCase,
            RemoveProjectMemberUseCase removeProjectMemberUseCase,
            UpdateProjectMemberUseCase updateProjectMemberUseCase
    ) {
        this.addProjectMemberUseCase = addProjectMemberUseCase;
        this.findProjectMembersUseCase = findProjectMembersUseCase;
        this.removeProjectMemberUseCase = removeProjectMemberUseCase;
        this.updateProjectMemberUseCase = updateProjectMemberUseCase;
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

    @PutMapping("/{memberId}")
    public ResponseEntity<ProjectMemberResponse> update(
            @PathVariable UUID projectId,
            @PathVariable UUID memberId,
            @Valid @RequestBody UpdateProjectMemberCommand command
    ) {
        return updateProjectMemberUseCase.execute(
                        projectId,
                        memberId,
                        command
                )
                .map(member -> ResponseEntity.ok(
                        ProjectMemberResponse.from(member)
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> remove(
            @PathVariable UUID projectId,
            @PathVariable UUID memberId
    ) {
        boolean removed = removeProjectMemberUseCase.execute(
                projectId,
                memberId
        );

        if (!removed) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}