package be.borremansromain.backend.infrastructure.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class KeycloakJwtAuthenticationConverter
        implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        Map<String, Object> realmAccess = jwt.getClaimAsMap("realm_access");

        if (realmAccess != null) {
            Object roles = realmAccess.get("roles");

            if (roles instanceof Collection<?> roleCollection) {
                for (Object role : roleCollection) {
                    String roleName = role.toString()
                            .toUpperCase(Locale.ROOT)
                            .replace("-", "_");

                    authorities.add(
                            new SimpleGrantedAuthority("ROLE_" + roleName)
                    );
                }
            }
        }

        return new JwtAuthenticationToken(jwt, authorities);
    }
}