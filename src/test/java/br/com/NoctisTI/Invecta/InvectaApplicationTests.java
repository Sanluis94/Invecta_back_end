package br.com.NoctisTI.Invecta;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.security.SecureRandom;
import java.util.Base64;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class InvectaApplicationTests {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    @DynamicPropertySource
    static void testOnlyKey(DynamicPropertyRegistry props) {
        byte[] key = new byte[32];
        new SecureRandom().nextBytes(key);
        String encoded = Base64.getEncoder().encodeToString(key);
        props.add("INVECTA_JWT_KEY", () -> encoded);
        // Dynamic test properties outrank environment variables, so inherited
        // configuration cannot direct this create/drop suite to a real database.
        props.add("spring.datasource.url", () -> "jdbc:h2:mem:invecta-test;MODE=MySQL;DB_CLOSE_DELAY=-1");
        props.add("spring.datasource.driver-class-name", () -> "org.h2.Driver");
        props.add("spring.datasource.username", () -> "sa");
        props.add("spring.datasource.password", () -> "");
        props.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
        props.add("spring.sql.init.mode", () -> "never");
        props.add("spring.autoconfigure.exclude", () -> String.join(",",
                "org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration",
                "org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration",
                "org.springframework.boot.autoconfigure.data.mongo.MongoRepositoriesAutoConfiguration"));
    }

    @Test
    void keepsPublicRegistrationNonPrivilegedAndSupportsAuthenticatedInventory() throws Exception {
        mvc.perform(get("/api/products")).andExpect(status().isUnauthorized());
        mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content("""
            {"username":"inventory-reader","email":"reader@example.invalid","password":"isolated-inventory-pass","role":"ADMIN"}
            """)).andExpect(status().isOk());
        var login = mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content("""
            {"email":"reader@example.invalid","password":"isolated-inventory-pass"}
            """)).andExpect(status().isOk()).andReturn();
        var response = json.readTree(login.getResponse().getContentAsString());
        String token = "Bearer " + response.path("token").asText();
        mvc.perform(get("/api/products").header("Authorization", token)).andExpect(status().isOk());
        mvc.perform(get("/api/users").header("Authorization", token)).andExpect(status().isForbidden());
    }
}
