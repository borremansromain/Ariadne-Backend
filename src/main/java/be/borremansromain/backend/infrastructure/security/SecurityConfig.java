package be.borremansromain.backend.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            Converter<Jwt, ? extends AbstractAuthenticationToken>
                    jwtAuthenticationConverter
    ) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(authorize -> authorize

                        .requestMatchers("/actuator/health")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/projects/**"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/projects"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/projects/**"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/projects/**"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/projects/*/members"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/projects/*/members"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/projects/*/members/*"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/projects/*/members/*"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/projects/*/tasks"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/projects/*/tasks/*"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/projects/*/tasks/*"
                        )
                        .hasRole("ARIADNE_USER")

                        .requestMatchers("/api/**")
                        .authenticated()

                        .anyRequest()
                        .permitAll()
                )

                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(
                                        jwtAuthenticationConverter
                                )
                        )
                );

        return http.build();
    }

    @Bean
    public Converter<Jwt, ? extends AbstractAuthenticationToken>
    jwtAuthenticationConverter() {
        return new KeycloakJwtAuthenticationConverter();
    }
}
