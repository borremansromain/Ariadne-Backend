package be.borremansromain.backend.interfaces.rest.user;

import java.util.List;

public record CurrentUserResponse(
        String id,
        String username,
        String email,
        List<String> roles
) {
}