package be.borremansromain.backend.application.projectmember;

import be.borremansromain.backend.domain.projectmember.ProjectMember;
import be.borremansromain.backend.domain.projectmember.ProjectMemberRole;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RemoveProjectMemberServiceTest {

    @Test
    void shouldRemoveMemberFromProject() {
        InMemoryProjectMemberRepository repository =
                new InMemoryProjectMemberRepository();
        UUID projectId = UUID.randomUUID();
        ProjectMember member = ProjectMember.create(
                projectId,
                UUID.randomUUID(),
                ProjectMemberRole.MEMBER
        );
        repository.save(member);

        RemoveProjectMemberService service =
                new RemoveProjectMemberService(repository);

        assertTrue(service.execute(projectId, member.id()));
        assertTrue(repository.findById(member.id()).isEmpty());
    }

    @Test
    void shouldNotRemoveMemberFromAnotherProject() {
        InMemoryProjectMemberRepository repository =
                new InMemoryProjectMemberRepository();
        UUID projectId = UUID.randomUUID();
        ProjectMember member = ProjectMember.create(
                projectId,
                UUID.randomUUID(),
                ProjectMemberRole.MEMBER
        );
        repository.save(member);

        RemoveProjectMemberService service =
                new RemoveProjectMemberService(repository);

        assertFalse(service.execute(UUID.randomUUID(), member.id()));
        assertTrue(repository.findById(member.id()).isPresent());
    }

    private static class InMemoryProjectMemberRepository
            implements ProjectMemberRepository {

        private final List<ProjectMember> members = new ArrayList<>();

        @Override
        public ProjectMember save(ProjectMember member) {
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
