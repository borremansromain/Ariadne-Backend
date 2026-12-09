package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.application.project.ProjectRepository;
import be.borremansromain.backend.domain.projectmember.ProjectMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class FindProjectMembersService
        implements FindProjectMembersUseCase {

    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;

    public FindProjectMembersService(
            ProjectRepository projectRepository,
            ProjectMemberRepository projectMemberRepository
    ) {
        this.projectRepository = projectRepository;
        this.projectMemberRepository = projectMemberRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectMember> execute(UUID projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Le projet n'existe pas"
                ));

        return projectMemberRepository.findAllByProjectId(projectId);
    }
}