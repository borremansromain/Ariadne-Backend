package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.application.project.ProjectRepository;
import be.borremansromain.backend.domain.projectmember.ProjectMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AddProjectMemberService
        implements AddProjectMemberUseCase {

    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;

    public AddProjectMemberService(
            ProjectRepository projectRepository,
            ProjectMemberRepository projectMemberRepository
    ) {
        this.projectRepository = projectRepository;
        this.projectMemberRepository = projectMemberRepository;
    }

    @Override
    @Transactional
    public ProjectMember execute(
            UUID projectId,
            AddProjectMemberCommand command
    ) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Le projet n'existe pas"
                ));

        boolean alreadyMember =
                projectMemberRepository.existsByProjectIdAndUserId(
                        projectId,
                        command.userId()
                );

        if (alreadyMember) {
            throw new IllegalStateException(
                    "L'utilisateur est déjà membre de ce projet"
            );
        }

        ProjectMember member = ProjectMember.create(
                projectId,
                command.userId(),
                command.role()
        );

        return projectMemberRepository.save(member);
    }
}