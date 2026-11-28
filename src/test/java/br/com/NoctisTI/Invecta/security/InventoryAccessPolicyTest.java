package br.com.NoctisTI.Invecta.security;

import br.com.NoctisTI.Invecta.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.Base64;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebAppConfiguration
@ContextConfiguration(classes = InventoryAccessPolicyTest.TestWeb.class)
class InventoryAccessPolicyTest {
    @Autowired WebApplicationContext context;
    @Autowired JWTUtil jwt;

    @Test
    void inventoryRequiresAnAccountAndUserManagementRequiresAnAdministrator() throws Exception {
        var mvc = MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build();
        String user = "Bearer " + jwt.generateToken("user@example.invalid");
        String admin = "Bearer " + jwt.generateToken("admin@example.invalid");

        mvc.perform(get("/api/products")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/products").header("Authorization", user)).andExpect(status().isOk());
        mvc.perform(get("/api/users").header("Authorization", user)).andExpect(status().isForbidden());
        mvc.perform(get("/api/users").header("Authorization", admin)).andExpect(status().isOk());
    }

    @Configuration
    @EnableWebMvc
    @EnableWebSecurity
    @Import(SecurityConfig.class)
    static class TestWeb {
        @Bean JWTUtil jwt() { return new JWTUtil(Base64.getEncoder().encodeToString(new byte[32])); }
        @Bean UserDetailsService users() {
            return email -> {
                if (!email.equals("user@example.invalid") && !email.equals("admin@example.invalid"))
                    throw new UsernameNotFoundException("Unknown test principal");
                return User.withUsername(email).password("unused").roles(email.startsWith("admin") ? "ADMIN" : "USER").build();
            };
        }
        @Bean ExampleRoutes exampleRoutes() { return new ExampleRoutes(); }
    }

    @RestController
    static class ExampleRoutes {
        @GetMapping({"/api/products", "/api/users"})
        String result() { return "ok"; }
    }
}
