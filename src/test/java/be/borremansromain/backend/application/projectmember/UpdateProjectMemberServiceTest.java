package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;
import be.borremansromain.backend.domain.projectmember.ProjectMemberRole;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UpdateProjectMemberServiceTest {

    @Test
    void shouldUpdateMemberRole() {
        InMemoryProjectMemberRepository repository =
                new InMemoryProjectMemberRepository();
        UUID projectId = UUID.randomUUID();
        ProjectMember member = ProjectMember.create(
                projectId,
                UUID.randomUUID(),
                ProjectMemberRole.MEMBER
        );
        repository.save(member);

        UpdateProjectMemberService service =
                new UpdateProjectMemberService(repository);

        Optional<ProjectMember> result = service.execute(
                projectId,
                member.id(),
                new UpdateProjectMemberCommand(ProjectMemberRole.ADMIN)
        );

        assertTrue(result.isPresent());
        assertEquals(member.id(), result.get().id());
        assertEquals(ProjectMemberRole.ADMIN, result.get().role());
        assertEquals(member.joinedAt(), result.get().joinedAt());
    }

    @Test
    void shouldReturnEmptyWhenMemberBelongsToAnotherProject() {
        InMemoryProjectMemberRepository repository =
                new InMemoryProjectMemberRepository();
        UUID projectId = UUID.randomUUID();
        ProjectMember member = ProjectMember.create(
                projectId,
                UUID.randomUUID(),
                ProjectMemberRole.MEMBER
        );
        repository.save(member);

        UpdateProjectMemberService service =
                new UpdateProjectMemberService(repository);

        Optional<ProjectMember> result = service.execute(
                UUID.randomUUID(),
                member.id(),
                new UpdateProjectMemberCommand(ProjectMemberRole.ADMIN)
        );

        assertTrue(result.isEmpty());
    }

    private static class InMemoryProjectMemberRepository
            implements ProjectMemberRepository {

        private final List<ProjectMember> members = new ArrayList<>();

        @Override
        public ProjectMember save(ProjectMember member) {
            members.removeIf(existing -> existing.id().equals(member.id()));
            members.add(member);
            return member;
        }

        @Override
        public List<ProjectMember> findAllByProjectId(UUID projectId) {
            return members.stream()
                    .filter(member -> member.projectId().equals(projectId))
                    .toList();
        }

        @Override
        public Optional<ProjectMember> findById(UUID id) {
            return members.stream()
                    .filter(member -> member.id().equals(id))
                    .findFirst();
        }

        @Override
        public boolean existsByProjectIdAndUserId(
                UUID projectId,
                UUID userId
        ) {
            return members.stream().anyMatch(member ->
                    member.projectId().equals(projectId)
                            && member.userId().equals(userId));
        }

        @Override
        public void deleteById(UUID id) {
            members.removeIf(member -> member.id().equals(id));
        }
    }
}
