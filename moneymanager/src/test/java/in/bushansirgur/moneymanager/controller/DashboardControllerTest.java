package in.bushansirgur.moneymanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.config.TestSecurityConfig;import in.bushansirgur.moneymanager.service.DashboardService;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = DashboardController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DashboardService dashboardService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @Test
    @WithMockUser
    void getDashboardData_ShouldReturnDashboardData() throws Exception {
        Map<String, Object> dashboardData = new HashMap<>();
        dashboardData.put("totalIncome", 5000.0);
        dashboardData.put("totalExpense", 3000.0);
        dashboardData.put("balance", 2000.0);

        when(dashboardService.getDashboardData()).thenReturn(dashboardData);

        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.totalIncome").value(5000.0))
                .andExpect(jsonPath("$.totalExpense").value(3000.0))
                .andExpect(jsonPath("$.balance").value(2000.0));
    }

    @Test
    void getDashboardData_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(get("/dashboard")).andExpect(status().isUnauthorized());
    }
}
