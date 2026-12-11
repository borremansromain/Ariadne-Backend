package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UpdateProjectMemberService
        implements UpdateProjectMemberUseCase {

    private final ProjectMemberRepository projectMemberRepository;

    public UpdateProjectMemberService(
            ProjectMemberRepository projectMemberRepository
    ) {
        this.projectMemberRepository = projectMemberRepository;
    }

    @Override
    @Transactional
    public Optional<ProjectMember> execute(
            UUID projectId,
            UUID memberId,
            UpdateProjectMemberCommand command
    ) {
        return projectMemberRepository.findById(memberId)
                .filter(member -> member.projectId().equals(projectId))
                .map(existingMember -> {
                    ProjectMember updatedMember = ProjectMember.restore(
                            existingMember.id(),
                            existingMember.projectId(),
                            existingMember.userId(),
                            command.role(),
                            existingMember.joinedAt()
                    );

                    return projectMemberRepository.save(updatedMember);
                });
    }
}