package be.borremansromain.backend.application.projectmember;

import java.util.UUID;

public interface RemoveProjectMemberUseCase {

    boolean execute(UUID projectId, UUID memberId);
}