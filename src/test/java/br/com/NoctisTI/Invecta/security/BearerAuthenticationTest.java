package br.com.NoctisTI.Invecta.security;

import br.com.NoctisTI.Invecta.dto.UserDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

class BearerAuthenticationTest {
    private final JWTUtil jwt = new JWTUtil(Base64.getEncoder().encodeToString(new byte[32]));
    private final BearerAuthenticationFilter filter = new BearerAuthenticationFilter(jwt,
        email -> User.withUsername(email).password("not-used-in-bearer-authentication").roles("USER").build());

    @AfterEach
    void clearContext() { SecurityContextHolder.clearContext(); }

    @Test
    void loadsTheCurrentUserAndAuthoritiesForAnIssuedToken() throws Exception {
        var request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer " + jwt.generateToken("reader@example.invalid"));
        filter.doFilter(request, new MockHttpServletResponse(), (req, res) -> {
            var auth = SecurityContextHolder.getContext().getAuthentication();
            assertEquals("reader@example.invalid", auth.getName());
            assertTrue(auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_USER")));
        });
    }

    @Test
    void rejectsAnUnreadableCredentialWithoutContinuing() throws Exception {
        var request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer not-a-token");
        var response = new MockHttpServletResponse();
        filter.doFilter(request, response, (req, res) -> fail("Invalid credentials reached the endpoint"));
        assertEquals(401, response.getStatus());
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void excludesPasswordFromJsonEvenWhenTheDtoContainsOne() throws Exception {
        var user = new UserDTO();
        user.setPassword("not-for-output");
        assertFalse(new ObjectMapper().valueToTree(user).has("password"));
    }

    @Test
    void refusesMissingOrInsufficientKeyMaterial() {
        assertThrows(IllegalArgumentException.class, () -> new JWTUtil(""));
    }
}
