package com.companydirectory;

import com.companydirectory.controller.AuthController;
import com.companydirectory.dto.AuthRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AuthController.class)
@org.springframework.test.context.TestPropertySource(properties = "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration")
public class AuthControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.companydirectory.service.AuthService authService;



    @Test
    public void loginEndpointReturnsOk() throws Exception {
        org.mockito.Mockito.when(authService.authenticate(org.mockito.ArgumentMatchers.eq("admin"), org.mockito.ArgumentMatchers.eq("password")))
                .thenReturn(new com.companydirectory.dto.AuthResponse("dummy-token", "ROLE_ADMIN", "admin"));
        String json = "{\"username\":\"admin\", \"password\":\"password\"}";
        mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(json)).andExpect(status().isOk());
    }
}
