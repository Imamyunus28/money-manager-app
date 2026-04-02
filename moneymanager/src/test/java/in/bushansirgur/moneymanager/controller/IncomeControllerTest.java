package in.bushansirgur.moneymanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.config.TestSecurityConfig;
import in.bushansirgur.moneymanager.dto.IncomeDTO;import in.bushansirgur.moneymanager.service.IncomeService;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = IncomeController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class IncomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private IncomeService incomeService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    private IncomeDTO incomeDTO;

    @BeforeEach
    void setUp() {
        incomeDTO = IncomeDTO.builder()
                .id(1L).name("Salary").icon("fa-money-bill")
                .categoryName("Job").categoryId(1L)
                .amount(BigDecimal.valueOf(2000.00)).date(LocalDate.now()).build();
    }

    @Test
    @WithMockUser
    void addIncome_ShouldReturnCreatedIncome() throws Exception {
        when(incomeService.addIncome(any(IncomeDTO.class))).thenReturn(incomeDTO);

        mockMvc.perform(post("/incomes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(incomeDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Salary"))
                .andExpect(jsonPath("$.amount").value(2000.00));
    }

    @Test
    @WithMockUser
    void getIncomes_ShouldReturnListOfIncomes() throws Exception {
        IncomeDTO i2 = IncomeDTO.builder().id(2L).name("Freelance").build();
        when(incomeService.getCurrentMonthIncomesForCurrentUser()).thenReturn(Arrays.asList(incomeDTO, i2));

        mockMvc.perform(get("/incomes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Salary"))
                .andExpect(jsonPath("$[1].name").value("Freelance"));
    }

    @Test
    @WithMockUser
    void deleteIncome_ShouldReturnNoContent() throws Exception {
        doNothing().when(incomeService).deleteIncome(1L);
        mockMvc.perform(delete("/incomes/1")).andExpect(status().isNoContent());
    }

    @Test
    void endpoints_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(post("/incomes").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(incomeDTO))).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/incomes")).andExpect(status().isUnauthorized());
        mockMvc.perform(delete("/incomes/1")).andExpect(status().isUnauthorized());
    }
}
