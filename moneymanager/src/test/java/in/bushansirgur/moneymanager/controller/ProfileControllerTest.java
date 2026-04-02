package in.bushansirgur.moneymanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.config.TestSecurityConfig;
import in.bushansirgur.moneymanager.dto.AuthDTO;
import in.bushansirgur.moneymanager.dto.ProfileDTO;import in.bushansirgur.moneymanager.service.ProfileService;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = ProfileController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class ProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProfileService profileService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    @Test
    void registerProfile_ShouldReturnCreatedProfile() throws Exception {
        ProfileDTO profileDTO = ProfileDTO.builder()
                .fullName("John Doe").email("john@example.com").password("password").build();

        ProfileDTO registered = ProfileDTO.builder()
                .id(1L).fullName("John Doe").email("john@example.com").build();

        when(profileService.registerProfile(any(ProfileDTO.class))).thenReturn(registered);

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(profileDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }

    @Test
    void activateProfile_ShouldReturnSuccess_WhenTokenValid() throws Exception {
        when(profileService.activateProfile("valid-token")).thenReturn(true);

        mockMvc.perform(get("/activate").param("token", "valid-token"))
                .andExpect(status().isOk())
                .andExpect(content().string("Profile activated successfully"));
    }

    @Test
    void activateProfile_ShouldReturnNotFound_WhenTokenInvalid() throws Exception {
        when(profileService.activateProfile("invalid-token")).thenReturn(false);

        mockMvc.perform(get("/activate").param("token", "invalid-token"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Activation token not found or already used"));
    }

    @Test
    void login_ShouldReturnToken_WhenCredentialsValidAndActive() throws Exception {
        AuthDTO authDTO = AuthDTO.builder().email("john@example.com").password("password").build();

        when(profileService.isAccountActive("john@example.com")).thenReturn(true);
        when(profileService.authenticateAndGenerateToken(any(AuthDTO.class))).thenReturn(Map.of("token", "jwt-token"));

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(authDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-token"));
    }

    @Test
    void login_ShouldReturnForbidden_WhenAccountNotActive() throws Exception {
        AuthDTO authDTO = AuthDTO.builder().email("john@example.com").password("password").build();

        when(profileService.isAccountActive("john@example.com")).thenReturn(false);

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(authDTO)))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").value("Account is not active. Please activate your account first."));
    }

    @Test
    void login_ShouldReturnBadRequest_WhenAuthenticationFails() throws Exception {
        AuthDTO authDTO = AuthDTO.builder().email("john@example.com").password("wrong-password").build();

        when(profileService.isAccountActive("john@example.com")).thenReturn(true);
        when(profileService.authenticateAndGenerateToken(any(AuthDTO.class)))
                .thenThrow(new RuntimeException("Invalid credentials"));

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(authDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid credentials"));
    }

    @Test
    @WithMockUser
    void getPublicProfile_ShouldReturnProfile() throws Exception {
        ProfileDTO profileDTO = ProfileDTO.builder()
                .id(1L).fullName("John Doe").email("john@example.com").build();

        when(profileService.getPublicProfile(null)).thenReturn(profileDTO);

        mockMvc.perform(get("/profile"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("John Doe"));
    }

    @Test
    @WithMockUser
    void updateProfile_ShouldReturnUpdatedProfile() throws Exception {
        ProfileDTO updateDTO = ProfileDTO.builder().fullName("John Updated").email("john@example.com").build();
        ProfileDTO updated = ProfileDTO.builder().id(1L).fullName("John Updated").email("john@example.com").build();

        when(profileService.updateProfile(any(ProfileDTO.class))).thenReturn(updated);

        mockMvc.perform(put("/profile")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("John Updated"));
    }

    @Test
    void getPublicProfile_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(get("/profile")).andExpect(status().isUnauthorized());
    }

    @Test
    void updateProfile_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(put("/profile")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProfileDTO.builder().fullName("John").build())))
                .andExpect(status().isUnauthorized());
    }
}
