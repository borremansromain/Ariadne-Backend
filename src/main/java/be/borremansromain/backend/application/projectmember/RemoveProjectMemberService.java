package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class RemoveProjectMemberService
        implements RemoveProjectMemberUseCase {

    private final ProjectMemberRepository projectMemberRepository;

    public RemoveProjectMemberService(
            ProjectMemberRepository projectMemberRepository
    ) {
        this.projectMemberRepository = projectMemberRepository;
    }

    @Override
    @Transactional
    public boolean execute(UUID projectId, UUID memberId) {
        return projectMemberRepository.findById(memberId)
                .filter(member -> belongsToProject(member, projectId))
                .map(member -> {
                    projectMemberRepository.deleteById(member.id());
                    return true;
                })
                .orElse(false);
    }

    private boolean belongsToProject(
            ProjectMember member,
            UUID projectId
    ) {
        return member.projectId().equals(projectId);
    }
}