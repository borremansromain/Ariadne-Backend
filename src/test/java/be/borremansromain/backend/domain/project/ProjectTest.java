package be.borremansromain.backend.domain.project;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProjectTest {

    @Test
    void shouldCreateProjectWithGeneratedIdentityAndDates() {
        Project project = Project.create("Ariadne", "Application de gestion de projets");

        assertNotNull(project.id());
        assertEquals("Ariadne", project.name());
        assertEquals("Application de gestion de projets", project.description());
        assertNotNull(project.createdAt());
        assertNotNull(project.updatedAt());
        assertEquals(project.createdAt(), project.updatedAt());
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Project.create("   ", "Description")
        );
    }

    @Test
    void shouldRestoreExistingProjectWithoutChangingItsIdentity() {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.parse("2026-01-01T10:00:00Z");
        Instant updatedAt = Instant.parse("2026-01-02T10:00:00Z");

        Project project = Project.restore(
                id,
                "Ariadne",
                "Description",
                createdAt,
                updatedAt
        );

        assertEquals(id, project.id());
        assertEquals(createdAt, project.createdAt());
        assertEquals(updatedAt, project.updatedAt());
    }
}
