package be.borremansromain.backend.interfaces.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @Test
    void protectedApiRejectsAnonymousRequest() throws Exception {
        mockMvc.perform(get("/api/projects"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void protectedApiAcceptsAuthenticatedJwt() throws Exception {
        mockMvc.perform(get("/api/projects").with(jwt()
                        .authorities(new SimpleGrantedAuthority("ROLE_ARIADNE_USER"))))
                .andExpect(status().isOk());
    }

    @Test
    void protectedApiRejectsAuthenticatedJwtWithoutRequiredRole() throws Exception {
        mockMvc.perform(get("/api/projects").with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void creatingProjectRequiresUserRole() throws Exception {
        mockMvc.perform(post("/api/projects").with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void updatingProjectRequiresUserRole() throws Exception {
        mockMvc.perform(put("/api/projects/00000000-0000-0000-0000-000000000000")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void listingProjectMembersRequiresUserRole() throws Exception {
        mockMvc.perform(get("/api/projects/00000000-0000-0000-0000-000000000000/members")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void addingProjectMemberRequiresUserRole() throws Exception {
        mockMvc.perform(post("/api/projects/00000000-0000-0000-0000-000000000000/members")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void updatingProjectMemberRequiresUserRole() throws Exception {
        mockMvc.perform(put("/api/projects/00000000-0000-0000-0000-000000000000/members/00000000-0000-0000-0000-000000000000")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void deletingProjectMemberRequiresUserRole() throws Exception {
        mockMvc.perform(delete("/api/projects/00000000-0000-0000-0000-000000000000/members/00000000-0000-0000-0000-000000000000")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void creatingTaskRequiresUserRole() throws Exception {
        mockMvc.perform(post("/api/projects/00000000-0000-0000-0000-000000000000/tasks")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void updatingTaskRequiresUserRole() throws Exception {
        mockMvc.perform(put("/api/projects/00000000-0000-0000-0000-000000000000/tasks/00000000-0000-0000-0000-000000000000")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void deletingTaskRequiresUserRole() throws Exception {
        mockMvc.perform(delete("/api/projects/00000000-0000-0000-0000-000000000000/tasks/00000000-0000-0000-0000-000000000000")
                        .with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void currentUserEndpointRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void currentUserEndpointAcceptsAuthenticatedJwt() throws Exception {
        mockMvc.perform(get("/api/me").with(jwt()))
                .andExpect(status().isOk());
    }
}
