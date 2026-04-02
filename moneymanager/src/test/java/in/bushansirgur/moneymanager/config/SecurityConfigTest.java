package in.bushansirgur.moneymanager.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.dto.ProfileDTO;
import in.bushansirgur.moneymanager.security.JwtRequestFilter;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.service.DashboardService;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityConfig securityConfig;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    @MockitoBean
    private JwtRequestFilter jwtRequestFilter;

    @MockitoBean
    private DashboardService dashboardService;

    @BeforeEach
    void setUp() throws ServletException, IOException {
        // Configure the mock to call chain.doFilter to allow the request to proceed
        doAnswer(invocation -> {
            HttpServletRequest request = invocation.getArgument(0);
            HttpServletResponse response = invocation.getArgument(1);
            FilterChain chain = invocation.getArgument(2);
            try {
                chain.doFilter(request, response);
            } catch (jakarta.servlet.ServletException | java.io.IOException e) {
                throw new RuntimeException(e);
            }
            return null;
        }).when(jwtRequestFilter).doFilter(any(HttpServletRequest.class), any(HttpServletResponse.class), any(FilterChain.class));
    }

    @Test
    void publicEndpoints_shouldBeAccessibleWithoutAuthentication() throws Exception {
        // Test GET endpoints
        mockMvc.perform(get("/status"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/health"))
                .andExpect(status().isOk());

        // Use manual JSON strings instead of ProfileDTO
        String registerJson = """
            {
                "fullName": "Test User",
                "email": "test@example.com",
                "password": "password123"
            }
            """;

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerJson))
                .andExpect(status().isOk());

        String activateJson = """
            {
                "token": "some-token"
            }
            """;

        mockMvc.perform(post("/activate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(activateJson))
                .andExpect(status().isOk());

        String loginJson = """
            {
                "email": "test@example.com",
                "password": "password123"
            }
            """;

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk());
    }

    @Test
    void protectedEndpoint_shouldReturnUnauthorizedWithoutAuthentication() throws Exception {
        // Try to access a protected endpoint that actually exists
        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser
    void protectedEndpoint_shouldBeAccessibleWithAuthentication() throws Exception {
        // With authentication, the endpoint should be accessible
        // Mock the dashboard service response
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("key", "value"); // Adjust based on your actual response structure

        when(dashboardService.getDashboardData()).thenReturn(mockResponse);

        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isOk());
    }

    @Test
    void passwordEncoder_shouldBeConfiguredCorrectly() {
        assertThat(passwordEncoder).isNotNull();

        String rawPassword = "myPassword123";
        String encodedPassword = passwordEncoder.encode(rawPassword);

        assertThat(encodedPassword).isNotEqualTo(rawPassword);
        assertThat(passwordEncoder.matches(rawPassword, encodedPassword)).isTrue();
        assertThat(passwordEncoder.matches("wrongPassword", encodedPassword)).isFalse();
    }

    @Test
    void corsConfiguration_shouldAllowAllOrigins() {
        CorsConfigurationSource source = securityConfig.corsConfigurationSource();
        assertThat(source).isNotNull();

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod("GET");
        request.setRequestURI("/api/test");

        CorsConfiguration config = source.getCorsConfiguration(request);
        assertThat(config).isNotNull();

        assertThat(config.getAllowedOriginPatterns()).contains("*");
        assertThat(config.getAllowedMethods()).contains("GET", "POST", "PUT", "DELETE", "OPTIONS");
        assertThat(config.getAllowedHeaders()).contains("Authorization", "Content-Type", "Accept");
        assertThat(config.getAllowCredentials()).isTrue();
    }

    @Test
    void authenticationManager_shouldBeConfigured() {
        AuthenticationManager authManager = securityConfig.authenticationManager();
        assertThat(authManager).isNotNull();
        assertThat(authManager).isInstanceOf(ProviderManager.class);
    }
}